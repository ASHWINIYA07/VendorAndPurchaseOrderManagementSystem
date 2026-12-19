package com.spk.vendorandpurchaseordermanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spk.vendorandpurchaseordermanagementsystem.entity.PurchaseOrder;
import com.spk.vendorandpurchaseordermanagementsystem.service.PurchaseOrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    @PostMapping("/{vendorId}")
    public PurchaseOrder createOrder(@RequestBody PurchaseOrder order,
                                     @PathVariable Long vendorId) {
        return purchaseOrderService.createOrder(order, vendorId);
    }

    @GetMapping("/vendors/{vendorId}")
    public List<PurchaseOrder> getOrdersByVendor(@PathVariable Long vendorId) {
        return purchaseOrderService.getOrdersByVendor(vendorId);
    }
    @PutMapping("/{orderId}/status")
    public PurchaseOrder updateOrderStatus(@PathVariable Long orderId,
                                           @RequestBody PurchaseOrder request) {
    
        return purchaseOrderService.updateOrderStatus(orderId, request.getStatus());

    }
    @DeleteMapping("/{orderId}")
public String deleteOrder(@PathVariable Long orderId) {
    return purchaseOrderService.deleteOrder(orderId);
}

  @PostMapping
   public PurchaseOrder createOrder(@RequestBody PurchaseOrder order) {
    return purchaseOrderService.createOrder(order, null);
}

   @GetMapping
     public List<PurchaseOrder> getAllOrders() {
    return purchaseOrderService.getAllOrders();
}

    @GetMapping("/{orderId}")
    public PurchaseOrder getOrderById(@PathVariable Long orderId) {
        return purchaseOrderService.getOrderById(orderId);
    }

}