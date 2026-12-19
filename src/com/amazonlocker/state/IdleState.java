package com.amazonlocker.state;

public class IdleState implements LockerMachineState {
    @Override public void touch(LockerMachine machine) {
        System.out.println("Screen activated.");
        machine.setState(new CustomerPickupState());
    }
    @Override public void selectCarrierEntry(LockerMachine machine) { System.out.println("Touch screen first."); }
    @Override public void selectDropPackage(LockerMachine machine) { System.out.println("Invalid action in idle state."); }
    @Override public void validateCode(LockerMachine machine, String code) { System.out.println("Touch screen before entering a code."); }
    @Override public void closeDoor(LockerMachine machine, String slotId) { System.out.println("No door is open."); }
}
