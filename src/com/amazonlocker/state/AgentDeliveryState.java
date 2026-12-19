package com.amazonlocker.state;

import com.amazonlocker.model.*;

public class AgentDeliveryState implements LockerMachineState {
    private String openedSlotId;

    @Override public void touch(LockerMachine machine) { System.out.println("Agent delivery screen is active."); }
    @Override public void selectCarrierEntry(LockerMachine machine) { System.out.println("Already in agent delivery."); }
    @Override public void selectDropPackage(LockerMachine machine) { System.out.println("Drop package mode is active."); }

    @Override public void validateCode(LockerMachine machine, String packageId) {
        LockerPackage lockerPackage = machine.getPackageRepository().findById(packageId);
        if (lockerPackage == null) {
            System.out.println("Package barcode not recognized.");
            return;
        }
        if (!machine.getLockerName().equals(lockerPackage.getLockerName())) {
            System.out.println("Package is assigned to a different locker.");
            return;
        }
        Locker locker = machine.getLockerService().findByName(machine.getLockerName());
        Slot slot = locker.getSlot(lockerPackage.getSlotId());
        if (slot == null || slot.isAvailable() || slot.getLockerPackage() != lockerPackage) {
            System.out.println("Reserved slot is not available for this package.");
            return;
        }
        openedSlotId = slot.getId();
        machine.openSlot(openedSlotId);
        System.out.println("Place package " + packageId + " into slot " + openedSlotId + ".");
    }

    @Override public void closeDoor(LockerMachine machine, String slotId) {
        if (openedSlotId == null || !openedSlotId.equals(slotId)) {
            System.out.println("No matching delivery door is open.");
            return;
        }
        Locker locker = machine.getLockerService().findByName(machine.getLockerName());
        Slot slot = locker.getSlot(slotId);
        LockerPackage lockerPackage = slot.getLockerPackage();
        if (lockerPackage == null) {
            System.out.println("No package was placed in the slot.");
            return;
        }
        lockerPackage.setStatus(PackageStatus.DELIVERED_TO_LOCKER);
        String otp = machine.getOtpService().generateOtp(machine.getLockerName(), slotId);
        machine.getNotificationService().notifyCustomer(lockerPackage.getCustomerId(),
                lockerPackage.getId(), machine.getLockerName(), otp,
                machine.getOtpService().getExpiryDays());
        System.out.println("Delivery completed. Locker returned to idle.");
        machine.returnToIdle();
    }
}
