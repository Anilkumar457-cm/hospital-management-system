package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Billing;
import com.hospital.service.BillingService;

@Controller
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @GetMapping("/add")
    public String addBillForm(Model model) {

        model.addAttribute(
                "billing",
                new Billing());

        return "billing/add-bill";
    }

    @PostMapping("/save")
    public String saveBill(
            @ModelAttribute Billing billing) {

        billingService.saveBill(billing);

        return "redirect:/billing/list";
    }

    @GetMapping("/list")
    public String billList(Model model) {

        model.addAttribute(
                "bills",
                billingService.getAllBills());

        return "billing/bill-list";
    }

    @GetMapping("/delete/{id}")
    public String deleteBill(
            @PathVariable Long id) {

        billingService.deleteBill(id);

        return "redirect:/billing/list";
    }
}