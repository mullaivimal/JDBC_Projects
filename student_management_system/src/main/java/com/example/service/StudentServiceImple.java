package com.example.service;

import java.util.List;

import com.example.dao.StudentDao;
import com.example.dao.StudentDaoImple;
import com.example.model.Student;
import com.example.util.InputUtil;
import com.example.util.ValidationUtil;

public class StudentServiceImple implements StudentService{

    //private Scanner sc = new Scanner(System.in);

    private StudentDao dao = new StudentDaoImple();

    public boolean addStudent(){

        int id = InputUtil.getInt("Enter the ID : ");
        while(!ValidationUtil.isVaildId(id)){
            System.out.println("Invalid");
            id = InputUtil.getInt("Enter the ID : ");
        }

        String name = InputUtil.getString("Enter the name : ");
        while(!ValidationUtil.isValidName(name)){
           System.out.println("Invalid"); 
           name = InputUtil.getString("Enter the name : ");
        }
        
        int age = InputUtil.getInt("Enter the age : ");
        while(!ValidationUtil.isvalidAge(age)){
            System.out.println("Invalid");
            age = InputUtil.getInt("Enter the age : ");
        }

        String email = InputUtil.getString("Enter the email : ");
        while(!ValidationUtil.isValidEmail(email)){
            System.out.println("Invalid");
            email = InputUtil.getString("Enter the email : ");
        }
        Student student = new Student(id, name, age, email);
        return dao.saveStudent(student);
    }


    @Override
    public Student getStudent(int id) {
        return dao.findStudent(id);
    }

    @Override
    public List<Student> getAllStudents() {
        return dao.findAllStudents();
    }

    @Override
    public boolean updateStudent(Student student) {
        return dao.modifyStudent(student);
    }

    @Override
    public boolean deleteStudent(int id) {
       return dao.removeStudent(id);
    }
}
