package exp11;

import java.sql.*;

public class RetrieveStudents {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/varsha";
        String username = "root";
        String password = "varsha_28";

        try {
            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database connected successfully");

            // Create Statement
            Statement st = con.createStatement();

            // Execute SQL Query
            String query = "SELECT  FROM college";
            ResultSet rs = st.executeQuery(query);

            // Retrieve Records
            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Student Details");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " +
                                   rs.getString("department"));
                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No records found.");
            }

            // Close Resources
            rs.close();
            st.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException: \nJDBC Driver not available.");

        } catch (SQLException e) {

            if (e.getMessage().contains("Access denied")) {
                System.out.println("Access denied for user.");

            } else if (e.getMessage().contains("Unknown database")) {
                System.out.println("Connection failed / \nUnknown database error.");

            } else if (e.getMessage().contains("doesn't exist")) {
                System.out.println("SQL Exception: Table doesn't exist.");

            } else if (e.getMessage().contains("Communications link failure")) {
                System.out.println("Unable to connect to database. \nServer may be stopped.");

            } else if (e.getMessage().contains("syntax")) {
                System.out.println("SQLSyntaxErrorException: \nCheck SQL query.");

            } else {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");  
        System.out.println("Name:M.VARSHA "); 
        System.out.println("Reg.no:2117250020493"); 
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

    }
}
