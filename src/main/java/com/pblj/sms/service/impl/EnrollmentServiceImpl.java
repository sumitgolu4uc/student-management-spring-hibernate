package com.pblj.sms.service.impl;

import com.pblj.sms.dao.CourseDao;
import com.pblj.sms.dao.EnrollmentDao;
import com.pblj.sms.dao.StudentDao;
import com.pblj.sms.model.Course;
import com.pblj.sms.model.Enrollment;
import com.pblj.sms.model.Student;
import com.pblj.sms.service.EnrollmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    @Resource
    private EnrollmentDao enrollmentDao;

    @Resource
    private StudentDao studentDao;

    @Resource
    private CourseDao courseDao;

    @Override
    public Long enroll(Long studentId, Long courseId) {
        Student student = studentDao.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        Course course = courseDao.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        Optional<Enrollment> existing = enrollmentDao.findByStudentAndCourse(studentId, courseId);
        if (existing.isPresent()) {
            return existing.get().getId();
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setPaid(false);
        return enrollmentDao.save(enrollment);
    }

    @Override
    public void unenroll(Long enrollmentId) {
        enrollmentDao.delete(enrollmentId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Enrollment> get(Long id) {
        return enrollmentDao.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Enrollment> getByStudentAndCourse(Long studentId, Long courseId) {
        return enrollmentDao.findByStudentAndCourse(studentId, courseId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enrollment> findByStudent(Long studentId) {
        return enrollmentDao.findByStudent(studentId);
    }
}


