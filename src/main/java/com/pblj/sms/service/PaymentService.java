package com.pblj.sms.service;

import com.pblj.sms.model.Payment;
import java.util.List;

public interface PaymentService {
    Long pay(Long enrollmentId);
    void refund(Long paymentId);
    List<Payment> history(Long enrollmentId);
}


