package com.pblj.sms.service;

import com.pblj.sms.model.Enrollment;
import java.util.List;
import java.util.Optional;

public interface EnrollmentService {
    Long enroll(Long studentId, Long courseId);
    void unenroll(Long enrollmentId);
    Optional<Enrollment> get(Long id);
    Optional<Enrollment> getByStudentAndCourse(Long studentId, Long courseId);
    List<Enrollment> findByStudent(Long studentId);
}


