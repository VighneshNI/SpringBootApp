package org.techhub.DBConfig;
import java.sql.*;
import java.util.Properties;
import java.io.*;
public class DBInitialize {
      protected Connection conn;
      protected PreparedStatement smt;
      protected ResultSet rs;
      private FileInputStream fin;
      
      public DBInitialize() {
    	  try {
    		  
    		  File f=new File("");
    		
    	      String rootPath = f.getAbsolutePath()+"\\src\\main\\resources\\db.properties";
    		  //System.out.println(rootPath);
    		  FileInputStream fin =new FileInputStream(rootPath);
    		  Properties p=new Properties();
    		  p.load(fin);
    		  String username=p.getProperty("username");
    		  System.out.println(username);
    		  String password=p.getProperty("password");
    		 // System.out.println("password");
    		  String url=p.getProperty("url");
    		  String driverClass=p.getProperty("driver");
    		   Class.forName(driverClass);
    		  conn=DriverManager.getConnection(url,password,username);
    		  if(conn!=null)
    		  {
    			  System.out.println("DataBase Is Connected");
    		  }
    		  else
    		  {
    			  System.out.println("DataBase is Not Connected");
    		  }
    		
    		  
    	  }
    	  catch(Exception ex){
    		  System.out.println("Error is"+ex);
    		
    		  
    	  }
    	  
      }
      private void createStmt()
      {
    	  
      }
      public static void main(String x[])
      {
//    	  new DBInitialize();
      }
}
