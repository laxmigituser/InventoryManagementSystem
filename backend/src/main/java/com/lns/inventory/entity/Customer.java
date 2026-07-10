package com.lns.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Customer name is required")
    private String customerName;

    @Column(nullable = false, unique = true)
    @Email(message = "Invalid email")
    private String email;

    @Column(nullable = false, unique = true)
    private String phone;

    private String address;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    @Column(nullable = false)
    private Boolean status = true;
}
