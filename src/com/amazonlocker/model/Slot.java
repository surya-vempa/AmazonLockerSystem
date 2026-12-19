package com.amazonlocker.model;

import java.util.concurrent.atomic.AtomicBoolean;

public class Slot {
    private final String id;
    private final PackageSize size;
    private final AtomicBoolean available = new AtomicBoolean(true);
    private volatile LockerPackage lockerPackage;

    public Slot(String id, PackageSize size) {
        this.id = id;
        this.size = size;
    }

    public boolean canFit(PackageSize packageSize) {
        return packageSize.fitsInside(size);
    }

    public boolean reserve() {
        return available.compareAndSet(true, false);
    }

    public void release() {
        lockerPackage = null;
        available.set(true);
    }

    public String getId() { return id; }
    public PackageSize getSize() { return size; }
    public boolean isAvailable() { return available.get(); }
    public LockerPackage getLockerPackage() { return lockerPackage; }
    public void setLockerPackage(LockerPackage lockerPackage) { this.lockerPackage = lockerPackage; }
}
