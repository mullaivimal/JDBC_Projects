package com.example.service;

import java.util.List;
import java.util.Scanner;

import com.example.model.Student;

public interface StudentService {
    boolean addStudent();
    Student getStudent(int id);
    List<Student> getAllStudents();
    boolean updateStudent(Student student);
    boolean deleteStudent(int id);
}
