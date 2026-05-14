package dao;
import java.io.IOException;
import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

import util.DBConnection;
public class AdminDashboardDAO {
	
	Connection con;

    public AdminDashboardDAO() throws IOException {
        con = DBConnection.getConnection();
    }

    // 1. COUNT METHODS

    public int getStudentCount() {
        return getCount("student");
    }

    public int getProfessorCount() {
        return getCount("professor");
    }

    public int getDepartmentCount() {
        return getCount("department");
    }

    private int getCount(String table) {
        int count = 0;

        try {
            String sql = "SELECT COUNT(*) FROM " + table;
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    // 2. CHART DATA

    public Map<String, int[]> getTaskStats() {

        Map<String, int[]> map = new LinkedHashMap<>();

        try {
            String sql =
            "SELECT c.className, " +
            "SUM(CASE WHEN tc.tcatName='Assignment' THEN 1 ELSE 0 END) AS assignments, " +
            "SUM(CASE WHEN tc.tcatName='Quiz' THEN 1 ELSE 0 END) AS quizzes " +
            "FROM task t " +
            "JOIN class c ON t.classId = c.classId " +
            "JOIN task_category tc ON t.tcatId = tc.tcatId " +
            "GROUP BY c.className";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String className = rs.getString("className");
                int assignments = rs.getInt("assignments");
                int quizzes = rs.getInt("quizzes");

                map.put(className, new int[]{assignments, quizzes});
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return map;
    }

}
