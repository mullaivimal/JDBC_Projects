package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final static String URL = "jdbc:mysql://localhost:3306/student_management_system";
    private final static String USER = "root";
    private final static String PWD = "root";

    public static Connection getConnection(){
        Connection connection = null;
        try{
            connection = DriverManager.getConnection(URL, USER, PWD);
        } catch (SQLException e){
            e.printStackTrace();
        }
        return connection;
    }
}
