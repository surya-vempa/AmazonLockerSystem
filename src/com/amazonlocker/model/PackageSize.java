package com.amazonlocker.model;

public record PackageSize(double length, double width, double height) {
    public boolean fitsInside(PackageSize slotSize) {
        return length <= slotSize.length()
                && width <= slotSize.width()
                && height <= slotSize.height();
    }
}
