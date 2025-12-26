import java.sql.*;

public class MySQLConnect {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/college";
        String user = "root";
        String password = "2674";

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection successful!");

            // Create statement and execute query
            Statement stmt = con.createStatement();

            // create table
            // stmt.executeUpdate("create table student(Rno int, name varchar(20),branch varchar(20))");

            // insertion
            // String insertQuery = "INSERT INTO student (Rno, name, branch) VALUES (4, 'Meghana', 'IT')";
            // int rows = stmt.executeUpdate(insertQuery);

            // if (rows > 0) {
            //     System.out.println("Data inserted successfully!");
            // } else {
            //     System.out.println("Insert failed.");
            // }

            // Select query
            // String selectQuery = "SELECT * FROM student";
            // ResultSet rs = stmt.executeQuery(selectQuery);

            // Print results
            // System.out.println("Rno\tName\tBranch");
            // while (rs.next()) {
            //     int rno = rs.getInt("Rno");
            //     String name = rs.getString("name");
            //     String branch = rs.getString("branch");
            //     System.out.println(rno + "\t" + name + "\t" + branch);
            // }

            // update

            // String updateQuery = "UPDATE student SET branch = 'AI' WHERE Rno = 4";
            // int rows = stmt.executeUpdate(updateQuery);

            // if (rows > 0) {
            //     System.out.println("Updated successfully!");
            // } else {
            //     System.out.println("No rows updated.");
            // }

            // Delete query

            // String deleteQuery = "DELETE FROM student WHERE Rno = 4";
            // int rows = stmt.executeUpdate(deleteQuery);

            // if (rows > 0) {
            //     System.out.println("Deleted successfully!");
            // } else {
            //     System.out.println("No rows deleted.");
            // }            





            // Close connection
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
