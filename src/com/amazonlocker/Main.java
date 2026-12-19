package com.amazonlocker;

import com.amazonlocker.model.*;
import com.amazonlocker.repository.*;
import com.amazonlocker.service.*;
import com.amazonlocker.state.*;
import com.amazonlocker.strategy.*;

import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        LockerRepository lockerRepository = new LockerRepository();
        PackageRepository packageRepository = new PackageRepository();
        AgentRepository agentRepository = new AgentRepository();
        OtpRepository otpRepository = new OtpRepository();

        Locker lockerA = new Locker("LOCKER-A", "560001");
        lockerA.addSlot(new Slot("S-1", new PackageSize(30, 30, 30)));
        lockerA.addSlot(new Slot("M-1", new PackageSize(50, 50, 50)));
        lockerA.addSlot(new Slot("L-1", new PackageSize(100, 80, 80)));
        lockerRepository.save(lockerA);

        Locker lockerB = new Locker("LOCKER-B", "560001");
        lockerB.addSlot(new Slot("S-2", new PackageSize(25, 25, 25)));
        lockerRepository.save(lockerB);

        DeliveryAgent agent = new DeliveryAgent("AG-1", "Ravi", Set.of("560001"));
        agentRepository.save(agent);

        NotificationService notificationService = new NotificationService();
        LockerService lockerService = new LockerService(lockerRepository,
                new FirstFitSlotAssignmentStrategy());
        AgentService agentService = new AgentService(agentRepository,
                new RandomAgentAssignmentStrategy(), notificationService);
        OtpService otpService = new OtpService(otpRepository);

        LockerPackage lockerPackage = new LockerPackage("PKG-1001", "CUST-1",
                "560001", new PackageSize(20, 20, 20));
        packageRepository.save(lockerPackage);

        // FLOW 1: Customer searches eligible lockers, chooses one, and places the order.
        System.out.println("\n=== 1. LOCKER SELECTION ===");
        List<Locker> eligibleLockers = lockerService.getEligibleLockers(
                "560001", lockerPackage.getSize());
        eligibleLockers.forEach(System.out::println);

        Locker chosenLocker = eligibleLockers.get(0);
        Slot reservedSlot = lockerService.reserveSlot(chosenLocker, lockerPackage);
        if (reservedSlot == null) throw new IllegalStateException("Could not reserve a slot");
        System.out.printf("Reserved slot %s in %s%n", reservedSlot.getId(), chosenLocker.getName());
        DeliveryAgent assignedAgent = agentService.assignAgent(lockerPackage, chosenLocker);
        System.out.println("Assigned agent: " + assignedAgent.name());
        lockerPackage.setStatus(PackageStatus.OUT_FOR_DELIVERY);

        // FLOW 2: Agent touches screen, enters carrier flow, scans package and closes door.
        System.out.println("\n=== 2. AGENT DELIVERY ===");
        LockerMachine machine = new LockerMachine(chosenLocker.getName(), lockerService,
                packageRepository, otpService, notificationService);
        machine.touch();
        machine.selectCarrierEntry();
        machine.selectDropPackage();
        machine.validateCode(lockerPackage.getId()); // barcode/package ID
        System.out.println("Agent places package in the opened slot and closes it.");
        machine.closeDoor(reservedSlot.getId());

        // Demo-only lookup of the generated OTP so the pickup flow can be exercised.
        // In a real system, this is delivered privately to the customer.
        String demoOtp = otpService.getLastGeneratedOtpForDemo();

        // FLOW 3: Customer touches screen, enters OTP, collects package and closes door.
        System.out.println("\n=== 3. CUSTOMER PICKUP ===");
        machine.touch();
        machine.validateCode(demoOtp);
        machine.closeDoor(reservedSlot.getId());
        System.out.println("Final package status: " + lockerPackage.getStatus());
        System.out.println("Slot available again: " + reservedSlot.isAvailable());
    }
}
