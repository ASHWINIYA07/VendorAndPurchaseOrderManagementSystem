package com.spk.vendorandpurchaseordermanagementsystem.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spk.vendorandpurchaseordermanagementsystem.entity.Vendor;
import com.spk.vendorandpurchaseordermanagementsystem.repository.VendorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VendorService {

    private final VendorRepository vendorRepository;

    public Vendor addVendor(Vendor vendor){
        return vendorRepository.save(vendor);
    }

    public List<Vendor> getAllVendors(){
        return vendorRepository.findAll();
    }

    public void deleteVendor(Long id){
        vendorRepository.deleteById(id);
    }

    public Vendor getVendorById(Long vendorId) {
        return vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
    }

    public Vendor updateVendor(Long vendorId, Vendor vendor) {
        Vendor existing = getVendorById(vendorId);
        existing.setVendorName(vendor.getVendorName());
        existing.setEmail(vendor.getEmail());
        existing.setPhone(vendor.getPhone());
        existing.setAddress(vendor.getAddress());
        existing.setStatus(vendor.getStatus());
        existing.setProductType(vendor.getProductType());
        return vendorRepository.save(existing);
    }
}