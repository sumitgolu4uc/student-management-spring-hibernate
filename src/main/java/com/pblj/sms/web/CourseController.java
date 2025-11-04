package com.pblj.sms.web;

import com.pblj.sms.model.Course;
import com.pblj.sms.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.math.BigDecimal;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Resource
    private CourseService courseService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.list());
        model.addAttribute("course", new Course());
        return "courses";
    }

    @PostMapping
    public String create(@ModelAttribute("course") Course course) {
        if (course.getFee() == null) { course.setFee(new BigDecimal("0")); }
        courseService.create(course);
        return "redirect:/courses";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        courseService.delete(id);
        return "redirect:/courses";
    }
}


