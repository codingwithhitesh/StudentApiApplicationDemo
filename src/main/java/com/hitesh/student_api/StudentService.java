package com.hitesh.student_api;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/*@Service
public class StudentService {
    public String getProcessMessage(String name) {
        System.out.println("Console: Processing student " + name); // Console only
        return "Student " + name + " has been registered successfully!"; // For Postman
    }
}*/

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    // Now we accept the WHOLE Student object instead of just a String
        public String registerStudent(Student student) {
        System.out.println("Console: Saving Student ID " + student.getId() + " to Database...");
        students.add(student);
        return "Successfully registered " + student.getName() + " with ID: " + student.getId();

    }
    // Add this method to return the whole list
    public List<Student> getAllStudents() {
        return students;
    }
}