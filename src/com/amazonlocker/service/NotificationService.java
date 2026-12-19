package com.amazonlocker.service;

public class NotificationService {
    public void notifyAgent(String agentName, String packageId, String lockerName) {
        System.out.printf("[AGENT NOTIFICATION] %s: deliver package %s to locker %s%n",
                agentName, packageId, lockerName);
    }
    public void notifyCustomer(String customerId, String packageId, String lockerName,
                               String otp, long expiryDays) {
        System.out.printf("[CUSTOMER NOTIFICATION] Customer %s: package %s is at %s. OTP=%s (valid %d days)%n",
                customerId, packageId, lockerName, otp, expiryDays);
    }
}
