package com.pblj.sms.web;

import com.pblj.sms.model.Student;
import com.pblj.sms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.time.LocalDate;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Resource
    private StudentService studentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.list());
        model.addAttribute("student", new Student());
        return "students";
    }

    @PostMapping
    public String create(@ModelAttribute("student") @Valid Student student, BindingResult br) {
        if (student.getDateOfBirth() == null) {
            student.setDateOfBirth(LocalDate.of(2000,1,1));
        }
        if (br.hasErrors()) {
            return "redirect:/students";
        }
        studentService.create(student);
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        studentService.delete(id);
        return "redirect:/students";
    }
}


