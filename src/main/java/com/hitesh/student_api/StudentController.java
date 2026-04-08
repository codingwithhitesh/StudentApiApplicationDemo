package com.hitesh.student_api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*@RestController // Makes this a REST API
public class StudentController {

    private final StudentService studentService;

    // Constructor Injection (Industry Standard)
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/greet")
    public String greetStudent(@RequestParam String name) {
        return studentService.getProcessMessage(name);
    }
}*/
@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/add-student") // Change to POST for sending data
    public String addStudent(@RequestBody Student student) {
        // Now the 'Student' class is finally being used!
        return studentService.registerStudent(student);
    }
    @GetMapping("/all-students")
    public List<Student> showAll() {
        return studentService.getAllStudents();
    }
}