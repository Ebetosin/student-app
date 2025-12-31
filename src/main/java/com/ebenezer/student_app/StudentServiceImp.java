package com.ebenezer.student_app;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImp implements StudentService {

    @Autowired
    private StudentRepository repository;


    @Override
    public List<Student> getAllStudents() {
        // Fetch all students from the repository
        List<Student> students = repository.findAll();

        // Optional: return empty list instead of null to avoid null checks elsewhere
        if (students != null) {
            return students;
        } else {
            return List.of(); // returns an immutable empty list
        }
    }

//    @Override
//    public void addStudent() {
//        Student student = new Student();
//        student.setName("Olamide");
//        student.setAge(25);
//
//        repository.save(student);
//    }

}
