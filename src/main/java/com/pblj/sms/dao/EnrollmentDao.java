package com.pblj.sms.dao;

import com.pblj.sms.model.Enrollment;
import java.util.List;
import java.util.Optional;

public interface EnrollmentDao {
    Long save(Enrollment enrollment);
    void update(Enrollment enrollment);
    void delete(Long id);
    Optional<Enrollment> findById(Long id);
    Optional<Enrollment> findByStudentAndCourse(Long studentId, Long courseId);
    List<Enrollment> findByStudent(Long studentId);
}


