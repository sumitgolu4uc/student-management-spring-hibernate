package com.pblj.sms.service;

import com.pblj.sms.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseService {
    Long create(Course course);
    void update(Course course);
    void delete(Long id);
    Optional<Course> get(Long id);
    Optional<Course> getByCode(String code);
    List<Course> list();
}


