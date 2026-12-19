package com.amazonlocker.repository;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OtpRepository {
    public record OtpInfo(String code, Instant expiresAt, String lockerName, String slotId) {}
    private final Map<String, OtpInfo> otpByCode = new ConcurrentHashMap<>();

    public void save(OtpInfo info) { otpByCode.put(info.code(), info); }
    public OtpInfo find(String code) { return otpByCode.get(code); }
    public void delete(String code) { otpByCode.remove(code); }
}
