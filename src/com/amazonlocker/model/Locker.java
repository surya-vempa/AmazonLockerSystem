package com.amazonlocker.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Locker {
    private final String name;
    private final String zipCode;
    private final Map<String, Slot> slots = new LinkedHashMap<>();

    public Locker(String name, String zipCode) {
        this.name = name;
        this.zipCode = zipCode;
    }

    public void addSlot(Slot slot) { slots.put(slot.getId(), slot); }
    public Collection<Slot> getSlots() { return slots.values(); }
    public Slot getSlot(String slotId) { return slots.get(slotId); }
    public String getName() { return name; }
    public String getZipCode() { return zipCode; }

    @Override public String toString() {
        return name + " (ZIP " + zipCode + ", slots=" + slots.size() + ")";
    }
}
