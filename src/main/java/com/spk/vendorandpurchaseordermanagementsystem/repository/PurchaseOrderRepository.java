package com.spk.vendorandpurchaseordermanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spk.vendorandpurchaseordermanagementsystem.entity.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
}