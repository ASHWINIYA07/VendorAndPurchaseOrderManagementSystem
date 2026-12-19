package com.spk.vendorandpurchaseordermanagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spk.vendorandpurchaseordermanagementsystem.entity.PurchaseOrder;
import com.spk.vendorandpurchaseordermanagementsystem.entity.Vendor;
import com.spk.vendorandpurchaseordermanagementsystem.repository.PurchaseOrderRepository;
import com.spk.vendorandpurchaseordermanagementsystem.repository.VendorRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final VendorRepository vendorRepository;

    public List<PurchaseOrder> getOrdersByVendor(Long vendorId) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        return vendor.getOrders();
    }
     public List<PurchaseOrder> getAllOrders1() {
        return purchaseOrderRepository.findAll();
    } 
    public PurchaseOrder createOrder(PurchaseOrder order, Long vendorId) {
        if (vendorId == null && order.getVendor() != null) {
            vendorId = order.getVendor().getVendorId();
        }
        if (vendorId == null) {
            throw new RuntimeException("Vendor ID is required");
        }

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
        order.setVendor(vendor);
        return purchaseOrderRepository.save(order);
    }
    public PurchaseOrder updateOrderStatus(Long orderId, String status) {

        PurchaseOrder order = purchaseOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    
        order.setStatus(status);
    
        return purchaseOrderRepository.save(order);
    }
    public String deleteOrder(Long orderId) {

        purchaseOrderRepository.deleteById(orderId);
    
        return "Order deleted successfully";
    }

    public List<PurchaseOrder> getAllOrders() {
        return purchaseOrderRepository.findAll();
    }

    public PurchaseOrder getOrderById(Long orderId) {
        return purchaseOrderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}