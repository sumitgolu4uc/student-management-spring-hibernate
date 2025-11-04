package com.pblj.sms.service.impl;

import com.pblj.sms.dao.EnrollmentDao;
import com.pblj.sms.dao.PaymentDao;
import com.pblj.sms.model.Enrollment;
import com.pblj.sms.model.Payment;
import com.pblj.sms.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    @Resource
    private PaymentDao paymentDao;

    @Resource
    private EnrollmentDao enrollmentDao;

    @Override
    public Long pay(Long enrollmentId) {
        Enrollment enrollment = enrollmentDao.findById(enrollmentId)
                .orElseThrow(() -> new IllegalArgumentException("Enrollment not found"));

        if (enrollment.isPaid()) {
            throw new IllegalStateException("Already paid");
        }

        BigDecimal amount = enrollment.getCourse().getFee();
        Payment p = new Payment();
        p.setEnrollment(enrollment);
        p.setAmount(amount);
        Long pid = paymentDao.save(p);
        enrollment.setPaid(true);
        enrollmentDao.update(enrollment);
        return pid;
    }

    @Override
    public void refund(Long paymentId) {
        Payment payment = paymentDao.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found"));
        if (payment.getStatus() == Payment.Status.REFUNDED) {
            return;
        }
        payment.setStatus(Payment.Status.REFUNDED);
        paymentDao.update(payment);
        Enrollment enrollment = payment.getEnrollment();
        enrollment.setPaid(false);
        enrollmentDao.update(enrollment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Payment> history(Long enrollmentId) {
        return paymentDao.findByEnrollment(enrollmentId);
    }
}


