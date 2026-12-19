package com.amazonlocker.repository;

import com.amazonlocker.model.Locker;
import java.util.*;

public class LockerRepository {
    private final Map<String, Locker> lockersByName = new HashMap<>();
    private final Map<String, List<Locker>> lockersByZip = new HashMap<>();

    public void save(Locker locker) {
        lockersByName.put(locker.getName(), locker);
        lockersByZip.computeIfAbsent(locker.getZipCode(), key -> new ArrayList<>()).add(locker);
    }
    public List<Locker> findByZipCode(String zipCode) {
        return new ArrayList<>(lockersByZip.getOrDefault(zipCode, List.of()));
    }
    public Locker findByName(String name) { return lockersByName.get(name); }
}
