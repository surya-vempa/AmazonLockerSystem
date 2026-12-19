package com.amazonlocker.strategy;

import com.amazonlocker.model.Slot;
import java.util.List;

public interface SlotAssignmentStrategy {
    Slot assign(List<Slot> eligibleSlots);
}
