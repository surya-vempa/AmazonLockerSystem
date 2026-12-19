package com.amazonlocker.repository;

import com.amazonlocker.model.LockerPackage;
import java.util.HashMap;
import java.util.Map;

public class PackageRepository {
    private final Map<String, LockerPackage> packages = new HashMap<>();
    public void save(LockerPackage lockerPackage) { packages.put(lockerPackage.getId(), lockerPackage); }
    public LockerPackage findById(String id) { return packages.get(id); }
}
