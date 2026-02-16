package com.example.demo.service;

import com.example.demo.entity.OtpEntity;
import com.example.demo.repository.OtpRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class OtpService {

    private final OtpRepository otpRepository;
    private final SecureRandom secureRandom = new SecureRandom();

    public OtpService(OtpRepository otpRepository) {
        this.otpRepository = otpRepository;
    }

    // -------- GENERATE OTP --------
    public String generateOtp() {
        int otp = 100000 + secureRandom.nextInt(900000);
        return String.valueOf(otp);
    }

    // -------- SEND OTP --------
    public void sendOtp(String phoneNumber) {

    String otp = generateOtp();

    OtpEntity entity = otpRepository.findByPhoneNumber(phoneNumber)
            .orElse(new OtpEntity());
    entity.setPhoneNumber(phoneNumber);
    entity.setOtp(otp);
    entity.setExpiryTime(LocalDateTime.now().plusMinutes(1));
    entity.setVerified(false);

    otpRepository.save(entity);

    System.out.println("OTP for " + phoneNumber + " = " + otp);
   }


    // -------- VERIFY OTP --------
    public void verifyOtp(String phoneNumber, String userOtp) {

        OtpEntity entity = otpRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (entity.isVerified()) {
            throw new RuntimeException("OTP already used");
        }

        if (entity.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!entity.getOtp().equals(userOtp)) {
            throw new RuntimeException("Invalid OTP");
        }

        entity.setVerified(true);
        otpRepository.save(entity);

    }
}
