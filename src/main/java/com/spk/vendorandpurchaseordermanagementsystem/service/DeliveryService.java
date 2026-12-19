package com.spk.vendorandpurchaseordermanagementsystem.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Delivery;
import com.spk.vendorandpurchaseordermanagementsystem.repository.DeliveryRepository;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public Delivery addDelivery(Delivery delivery){
        return deliveryRepository.save(delivery);
    }

    public java.util.List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    public Delivery getDeliveryById(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));
    }
}