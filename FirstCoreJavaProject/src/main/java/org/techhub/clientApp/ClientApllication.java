package org.techhub.clientApp;

import java.util.*;

import org.techhub.helper.AdminHelper;
import org.techhub.model.AdminLogin;
import org.techhub.service.ValidateAdmin;
import org.techhub.service.ValidateAdminLoginImpl;

public class ClientApllication {

	public static void main(String[] args) {
		
		do {
			Scanner xyz = new Scanner(System.in);

			System.out.println("Admin Login");
			System.out.println("Enter your Choice");
			int choice = xyz.nextInt();
			xyz.nextLine();
			switch (choice) {
			case 1:
				
				System.out.println("Enter UserName");
				String username = xyz.nextLine();
				System.out.println("Enter Password");
				String password = xyz.nextLine();
				AdminLogin login = new AdminLogin();
				login.setPassword(password);
				login.setUsername(username);

				ValidateAdmin validateAdmin = new ValidateAdminLoginImpl();
				boolean b = validateAdmin.verify(login);
				if (b) {
					System.out.println("--***----AdminLogin SuccessFull----***-- ");
					AdminHelper.StartWorking();
				} else {
					System.out.println("Invalid Login");
				}
				break;
			case 4:
				System.exit(0);
				break;
			default:

				System.out.println("Wrong Choice");

			}
		} while (true);

	}

}