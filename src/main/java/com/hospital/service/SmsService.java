package com.hospital.service;

import org.springframework.stereotype.Service;

@Service
public class SmsService {

    public void sendSms(
            String mobile,
            String message) {

        System.out.println(
                "SMS SENT TO : " + mobile);

        System.out.println(
                "MESSAGE : " + message);
    }
}