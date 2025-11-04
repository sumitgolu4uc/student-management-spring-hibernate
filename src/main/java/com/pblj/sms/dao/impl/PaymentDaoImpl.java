package com.pblj.sms.dao.impl;

import com.pblj.sms.dao.PaymentDao;
import com.pblj.sms.model.Payment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Repository
public class PaymentDaoImpl implements PaymentDao {

    @Resource
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Payment payment) {
        return (Long) currentSession().save(payment);
    }

    @Override
    public void update(Payment payment) {
        currentSession().update(payment);
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return Optional.ofNullable(currentSession().get(Payment.class, id));
    }

    @Override
    public List<Payment> findByEnrollment(Long enrollmentId) {
        Query<Payment> q = currentSession().createQuery(
                "from Payment p where p.enrollment.id = :eid order by p.createdAt desc",
                Payment.class);
        q.setParameter("eid", enrollmentId);
        return q.list();
    }
}


