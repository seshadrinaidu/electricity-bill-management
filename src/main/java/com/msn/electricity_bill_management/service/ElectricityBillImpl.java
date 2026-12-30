package com.msn.electricity_bill_management.service;

import com.msn.electricity_bill_management.entity.ElectricityBillEntity;
import com.msn.electricity_bill_management.repository.ElectricityBillRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElectricityBillImpl implements ElectricityBillService{
    @Autowired
    ElectricityBillRepo electricityBillRepo;
    @Override
    public ElectricityBillEntity createBill(ElectricityBillEntity billEntity) {
        return electricityBillRepo.save(billEntity);
    }

    @Override
    public List<ElectricityBillEntity> getAllBills() {
        return electricityBillRepo.findAll();
    }

    @Override
    public ElectricityBillEntity getBillById(Long billId) {
        return electricityBillRepo.findById(billId).get();
    }

    @Override
    public ElectricityBillEntity updateBillById(ElectricityBillEntity billEntity, Long billId) {
        ElectricityBillEntity existingBill = getBillById(billId);
        existingBill.setConsumerNumber(billEntity.getConsumerNumber());
        existingBill.setConsumerName(billEntity.getConsumerName());
        existingBill.setMeterNumber(billEntity.getMeterNumber());
        existingBill.setUnitsConsumed(billEntity.getUnitsConsumed());
        existingBill.setRatePerUnit(billEntity.getRatePerUnit());
        existingBill.setTotalAmount(billEntity.getTotalAmount());
        existingBill.setBillingMonth(billEntity.getBillingMonth());
        existingBill.setPaymentStatus(billEntity.getPaymentStatus());
        return electricityBillRepo.save(existingBill);
    }


    @Override
    public void deleteBillById(Long billId) {
        electricityBillRepo.deleteById(billId);
    }
}
