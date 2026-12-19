package com.amazonlocker.state;

import com.amazonlocker.model.*;
import com.amazonlocker.service.*;
import com.amazonlocker.repository.PackageRepository;

public class LockerMachine {
    private final String lockerName;
    private final LockerService lockerService;
    private final PackageRepository packageRepository;
    private final OtpService otpService;
    private final NotificationService notificationService;
    private LockerMachineState state;

    public LockerMachine(String lockerName, LockerService lockerService,
                         PackageRepository packageRepository, OtpService otpService,
                         NotificationService notificationService) {
        this.lockerName = lockerName;
        this.lockerService = lockerService;
        this.packageRepository = packageRepository;
        this.otpService = otpService;
        this.notificationService = notificationService;
        this.state = new IdleState();
    }

    public void setState(LockerMachineState state) { this.state = state; }
    public String getLockerName() { return lockerName; }
    public LockerService getLockerService() { return lockerService; }
    public PackageRepository getPackageRepository() { return packageRepository; }
    public OtpService getOtpService() { return otpService; }
    public NotificationService getNotificationService() { return notificationService; }

    public void touch() { state.touch(this); }
    public void selectCarrierEntry() { state.selectCarrierEntry(this); }
    public void selectDropPackage() { state.selectDropPackage(this); }
    public void validateCode(String code) { state.validateCode(this, code); }
    public void closeDoor(String slotId) { state.closeDoor(this, slotId); }

    public void openSlot(String slotId) {
        System.out.printf("[HARDWARE] Locker %s: slot %s door OPENED%n", lockerName, slotId);
    }
    public void returnToIdle() { setState(new IdleState()); }
}
