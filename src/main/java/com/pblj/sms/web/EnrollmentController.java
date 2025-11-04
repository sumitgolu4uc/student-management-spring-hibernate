package com.pblj.sms.web;

import com.pblj.sms.model.Enrollment;
import com.pblj.sms.model.Payment;
import com.pblj.sms.service.CourseService;
import com.pblj.sms.service.EnrollmentService;
import com.pblj.sms.service.PaymentService;
import com.pblj.sms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Resource private EnrollmentService enrollmentService;
    @Resource private StudentService studentService;
    @Resource private CourseService courseService;
    @Resource private PaymentService paymentService;

    @GetMapping
    public String page(Model model) {
        model.addAttribute("students", studentService.list());
        model.addAttribute("courses", courseService.list());
        return "enrollments";
    }

    @PostMapping
    public String enroll(@RequestParam Long studentId, @RequestParam Long courseId) {
        enrollmentService.enroll(studentId, courseId);
        return "redirect:/enrollments";
    }

    @PostMapping("/{enrollmentId}/pay")
    public String pay(@PathVariable Long enrollmentId) {
        paymentService.pay(enrollmentId);
        return "redirect:/enrollments";
    }

    @PostMapping("/payments/{paymentId}/refund")
    public String refund(@PathVariable Long paymentId) {
        paymentService.refund(paymentId);
        return "redirect:/enrollments";
    }
}


