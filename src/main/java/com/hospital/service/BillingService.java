package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.model.Billing;
import com.hospital.repository.BillingRepository;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    public Billing saveBill(Billing billing) {
        return billingRepository.save(billing);
    }

    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

    public Billing getBillById(Long id) {
        return billingRepository.findById(id).orElse(null);
    }

    public void deleteBill(Long id) {
        billingRepository.deleteById(id);
    }

    public List<Billing> getPaidBills() {
        return billingRepository.findByPaymentStatus("PAID");
    }

    public Double getTotalRevenue() {

        Double revenue =
                billingRepository.getTotalRevenue();

        return revenue == null ? 0.0 : revenue;
    }
}