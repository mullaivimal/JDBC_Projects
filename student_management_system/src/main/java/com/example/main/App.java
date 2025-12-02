package com.example.main;

import java.util.List;
import java.util.Scanner;

import com.example.model.Student;
import com.example.service.StudentService;
import com.example.service.StudentServiceImple;
import com.example.util.InputUtil;

/**
 * Hello world!
 *
 */
public class App 
{
    private static Scanner sc = new Scanner(System.in);
    private static StudentService service = new StudentServiceImple();
    public static void main( String[] args )
    {
        while(true){
        System.out.println("1. Add student");
        System.out.println("2. Find student");
        System.out.println("3. Find all students");
        System.out.println("4. Update student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter the Option : ");
        int option = sc.nextInt();
        switch (option) {
            case 1:
                //System.out.print("Enter the id   : ");
                //int id = InputUtil.getInt("Enter the id   : ");
               // System.out.print("Enter the name : ");
                //String name = InputUtil.getString("Enter the name : ");
                // System.out.print("Enter the age  : ");
                // int age = sc.nextInt();mh m 
                // System.out.print("Enter the email: ");
                // String email = sc.next();
                // Student student = new Student(id, name, age, email);
                // System.out.println(service.addStudent(student)?"Student details added":"Failed");
                System.out.println(service.addStudent() ? "Added" : "Error");
                break;
        // case 2:
        //     System.out.print("Enter the id : ");
        //     id = sc.nextInt();
        //     student = service.getStudent(id);
        //     if(student!=null)
        //         System.out.println(student);
        //     break;
        // case 3:
        //     List<Student> students = service.getAllStudents();
        //     System.out.println(!students.isEmpty()? students : "No record Found");
        // case 4:
        //     System.out.print("Enter the ID : ");
        //     id = sc.nextInt();
        //     student = service.getStudent(id);
        //     if(student!=null){
        //         System.out.print("Enter the name : ");
        //         student.setName(sc.next());
        //         System.out.print("Enter the age  : ");
        //         student.setAge(sc.nextInt());
        //         System.out.print("Enter the email : ");
        //         student.setEmail(sc.next());
        //         System.out.println(service.updateStudent(student) ? "Updated" : "Error");
        //     }
        //     break;
        // case 5:
        //     System.out.print("Enter the ID : ");
        //     id = sc.nextInt();
        //     if(service.deleteStudent(id))
        //         System.out.println("Deleted");
        //     break;
        case 6:
            System.exit(0);
            default:
            break;
        }
        }
    }
}
