package com.pblj.sms.dao;

import com.pblj.sms.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseDao {
    Long save(Course course);
    void update(Course course);
    void delete(Long id);
    Optional<Course> findById(Long id);
    Optional<Course> findByCode(String code);
    List<Course> findAll();
}


