package utils;

import java.sql.*;
import java.sql.SQLException;

public class DatabaseConnection {
    public static String getEmailAddress;
    public static String getPassword;

    public static void dbConnection(String userEmail) throws SQLException {
        //Get credentials from the paths class
        String dbURL = commons.Paths.DB_URL;
        String dbUsername = commons.Paths.DB_USERNAME;
        String dbPassword = commons.Paths.DB_PASSWORD;

        try (Connection connection = DriverManager.getConnection(dbURL, dbUsername, dbPassword)) {
            try (Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery("SELECT * FROM RestAssuredLogins where email = '" + userEmail + "'")) {

                while (result.next()) {
                    getEmailAddress = result.getString("email");
                    getPassword = result.getString("password");
                    System.out.println("Email: " + getEmailAddress + ", Password: " + getPassword);
                }
            } catch (SQLException e) {
                System.out.println("Error executing query: " + e.getMessage());
            }// Connection auto-closes here, even if exception occurs, preventing connection leaks
        }

    }





}
/*
SQL QUERIES FOR API Rest Assured Lesson 3
select * FROM
RestAssuredLogins ral

insert into RestAssuredLogins (email,password )
           VALUES ('Group3jacquelyne.stroman@hotmail.com' ,'7654321!');

SELECT * FROM RestAssuredLogins where email = "Group3jacquelyne.stroman@hotmail.com"

 */