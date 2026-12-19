package com.amazonlocker.model;

public class LockerPackage {
    private final String id;
    private final String customerId;
    private final String deliveryZipCode;
    private final PackageSize size;
    private String lockerName;
    private String slotId;
    private String agentId;
    private PackageStatus status = PackageStatus.CREATED;

    public LockerPackage(String id, String customerId, String deliveryZipCode, PackageSize size) {
        this.id = id;
        this.customerId = customerId;
        this.deliveryZipCode = deliveryZipCode;
        this.size = size;
    }

    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getDeliveryZipCode() { return deliveryZipCode; }
    public PackageSize getSize() { return size; }
    public String getLockerName() { return lockerName; }
    public void setLockerName(String lockerName) { this.lockerName = lockerName; }
    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }
    public String getAgentId() { return agentId; }
    public void setAgentId(String agentId) { this.agentId = agentId; }
    public PackageStatus getStatus() { return status; }
    public void setStatus(PackageStatus status) { this.status = status; }
}
