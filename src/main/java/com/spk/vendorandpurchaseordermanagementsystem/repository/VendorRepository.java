package com.spk.vendorandpurchaseordermanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spk.vendorandpurchaseordermanagementsystem.entity.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long> {

}