package com.nauru.vehicle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nauru.vehicle.model.PaymentInfo;
@Repository("paymentRepository")
public interface PaymentInfoRepository extends JpaRepository<PaymentInfo, Long> {

}
