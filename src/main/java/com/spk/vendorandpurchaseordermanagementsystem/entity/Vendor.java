package com.spk.vendorandpurchaseordermanagementsystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vendorId;

    private String vendorName;
    private String email;
    private String phone;
    private String address;
    private String status;
    private String productType; 

    @OneToMany(mappedBy = "vendor")
    @JsonManagedReference
    private List<PurchaseOrder> orders;
}