package com.amazonlocker.state;

public class CarrierEntryState implements LockerMachineState {
    @Override public void touch(LockerMachine machine) { System.out.println("Carrier entry screen is active."); }
    @Override public void selectCarrierEntry(LockerMachine machine) { System.out.println("Already in carrier entry."); }
    @Override public void selectDropPackage(LockerMachine machine) {
        System.out.println("Drop package selected.");
        machine.setState(new AgentDeliveryState());
    }
    @Override public void validateCode(LockerMachine machine, String code) { System.out.println("Select drop package first."); }
    @Override public void closeDoor(LockerMachine machine, String slotId) { System.out.println("No door is open."); }
}
