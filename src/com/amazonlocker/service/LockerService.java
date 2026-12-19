package com.amazonlocker.service;

import com.amazonlocker.model.*;
import com.amazonlocker.repository.LockerRepository;
import com.amazonlocker.strategy.SlotAssignmentStrategy;
import java.util.ArrayList;
import java.util.List;

public class LockerService {
    private final LockerRepository lockerRepository;
    private final SlotAssignmentStrategy slotStrategy;

    public LockerService(LockerRepository lockerRepository, SlotAssignmentStrategy slotStrategy) {
        this.lockerRepository = lockerRepository;
        this.slotStrategy = slotStrategy;
    }

    public List<Locker> getEligibleLockers(String zipCode, PackageSize packageSize) {
        List<Locker> result = new ArrayList<>();
        for (Locker locker : lockerRepository.findByZipCode(zipCode)) {
            boolean eligible = locker.getSlots().stream()
                    .anyMatch(slot -> slot.isAvailable() && slot.canFit(packageSize));
            if (eligible) result.add(locker);
        }
        return result;
    }

    public Slot reserveSlot(Locker locker, LockerPackage lockerPackage) {
        List<Slot> eligibleSlots = locker.getSlots().stream()
                .filter(Slot::isAvailable)
                .filter(slot -> slot.canFit(lockerPackage.getSize()))
                .toList();
        Slot selected = slotStrategy.assign(eligibleSlots);
        if (selected == null) return null;
        selected.setLockerPackage(lockerPackage);
        lockerPackage.setLockerName(locker.getName());
        lockerPackage.setSlotId(selected.getId());
        return selected;
    }

    public Locker findByName(String name) { return lockerRepository.findByName(name); }
}
