package com.amazonlocker.repository;

import com.amazonlocker.model.DeliveryAgent;
import java.util.*;

public class AgentRepository {
    private final Map<String, DeliveryAgent> agentsById = new HashMap<>();
    private final Map<String, List<DeliveryAgent>> agentsByZip = new HashMap<>();

    public void save(DeliveryAgent agent) {
        agentsById.put(agent.id(), agent);
        for (String zip : agent.serviceableZipCodes()) {
            agentsByZip.computeIfAbsent(zip, key -> new ArrayList<>()).add(agent);
        }
    }
    public List<DeliveryAgent> findByZipCode(String zipCode) {
        return new ArrayList<>(agentsByZip.getOrDefault(zipCode, List.of()));
    }
    public DeliveryAgent findById(String id) { return agentsById.get(id); }
}
