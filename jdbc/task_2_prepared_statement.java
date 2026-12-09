package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class task_2_prepared_statement {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter ID, Name, Mark, City to insert: ");
            int id = sc.nextInt();
            String name = sc.next();
            int mark = sc.nextInt();
            String city = sc.next();

            try (PreparedStatement psInsert = con.prepareStatement("INSERT INTO student VALUES (?, ?, ?, ?)")) {
                psInsert.setInt(1, id);
                psInsert.setString(2, name);
                psInsert.setInt(3, mark);
                psInsert.setString(4, city);
                psInsert.executeUpdate();
            }

            System.out.print("Enter ID and new Mark to update: ");
            int updateId = sc.nextInt();
            int newMark = sc.nextInt();

            try (PreparedStatement psUpdate = con.prepareStatement("UPDATE student SET mark = ? WHERE id = ?")) {
                psUpdate.setInt(1, newMark);
                psUpdate.setInt(2, updateId);
                psUpdate.executeUpdate();
            }

            System.out.print("Enter ID to display details: ");
            int searchId = sc.nextInt();

            try (PreparedStatement psSelectId = con.prepareStatement("SELECT * FROM student WHERE id = ?")) {
                psSelectId.setInt(1, searchId);
                try (ResultSet rs = psSelectId.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getInt("mark") + " " + rs.getString("city"));
                    }
                }
            }

            System.out.print("Enter City to display students: ");
            String searchCity = sc.next();

            try (PreparedStatement psSelectCity = con.prepareStatement("SELECT * FROM student WHERE city = ?")) {
                psSelectCity.setString(1, searchCity);
                try (ResultSet rs = psSelectCity.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getInt("mark") + " " + rs.getString("city"));
                    }
                }
            }

            System.out.print("Enter ID to delete: ");
            int deleteId = sc.nextInt();

            try (PreparedStatement psDelete = con.prepareStatement("DELETE FROM student WHERE id = ?")) {
                psDelete.setInt(1, deleteId);
                psDelete.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
