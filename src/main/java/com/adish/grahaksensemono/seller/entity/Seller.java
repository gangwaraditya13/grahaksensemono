package com.adish.grahaksensemono.seller.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "sellers")
@Data
public class Seller implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String companyName;

    @Column(nullable = false)
    private String businessAddress;

    private String businessPhone;

    private boolean status;

    private boolean verify;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}