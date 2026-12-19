package com.amazonlocker.service;

import com.amazonlocker.model.*;
import com.amazonlocker.repository.AgentRepository;
import com.amazonlocker.strategy.AgentAssignmentStrategy;
import java.util.List;

public class AgentService {
    private final AgentRepository agentRepository;
    private final AgentAssignmentStrategy strategy;
    private final NotificationService notificationService;

    public AgentService(AgentRepository agentRepository, AgentAssignmentStrategy strategy,
                        NotificationService notificationService) {
        this.agentRepository = agentRepository;
        this.strategy = strategy;
        this.notificationService = notificationService;
    }

    public DeliveryAgent assignAgent(LockerPackage lockerPackage, Locker locker) {
        List<DeliveryAgent> eligible = agentRepository.findByZipCode(locker.getZipCode());
        DeliveryAgent agent = strategy.assign(eligible);
        if (agent == null) throw new IllegalStateException("No delivery agent serves ZIP " + locker.getZipCode());
        lockerPackage.setAgentId(agent.id());
        lockerPackage.setStatus(PackageStatus.ASSIGNED_TO_AGENT);
        notificationService.notifyAgent(agent.name(), lockerPackage.getId(), locker.getName());
        return agent;
    }
}
