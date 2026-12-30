package com.msn.electricity_bill_management.controller;

import com.msn.electricity_bill_management.entity.ElectricityBillEntity;
import com.msn.electricity_bill_management.service.ElectricityBillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base : http://localhost:8431/bill
@RequestMapping("/bill")
public class ElectricityBillController {

    @Autowired
    ElectricityBillService electricityBillService;

    // POST : http://localhost:8431/bill
    @PostMapping
    ElectricityBillEntity createBill(@RequestBody ElectricityBillEntity electricityBillEntity) {
        return electricityBillService.createBill(electricityBillEntity);
    }

    // GET : http://localhost:8431/bill
    @GetMapping
    List<ElectricityBillEntity> getAllBills() {
        return electricityBillService.getAllBills();
    }

    // GET : http://localhost:8431/bill/getBillById/{id}
    @GetMapping("/getBillById/{id}")
    ElectricityBillEntity getBillById(@PathVariable("id") Long billId) {
        return electricityBillService.getBillById(billId);
    }

    // PUT : http://localhost:8431/bill/updateBillById/{id}
    @PutMapping("/updateBillById/{id}")
    ElectricityBillEntity updateBillById(@PathVariable("id") Long billId, @RequestBody ElectricityBillEntity electricityBillEntity) {
        return electricityBillService.updateBillById(electricityBillEntity, billId);
    }

    // DELETE : http://localhost:8431/bill/deleteBillById/{id}
    @DeleteMapping("/deleteBillById/{id}")
    String deleteBillById(@PathVariable("id") Long billId) {
        electricityBillService.deleteBillById(billId);
        return "Electricity Bill with Id " + billId + " has Deleted";
    }
}
