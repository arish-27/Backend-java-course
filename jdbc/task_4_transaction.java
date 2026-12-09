package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

public class task_4_transaction {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement()) {

            con.setAutoCommit(false);

            st.executeUpdate("INSERT INTO student VALUES (10, 'Arish', 90, 'Chennai')");
            st.executeUpdate("INSERT INTO student VALUES (11, 'Bala', 85, 'Coimbatore')");
            con.commit();

            st.executeUpdate("INSERT INTO student VALUES (12, 'Temp', 50, 'Salem')");
            con.rollback();

            st.executeUpdate("INSERT INTO student VALUES (13, 'Divya', 78, 'Trichy')");
            Savepoint sp = con.setSavepoint("afterFirst");
            st.executeUpdate("INSERT INTO student VALUES (14, 'Ezhil', 82, 'Erode')");
            st.executeUpdate("INSERT INTO student VALUES (15, 'Farhan', 75, 'Vellore')");
            con.rollback(sp);
            con.commit();

            try (PreparedStatement ps = con.prepareStatement("INSERT INTO student VALUES (?, ?, ?, ?)")) {
                int[] ids = {16, 17, 18, 19, 20};
                String[] names = {"Gopi", "Hari", "Indhu", "Jaya", "Kavin"};
                int[] marks = {70, 88, 91, 65, 84};
                String[] cities = {"Chennai", "Madurai", "Salem", "Trichy", "Erode"};

                for (int i = 0; i < 5; i++) {
                    ps.setInt(1, ids[i]);
                    ps.setString(2, names[i]);
                    ps.setInt(3, marks[i]);
                    ps.setString(4, cities[i]);
                    ps.addBatch();
                }
                ps.executeBatch();
                con.commit();
            }

            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM student")) {
                if (rs.next()) {
                    System.out.println("Total Students: " + rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
