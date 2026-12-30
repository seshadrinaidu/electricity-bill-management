package com.msn.electricity_bill_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "electricity_bills")
@Setter
@Getter
public class ElectricityBillEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long billId;
    private String consumerNumber;
    private String consumerName;
    private String meterNumber;
    private Integer unitsConsumed;
    private BigDecimal ratePerUnit;
    private BigDecimal totalAmount;
    private String billingMonth;
    private String paymentStatus;
}
