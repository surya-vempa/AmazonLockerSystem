package com.amazonlocker.state;

public interface LockerMachineState {
    void touch(LockerMachine machine);
    void selectCarrierEntry(LockerMachine machine);
    void selectDropPackage(LockerMachine machine);
    void validateCode(LockerMachine machine, String code);
    void closeDoor(LockerMachine machine, String slotId);
}
