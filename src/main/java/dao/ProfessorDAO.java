package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import model.Professor;
import util.DBConnection;

public class ProfessorDAO {
	public boolean addProfessor(String email, String name, String password, int deptId) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "insert into professor(profName, profEmail, password, deptId) values(?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, password); 
	        ps.setInt(4, deptId);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public List<model.Professor> getAllProfessors() {
	    List<model.Professor> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "select p.profId, p.profName, p.profEmail, d.name " +
	                     "from professor p join department d ON p.deptId = d.deptId";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Professor p = new Professor();
	            p.setProfId(rs.getInt("profId"));
	            p.setProfName(rs.getString("profName"));
	            p.setProfEmail(rs.getString("profEmail"));

	            // NEW FIELD (important)
	            p.setDeptName(rs.getString("name"));

	            list.add(p);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	
	public boolean deleteProfessor(int id) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "delete from professor where profId=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        if(rows > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public Professor getProfessorById(int id) {
	    Professor p = new Professor();

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "select * from professor where profId=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            p.setProfId(rs.getInt("profId"));
	            p.setProfName(rs.getString("profName"));
	            p.setProfEmail(rs.getString("profEmail"));
	            p.setDeptId(rs.getInt("deptId"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return p;
	}
	
	
	public boolean updateProfessor(int id, String name, String email, int dId) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();
	        String sql = "update professor set profName=?, profEmail=?, deptId=? where profId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setInt(3, dId);
	        ps.setInt(4, id);

	        int rows = ps.executeUpdate();

	        if(rows > 0) {
	            status = true;
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public Professor getProfessorByEmail(String email) {
	    Professor p = null;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM professor WHERE profEmail=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            p = new Professor();

	            p.setProfId(rs.getInt("profId"));
	            p.setProfName(rs.getString("profName"));
	            p.setPassword(rs.getString("password"));
	            p.setIsFirstLogin(rs.getInt("isFirstLogin"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return p;
	}
	
	public boolean updatePassword(int id, String password) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "update professor set password=?, isFirstLogin=0 where profId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, password);
	        ps.setInt(2, id);

	        int rows = ps.executeUpdate();

	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
	public boolean checkEmail(String email) {

	    boolean status = false;

	    try {

	        Connection con =
	            DBConnection.getConnection();

	        String sql =
	            "select * from professor where profEmail=?";

	        PreparedStatement ps =
	            con.prepareStatement(sql);

	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        status = rs.next();

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public boolean updatePasswordByEmail(
	        String email,
	        String password) {

	    boolean status = false;

	    try {

	        Connection con =
	            DBConnection.getConnection();

	        String sql =
	            "update professor set password=? where profEmail=?";

	        PreparedStatement ps =
	            con.prepareStatement(sql);

	        ps.setString(1, password);
	        ps.setString(2, email);

	        status = ps.executeUpdate() > 0;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	
}
