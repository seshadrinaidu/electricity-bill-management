package com.msn.electricity_bill_management.repository;

import com.msn.electricity_bill_management.entity.ElectricityBillEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectricityBillRepo extends JpaRepository<ElectricityBillEntity,Long> {
}
