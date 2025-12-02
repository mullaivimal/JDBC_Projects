package com.example.dao;

import java.util.List;
import java.util.Scanner;

import com.example.model.Student;

public interface StudentDao {
    public boolean saveStudent(Student student);
    Student findStudent(int id);
    List<Student> findAllStudents();
    boolean modifyStudent(Student student);
    boolean removeStudent(int id);
}
