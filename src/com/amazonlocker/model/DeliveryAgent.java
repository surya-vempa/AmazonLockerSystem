package com.amazonlocker.model;

import java.util.Set;

public record DeliveryAgent(String id, String name, Set<String> serviceableZipCodes) {
    public boolean canServe(String zipCode) { return serviceableZipCodes.contains(zipCode); }
}
