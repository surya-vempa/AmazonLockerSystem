package com.amazonlocker.state;

import com.amazonlocker.model.*;
import com.amazonlocker.repository.OtpRepository;

public class CustomerPickupState implements LockerMachineState {
    @Override public void touch(LockerMachine machine) { System.out.println("Screen is already active."); }
    @Override public void selectCarrierEntry(LockerMachine machine) {
        System.out.println("Carrier entry selected.");
        machine.setState(new CarrierEntryState());
    }
    @Override public void selectDropPackage(LockerMachine machine) { System.out.println("Select carrier entry first."); }
    @Override public void validateCode(LockerMachine machine, String code) {
        String slotId = machine.getOtpService().validateAndGetSlotId(code, machine.getLockerName());
        if (slotId == null) {
            System.out.println("Invalid, expired, or wrong-locker OTP.");
            return;
        }
        machine.openSlot(slotId);
        machine.getOtpService().invalidate(code);
        System.out.println("OTP accepted. Collect the package and close the door.");
        // State remains in pickup flow until the opened door is closed.
        machine.setState(new PickupDoorOpenState(slotId));
    }
    @Override public void closeDoor(LockerMachine machine, String slotId) { System.out.println("No pickup door is open."); }
}
