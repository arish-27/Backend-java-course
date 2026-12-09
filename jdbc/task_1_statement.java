package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class task_1_statement {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement()) {

            st.executeUpdate("INSERT INTO student VALUES (1, 'Arun', 85, 'Chennai')");

            ResultSet rsAll = st.executeQuery("SELECT * FROM student");
            while (rsAll.next()) {
                System.out.println(rsAll.getInt("id") + " " + rsAll.getString("name") + " " + rsAll.getInt("mark") + " " + rsAll.getString("city"));
            }

            st.executeUpdate("UPDATE student SET mark = 95 WHERE name = 'Arun'");

            st.executeUpdate("DELETE FROM student WHERE id = 3");

            ResultSet rsTop = st.executeQuery("SELECT * FROM student WHERE mark > 80");
            while (rsTop.next()) {
                System.out.println(rsTop.getInt("id") + " " + rsTop.getString("name") + " " + rsTop.getInt("mark") + " " + rsTop.getString("city"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
