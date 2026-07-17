package org.techhub.service;

import org.techhub.model.AdminLogin;
import org.techhub.repositery.*;

public class ValidateAdminLoginImpl implements ValidateAdmin {

	ValidateAdminRepo validaterepo=new ValidateAdminRepoImpl ();
	@Override
	public boolean verify(AdminLogin login) {
		System.out.println(" Service user: "+login.getUsername()+" pass: "+login.getPassword());
		ValidateAdminRepo vr=new ValidateAdminRepoImpl();
		return vr.ValidateAdminLoin(login);
	}

}
