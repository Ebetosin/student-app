package com.ebenezer.student_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository repository;

    @RequestMapping("/getStudents")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    };

    @RequestMapping("/addStudent")
    public void addStudent () {
        Student student = new Student();
        student.setName("Olamide");
        student.setAge(25);

        repository.save(student);
    }
}
