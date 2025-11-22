package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Pat;

public class PatDAO {
	
	public static Pat getPatById(int id) throws ClassNotFoundException, SQLException {
	    Connection con = DBHelper.getConnection();
	    
	    String q = "select * from tb1 where id = ?";
	    PreparedStatement ps = con.prepareStatement(q);
	    ps.setInt(1, id);
	    ResultSet rs = ps.executeQuery();
	    
	    if (rs.next()) {
	        return new Pat(rs.getInt("id"), rs.getString("material"), rs.getString("type"));
	    }
	    
	    rs.close();
	    ps.close();
	    
	    return null;
	}

}
