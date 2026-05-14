package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.mindrot.jbcrypt.BCrypt;

import util.DBConnection;


public class AdminDAO {

	public boolean validateAdmin(String email,String password) {
		
		
		boolean isvalid=false;
		try {
			
			Connection con=DBConnection.getConnection();
			
			String query="select * from admin where admEmail=?";
			//String q="select * from admin";
			PreparedStatement pst=con.prepareStatement(query);
			pst.setString(1,email);
			
			ResultSet rst=pst.executeQuery();
			if(rst.next()) {
				
				//System.out.print(rst.getString(1)+" "+rst.getString(2));
				String hashpass=rst.getString("password");
				
				System.out.println("Stored Hash: [" + hashpass + "]");
				System.out.println("Length: " + hashpass.length());
				
				if(BCrypt.checkpw(password, hashpass))
				    isvalid=true;
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		//System.out.print(isvalid);
		return isvalid;
	}
	
	public boolean updatePassword(String email, String password) {
	    boolean status = false;

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "update admin set password=? where admEmail=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, password);
	        ps.setString(2, email);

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
	            "select * from admin where admEmail=?";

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
	
	
}
