package com.pblj.sms.dao.impl;

import com.pblj.sms.dao.CourseDao;
import com.pblj.sms.model.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseDaoImpl implements CourseDao {

    @Resource
    private SessionFactory sessionFactory;

    private Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Long save(Course course) {
        return (Long) currentSession().save(course);
    }

    @Override
    public void update(Course course) {
        currentSession().update(course);
    }

    @Override
    public void delete(Long id) {
        Course c = currentSession().get(Course.class, id);
        if (c != null) {
            currentSession().delete(c);
        }
    }

    @Override
    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(currentSession().get(Course.class, id));
    }

    @Override
    public Optional<Course> findByCode(String code) {
        Query<Course> q = currentSession()
                .createQuery("from Course c where c.code = :code", Course.class);
        q.setParameter("code", code);
        return q.uniqueResultOptional();
    }

    @Override
    public List<Course> findAll() {
        return currentSession().createQuery("from Course", Course.class).list();
    }
}


