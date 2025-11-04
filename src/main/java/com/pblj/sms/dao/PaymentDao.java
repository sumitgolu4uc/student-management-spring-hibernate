package com.pblj.sms.dao;

import com.pblj.sms.model.Payment;
import java.util.List;
import java.util.Optional;

public interface PaymentDao {
    Long save(Payment payment);
    void update(Payment payment);
    Optional<Payment> findById(Long id);
    List<Payment> findByEnrollment(Long enrollmentId);
}


