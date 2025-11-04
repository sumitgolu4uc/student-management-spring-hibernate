package com.pblj.sms.dao;

import com.pblj.sms.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentDao {
    Long save(Student student);
    void update(Student student);
    void delete(Long id);
    Optional<Student> findById(Long id);
    Optional<Student> findByEmail(String email);
    List<Student> findAll();
}


