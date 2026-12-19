package com.spk.vendorandpurchaseordermanagementsystem.controller;

import org.springframework.web.bind.annotation.*;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Delivery;
import com.spk.vendorandpurchaseordermanagementsystem.service.DeliveryService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping
    public Delivery addDelivery(@RequestBody Delivery delivery){
        return deliveryService.addDelivery(delivery);
    }

    @GetMapping
    public java.util.List<Delivery> getAllDeliveries() {
        return deliveryService.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable Long id) {
        return deliveryService.getDeliveryById(id);
    }
}