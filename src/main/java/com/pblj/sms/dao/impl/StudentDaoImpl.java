package com.pblj.sms.dao.impl;

import com.pblj.sms.dao.StudentDao;
import com.pblj.sms.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentDaoImpl implements StudentDao {

    @Resource
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Student student) {
        return (Long) currentSession().save(student);
    }

    @Override
    public void update(Student student) {
        currentSession().update(student);
    }

    @Override
    public void delete(Long id) {
        Student s = currentSession().get(Student.class, id);
        if (s != null) {
            currentSession().delete(s);
        }
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(currentSession().get(Student.class, id));
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        Query<Student> q = currentSession()
                .createQuery("from Student s where s.email = :email", Student.class);
        q.setParameter("email", email);
        return q.uniqueResultOptional();
    }

    @Override
    public List<Student> findAll() {
        return currentSession().createQuery("from Student", Student.class).list();
    }
}


