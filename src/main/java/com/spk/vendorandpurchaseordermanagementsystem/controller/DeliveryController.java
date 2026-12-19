package com.spk.vendorandpurchaseordermanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Delivery;
import com.spk.vendorandpurchaseordermanagementsystem.service.DeliveryService;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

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