package com.vehicle.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
        	System.out.println("db connect entered");
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("successfully created");
            // Connect to Database
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vehicle_management",
                    "root",
                    "Quattrors6@");

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}

