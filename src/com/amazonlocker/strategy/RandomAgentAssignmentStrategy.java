package com.amazonlocker.strategy;

import com.amazonlocker.model.DeliveryAgent;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RandomAgentAssignmentStrategy implements AgentAssignmentStrategy {
    @Override public DeliveryAgent assign(List<DeliveryAgent> eligibleAgents) {
        if (eligibleAgents.isEmpty()) return null;
        return eligibleAgents.get(ThreadLocalRandom.current().nextInt(eligibleAgents.size()));
    }
}
