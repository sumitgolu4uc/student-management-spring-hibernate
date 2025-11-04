package com.pblj.sms.service;

import com.pblj.sms.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    Long create(Student student);
    void update(Student student);
    void delete(Long id);
    Optional<Student> get(Long id);
    List<Student> list();
}


