package org.techhub.repositery;

import java.sql.PreparedStatement;

import org.techhub.DBConfig.DBInitialize;
import org.techhub.model.AdminLogin;

public class ValidateAdminRepoImpl extends DBInitialize implements ValidateAdminRepo {

	  //private ValidateAdminRepo validateRepo = new ValidateAdminRepoImpl();
	@Override
	public boolean ValidateAdminLoin(AdminLogin login) {
		System.out.println(" Repo user: "+login.getUsername()+" pass: "+login.getPassword());
	try {
		 PreparedStatement stmt = conn.prepareStatement("select * from adminlogin where username=? and passwors=?");
		stmt.setString(1, login.getUsername());
		stmt.setString(2, login.getPassword());
		rs=stmt.executeQuery(); 
		if(rs.next())
		{
			return true;
		}
		else
			{
			return false;
			}
		
	}
	catch(Exception ex){
		System.out.println("Error is"+ex);
		return false;
		
	}
	}
}

	

