package dao;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Subject;
import util.DBConnection;

public class SubjectDAO {
	public boolean addSubject(String name, int classId) {

	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "insert into subject(subName, classId) VALUES (?, ?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setInt(2, classId);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public List<Subject> getAllSubjects() {

	    List<Subject> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "select s.*, c.className from subject s join class c on s.classId = c.classId";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while(rs.next()) {
	            Subject s = new Subject();

	            s.setSubId(rs.getInt("subId"));
	            s.setSubName(rs.getString("subName"));
	            s.setClassId(rs.getInt("classId"));
	            s.setClassName(rs.getString("className"));

	            list.add(s);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean deleteSubject(int id) {

	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "delete from subject where subId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}

	public Subject getSubjectById(int id) {

	    Subject s = null;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "select * from subject where subId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            s = new Subject();
	            s.setSubId(rs.getInt("subId"));
	            s.setSubName(rs.getString("subName"));
	            s.setClassId(rs.getInt("classId"));
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return s;
	}
	
	public boolean updateSubject(int id, String name, int classId) {

	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "update subject set subName=?, classId=? where subId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setInt(2, classId);
	        ps.setInt(3, id);

	        int rows = ps.executeUpdate();
	        if(rows > 0) status = true;

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public List<Subject> getSubjectsByClass(int classId) {

	    List<Subject> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM subject WHERE classId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, classId);

	        ResultSet rs = ps.executeQuery();

	        while(rs.next()) {
	            Subject s = new Subject();

	            s.setSubId(rs.getInt("subId"));
	            s.setSubName(rs.getString("subName"));

	            list.add(s);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
}
