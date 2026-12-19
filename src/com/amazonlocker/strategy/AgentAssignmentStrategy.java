package com.amazonlocker.strategy;

import com.amazonlocker.model.DeliveryAgent;
import java.util.List;

public interface AgentAssignmentStrategy {
    DeliveryAgent assign(List<DeliveryAgent> eligibleAgents);
}
