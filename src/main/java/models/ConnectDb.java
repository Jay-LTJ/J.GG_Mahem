package models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDb {

    private Connection connection;

    public ConnectDb() {

        String url = "jdbc:sqlite:database.db";

        try {

            connection = DriverManager.getConnection(url);
            System.out.println("Database connection established");

        }catch(SQLException e) {

            e.printStackTrace();

        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {

        try {

            if(connection != null) {
                connection.close();
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

}
