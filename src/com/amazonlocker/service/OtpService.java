package com.amazonlocker.service;

import com.amazonlocker.repository.OtpRepository;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;

public class OtpService {
    private static final long EXPIRY_DAYS = 3;
    private final OtpRepository repository;
    private final SecureRandom random = new SecureRandom();
    private String lastGeneratedOtp;

    public OtpService(OtpRepository repository) { this.repository = repository; }

    public String generateOtp(String lockerName, String slotId) {
        String code = String.format("%06d", random.nextInt(1_000_000));
        lastGeneratedOtp = code;
        repository.save(new OtpRepository.OtpInfo(code,
                Instant.now().plus(Duration.ofDays(EXPIRY_DAYS)), lockerName, slotId));
        return code;
    }

    public String validateAndGetSlotId(String code, String currentLockerName) {
        OtpRepository.OtpInfo info = repository.find(code);
        if (info == null) return null;
        if (Instant.now().isAfter(info.expiresAt())
                || !info.lockerName().equals(currentLockerName)) {
            return null;
        }
        return info.slotId();
    }

    public String getLastGeneratedOtpForDemo() { return lastGeneratedOtp; }

    public void invalidate(String code) { repository.delete(code); }
    public long getExpiryDays() { return EXPIRY_DAYS; }
}
