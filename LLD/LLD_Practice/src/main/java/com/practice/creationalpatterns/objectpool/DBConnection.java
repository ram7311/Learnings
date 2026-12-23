package com.practice.creationalpatterns.objectpool;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class  DBConnection{

    private Connection connection;

    public DBConnection() {
        try {
            connection = DriverManager.getConnection("local","","");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
