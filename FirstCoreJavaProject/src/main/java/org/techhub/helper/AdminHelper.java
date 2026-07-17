package org.techhub.helper;
import java.util.*;

import org.techhub.model.JcbModel;

public class AdminHelper {
    public static void StartWorking() {
        do {
            Scanner xyz = new Scanner(System.in);
            System.out.println("Enter your Choice");
            System.out.println("1:Add New Jcb");
            System.out.println("2:View All Jcb");
            System.out.println("3:Delete Jcb Using Its ID");
            System.out.println("4:Update Data");
            int choice = xyz.nextInt();
            xyz.nextLine();

            switch (choice) {
            case 1:
               /// clear buffer

                System.out.println("Enter Jcb Name");
                String jcb_name = xyz.nextLine();

                System.out.println("Enter Jcb Location");
                String location = xyz.nextLine();

                JcbModel model = new JcbModel();
                model.setModelName(jcb_name);   // ✅ set value
                model.setLocation(location);    // ✅ set value

                boolean result =
                    ServiceHelper.jcbservice.saveJcb(model); // ✅ PASS MODEL

                if (result) {
                    System.out.println("Added New Jcb Successfully");
                } else {
                    System.out.println("Not Added");
                }
                break;
            case 2:
            	List<JcbModel> list=ServiceHelper.jcbservice.getAllJcb();
            	list.forEach(jcb -> System.out.println(
            		    jcb.getJcbId() + "\t" +
            		    jcb.getModelName() + "\t" +
            		    jcb.getLocation() + "\t" +
            		    jcb.getMachineNo() + "\t" +
            		    jcb.isStatus()
            		));
                 break;
            case 3:
                System.out.println("Enter Jcb Id For Delete Jcb");
                int jcbId = xyz.nextInt();

                boolean b = ServiceHelper.jcbservice.deleteJcb(jcbId);

                if (b) {
                    System.out.println("JCB Deleted Successfully");
                } else {
                    System.out.println("JCB Not found using id"+jcbId);
                }
                break;
            case 4:
                System.out.println("Enter Jcb Id");
                int jcbId1 = xyz.nextInt();
                xyz.nextLine(); // consume leftover newline

                System.out.println("Enter Jcb Name");
                String name = xyz.nextLine();

                System.out.println("Enter Jcb Location");
                String location1 = xyz.nextLine();

                JcbModel model1 = new JcbModel();
                model1.setJcbId(jcbId1);
                model1.setModelName(name);
                model1.setLocation(location1);
                JcbModel m = ServiceHelper.jcbservice.updateJcb(model1);

                if (m != null) {
                    System.out.println("Update Data Successfully");
                    System.out.println(
                        m.getJcbId() + "\t" +
                        m.getModelName() + "\t" +
                        m.getLocation()
                    );
                } else {
                    System.out.println("Jcb Not Updated: ID not found or input invalid");
                }

            	
            }
        } while (true);
    }
}
