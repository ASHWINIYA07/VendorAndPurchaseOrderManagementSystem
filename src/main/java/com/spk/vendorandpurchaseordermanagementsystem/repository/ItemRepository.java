package com.spk.vendorandpurchaseordermanagementsystem.repository;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}