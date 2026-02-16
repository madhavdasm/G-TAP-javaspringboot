package com.example.demo.controller;

import com.example.demo.service.OtpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    // -------- SEND OTP --------
    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestParam String phoneNumber) {

        otpService.sendOtp(phoneNumber);
        return ResponseEntity.ok("OTP sent successfully");
    }

    // -------- VERIFY OTP --------
@PostMapping("/verify")
public ResponseEntity<String> verifyOtp(
        @RequestParam String phoneNumber,
        @RequestParam String otp) {

    try {
        otpService.verifyOtp(phoneNumber, otp);
        return ResponseEntity.ok("OTP verified successfully");
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

}