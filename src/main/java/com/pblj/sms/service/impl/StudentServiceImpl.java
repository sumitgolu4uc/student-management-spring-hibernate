package com.pblj.sms.service.impl;

import com.pblj.sms.dao.StudentDao;
import com.pblj.sms.model.Student;
import com.pblj.sms.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Resource
    private StudentDao studentDao;

    @Override
    public Long create(Student student) {
        return studentDao.save(student);
    }

    @Override
    public void update(Student student) {
        studentDao.update(student);
    }

    @Override
    public void delete(Long id) {
        studentDao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Student> get(Long id) {
        return studentDao.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> list() {
        return studentDao.findAll();
    }
}


