package com.smartordermanagement.paymentservice.Repository;

import com.smartordermanagement.paymentservice.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long>
{


}