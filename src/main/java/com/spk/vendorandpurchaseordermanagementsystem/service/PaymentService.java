package com.spk.vendorandpurchaseordermanagementsystem.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Payment;
import com.spk.vendorandpurchaseordermanagementsystem.repository.PaymentRepository;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment makePayment(Payment payment){
        return paymentRepository.save(payment);
    }

    public java.util.List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
