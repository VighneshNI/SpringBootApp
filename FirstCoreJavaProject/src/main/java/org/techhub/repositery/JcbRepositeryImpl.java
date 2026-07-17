package org.techhub.repositery;

import java.util.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.techhub.DBConfig.DBInitialize;
import org.techhub.Exception.JcbNotFoundException;
import org.techhub.model.JcbModel;
import org.techhub.model.*;

public class JcbRepositeryImpl extends DBInitialize implements JcbRepositery {

	private static final String JcbId = null;
	List<JcbModel> list;

	@Override

	public boolean saveJcb(JcbModel model) {
		try {
			String sql = "INSERT INTO jcb(jcb_name, location) VALUES (?, ?)";
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setString(1, model.getModelName());
			stmt.setString(2, model.getLocation());

			int res = stmt.executeUpdate();

			return res > 0 ? true : false;
		} catch (Exception ex) {
			System.out.println("Error is" + ex);
			return false;

		}

	}

	@Override
	public List<JcbModel> getAllJcb() {
		try {
			list = new ArrayList<JcbModel>();
			PreparedStatement stmt = conn.prepareStatement("select * from jcb");
			rs = stmt.executeQuery();
			while (rs.next()) {
				JcbModel model = new JcbModel();
				model.setJcbId(rs.getInt("jcb_id"));
				model.setModelName(rs.getString("jcb_name"));
				model.setLocation(rs.getString("location"));
				model.setMachineNo(rs.getString("machineNo"));
				model.setStatus(rs.getBoolean("status"));
				list.add(model);
			}
		} catch (Exception ex) {
			System.out.println("Error is " + ex);
		}
		return list;
	}

	@Override
	public JcbModel updateJcb(JcbModel model) {
	    try {
	        String sql = "UPDATE jcb SET jcb_name=?, location=? WHERE jcb_id=?";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, model.getModelName());
	        stmt.setString(2, model.getLocation());
	        stmt.setInt(3, model.getJcbId());

	        int rows = stmt.executeUpdate();
	        System.out.println("Rows affected = " + rows);

	        if (rows > 0) {
	            return model;
	        } else {
	            return null; // no rows updated
	        }
	    } catch(Exception ex) {
	        System.out.println("Error: " + ex);
	        return null;
	    }
	}

	@Override
	public boolean deleteJcb(int jcbId) {
	    try {
	        String sql = "DELETE FROM jcb WHERE jcb_id = ?";
	        PreparedStatement stmt = conn.prepareStatement(sql);

	        stmt.setInt(1, jcbId);

	        int rows = stmt.executeUpdate();   // ✅ correct

	    // returns deleted row count

	        if (rows > 0) {
	            return true;                   // delete successful
	        } else {
	            throw new JcbNotFoundException(jcbId);  // not found
	        }

	    }
	    catch (JcbNotFoundException ex) {
	        System.out.println("Error is " + ex.getErrorMsg());
	    } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    return false;
	}
	 
	
}


