package com.example.tripcost;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    public static Connection connect() throws Exception {
        String url = "jdbc:mysql://localhost:3306/fuel_calculator_localization";
        String user = "root";
        String password = "1234";

        return DriverManager.getConnection(url, user, password);
    }
}