package com.msn.electricity_bill_management.service;

import com.msn.electricity_bill_management.entity.ElectricityBillEntity;

import java.util.List;

public interface ElectricityBillService {

    // Create / generate a new electricity bill
    ElectricityBillEntity createBill(ElectricityBillEntity billEntity);

    // Get all electricity bills
    List<ElectricityBillEntity> getAllBills();

    // Get a single electricity bill by billId
    ElectricityBillEntity getBillById(Long billId);

    // Update electricity bill details by billId
    ElectricityBillEntity updateBillById(ElectricityBillEntity billEntity, Long billId);

    // Delete an electricity bill by billId
    void deleteBillById(Long billId);
}
