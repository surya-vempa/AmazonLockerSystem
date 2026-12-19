package com.amazonlocker.strategy;

import com.amazonlocker.model.Slot;
import java.util.List;

public class FirstFitSlotAssignmentStrategy implements SlotAssignmentStrategy {
    @Override public Slot assign(List<Slot> eligibleSlots) {
        for (Slot slot : eligibleSlots) {
            if (slot.reserve()) return slot; // atomic true -> false transition
        }
        return null;
    }
}
