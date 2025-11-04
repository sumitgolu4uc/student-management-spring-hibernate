package com.pblj.sms;

import com.pblj.sms.config.AppConfig;
import com.pblj.sms.model.Course;
import com.pblj.sms.model.Enrollment;
import com.pblj.sms.model.Payment;
import com.pblj.sms.model.Student;
import com.pblj.sms.service.CourseService;
import com.pblj.sms.service.EnrollmentService;
import com.pblj.sms.service.PaymentService;
import com.pblj.sms.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService studentService = ctx.getBean(StudentService.class);
            CourseService courseService = ctx.getBean(CourseService.class);
            EnrollmentService enrollmentService = ctx.getBean(EnrollmentService.class);
            PaymentService paymentService = ctx.getBean(PaymentService.class);

            seedIfEmpty(studentService, courseService);

            Scanner scanner = new Scanner(System.in);
            boolean running = true;
            while (running) {
                System.out.println("\n=== Online Student Management System ===");
                System.out.println("1. List Students");
                System.out.println("2. Add Student");
                System.out.println("3. Update Student Name");
                System.out.println("4. Delete Student");
                System.out.println("5. List Courses");
                System.out.println("6. Add Course");
                System.out.println("7. Enroll Student to Course");
                System.out.println("8. Pay Course Fee");
                System.out.println("9. Refund Payment");
                System.out.println("10. Enrollment Payments History");
                System.out.println("0. Exit");
                System.out.print("Select: ");
                String choice = scanner.nextLine();

                try {
                    switch (choice) {
                        case "1":
                            studentService.list().forEach(s ->
                                    System.out.println(s.getId() + ": " + s.getName() + " (" + s.getEmail() + ")"));
                            break;
                        case "2":
                            System.out.print("Name: ");
                            String name = scanner.nextLine();
                            System.out.print("Email: ");
                            String email = scanner.nextLine();
                            Student st = new Student();
                            st.setName(name);
                            st.setEmail(email);
                            st.setDateOfBirth(LocalDate.of(2000, 1, 1));
                            Long sid = studentService.create(st);
                            System.out.println("Created student id=" + sid);
                            break;
                        case "3":
                            System.out.print("Student ID: ");
                            Long sidUp = Long.parseLong(scanner.nextLine());
                            Optional<Student> os = studentService.get(sidUp);
                            if (os.isEmpty()) { System.out.println("Not found"); break; }
                            System.out.print("New Name: ");
                            String nn = scanner.nextLine();
                            Student su = os.get();
                            su.setName(nn);
                            studentService.update(su);
                            System.out.println("Updated.");
                            break;
                        case "4":
                            System.out.print("Student ID to delete: ");
                            Long sidDel = Long.parseLong(scanner.nextLine());
                            studentService.delete(sidDel);
                            System.out.println("Deleted if existed.");
                            break;
                        case "5":
                            courseService.list().forEach(c ->
                                    System.out.println(c.getId() + ": " + c.getCode() + " - " + c.getTitle() + " fee=" + c.getFee()));
                            break;
                        case "6":
                            System.out.print("Course Code: ");
                            String code = scanner.nextLine();
                            System.out.print("Course Title: ");
                            String title = scanner.nextLine();
                            System.out.print("Fee (e.g., 10000): ");
                            BigDecimal fee = new BigDecimal(scanner.nextLine());
                            Course c = new Course();
                            c.setCode(code);
                            c.setTitle(title);
                            c.setFee(fee);
                            Long cid = courseService.create(c);
                            System.out.println("Created course id=" + cid);
                            break;
                        case "7":
                            System.out.print("Student ID: ");
                            Long esid = Long.parseLong(scanner.nextLine());
                            System.out.print("Course ID: ");
                            Long ecid = Long.parseLong(scanner.nextLine());
                            Long eid = enrollmentService.enroll(esid, ecid);
                            System.out.println("Enrollment id=" + eid);
                            break;
                        case "8":
                            System.out.print("Enrollment ID: ");
                            Long peid = Long.parseLong(scanner.nextLine());
                            Long pid = paymentService.pay(peid);
                            System.out.println("Payment id=" + pid + " DONE");
                            break;
                        case "9":
                            System.out.print("Payment ID to refund: ");
                            Long rpid = Long.parseLong(scanner.nextLine());
                            paymentService.refund(rpid);
                            System.out.println("Refund DONE");
                            break;
                        case "10":
                            System.out.print("Enrollment ID: ");
                            Long heid = Long.parseLong(scanner.nextLine());
                            List<Payment> payments = paymentService.history(heid);
                            payments.forEach(p -> System.out.println(p.getId() + ": " + p.getAmount() + " " + p.getStatus() + " at " + p.getCreatedAt()));
                            break;
                        case "0":
                            running = false;
                            break;
                        default:
                            System.out.println("Invalid.");
                    }
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        }
    }

    private static void seedIfEmpty(StudentService studentService, CourseService courseService) {
        if (studentService.list().isEmpty()) {
            Student s = new Student();
            s.setName("Demo Student");
            s.setEmail("student@example.com");
            s.setDateOfBirth(LocalDate.of(2001, 5, 1));
            studentService.create(s);
        }
        if (courseService.list().isEmpty()) {
            Course c1 = new Course();
            c1.setCode("JAVA101");
            c1.setTitle("Core Java Basics");
            c1.setFee(new BigDecimal("7500"));
            courseService.create(c1);

            Course c2 = new Course();
            c2.setCode("SPR201");
            c2.setTitle("Spring + Hibernate");
            c2.setFee(new BigDecimal("12000"));
            courseService.create(c2);
        }
    }
}


