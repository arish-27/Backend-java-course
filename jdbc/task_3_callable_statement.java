package jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class task_3_callable_statement {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            try (CallableStatement csInsert = con.prepareCall("{call insertStudent(?, ?, ?, ?)}")) {
                csInsert.setInt(1, 2);
                csInsert.setString(2, "Kumar");
                csInsert.setInt(3, 88);
                csInsert.setString(4, "Madurai");
                csInsert.execute();
            }

            try (CallableStatement csUpdate = con.prepareCall("{call updateStudentMark(?, ?)}")) {
                csUpdate.setInt(1, 2);
                csUpdate.setInt(2, 92);
                csUpdate.execute();
            }

            try (CallableStatement csDetails = con.prepareCall("{call getStudentDetails(?)}")) {
                csDetails.setInt(1, 2);
                try (ResultSet rs = csDetails.executeQuery()) {
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getInt("mark") + " " + rs.getString("city"));
                    }
                }
            }

            try (CallableStatement csMark = con.prepareCall("{call getStudentMark(?, ?)}")) {
                csMark.setInt(1, 2);
                csMark.registerOutParameter(2, Types.INTEGER);
                csMark.execute();
                System.out.println("Mark: " + csMark.getInt(2));
            }

            try (CallableStatement csDelete = con.prepareCall("{call deleteStudent(?)}")) {
                csDelete.setInt(1, 2);
                csDelete.execute();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
