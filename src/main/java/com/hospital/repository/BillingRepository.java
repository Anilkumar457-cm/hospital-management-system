package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.model.Billing;

public interface BillingRepository
        extends JpaRepository<Billing, Long> {

    List<Billing> findByPaymentStatus(
            String paymentStatus);

    @Query("""
        SELECT COALESCE(SUM(b.amount),0)
        FROM Billing b
        WHERE b.paymentStatus='PAID'
    """)
    Double getTotalRevenue();
}