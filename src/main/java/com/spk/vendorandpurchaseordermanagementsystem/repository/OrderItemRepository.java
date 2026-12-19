package com.spk.vendorandpurchaseordermanagementsystem.repository;

import com.spk.vendorandpurchaseordermanagementsystem.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}