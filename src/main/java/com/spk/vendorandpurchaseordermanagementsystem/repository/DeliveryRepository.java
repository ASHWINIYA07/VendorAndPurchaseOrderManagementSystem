package com.spk.vendorandpurchaseordermanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spk.vendorandpurchaseordermanagementsystem.entity.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

}