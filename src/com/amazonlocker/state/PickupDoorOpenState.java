package com.amazonlocker.state;

import com.amazonlocker.model.*;

public class PickupDoorOpenState implements LockerMachineState {
    private final String openedSlotId;
    public PickupDoorOpenState(String openedSlotId) { this.openedSlotId = openedSlotId; }

    @Override public void touch(LockerMachine machine) { System.out.println("Collect the package and close the open door."); }
    @Override public void selectCarrierEntry(LockerMachine machine) { System.out.println("A pickup door is already open."); }
    @Override public void selectDropPackage(LockerMachine machine) { System.out.println("A pickup door is already open."); }
    @Override public void validateCode(LockerMachine machine, String code) { System.out.println("A pickup door is already open."); }

    @Override public void closeDoor(LockerMachine machine, String slotId) {
        if (!openedSlotId.equals(slotId)) {
            System.out.println("Close the currently opened slot: " + openedSlotId);
            return;
        }
        Locker locker = machine.getLockerService().findByName(machine.getLockerName());
        Slot slot = locker.getSlot(slotId);
        LockerPackage lockerPackage = slot.getLockerPackage();
        if (lockerPackage != null) lockerPackage.setStatus(PackageStatus.PICKED_UP);
        slot.release();
        System.out.println("Package picked up. Slot " + slotId + " released.");
        machine.returnToIdle();
    }
}
