package com.pblj.sms.service.impl;

import com.pblj.sms.dao.CourseDao;
import com.pblj.sms.model.Course;
import com.pblj.sms.service.CourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    @Resource
    private CourseDao courseDao;

    @Override
    public Long create(Course course) {
        return courseDao.save(course);
    }

    @Override
    public void update(Course course) {
        courseDao.update(course);
    }

    @Override
    public void delete(Long id) {
        courseDao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Course> get(Long id) {
        return courseDao.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Course> getByCode(String code) {
        return courseDao.findByCode(code);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Course> list() {
        return courseDao.findAll();
    }
}


