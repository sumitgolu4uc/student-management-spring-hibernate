package com.pblj.sms.dao.impl;

import com.pblj.sms.dao.EnrollmentDao;
import com.pblj.sms.model.Enrollment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentDaoImpl implements EnrollmentDao {

    @Resource
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Enrollment enrollment) {
        return (Long) currentSession().save(enrollment);
    }

    @Override
    public void update(Enrollment enrollment) {
        currentSession().update(enrollment);
    }

    @Override
    public void delete(Long id) {
        Enrollment e = currentSession().get(Enrollment.class, id);
        if (e != null) {
            currentSession().delete(e);
        }
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return Optional.ofNullable(currentSession().get(Enrollment.class, id));
    }

    @Override
    public Optional<Enrollment> findByStudentAndCourse(Long studentId, Long courseId) {
        Query<Enrollment> q = currentSession().createQuery(
                "from Enrollment e where e.student.id = :sid and e.course.id = :cid",
                Enrollment.class);
        q.setParameter("sid", studentId);
        q.setParameter("cid", courseId);
        return q.uniqueResultOptional();
    }

    @Override
    public List<Enrollment> findByStudent(Long studentId) {
        Query<Enrollment> q = currentSession().createQuery(
                "from Enrollment e where e.student.id = :sid",
                Enrollment.class);
        q.setParameter("sid", studentId);
        return q.list();
    }
}


