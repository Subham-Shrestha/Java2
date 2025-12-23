package org.example;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class Connect {
    public static void Connect() {
        Connection conn = null;
         try   {
             String url = "jdbc:sqlite:testP.db";
             conn = DriverManager.getConnection(url);
             System.out.println("Connection Established.");
         }catch(SQLException e){
             System.out.println("Connection Failed.");
             System.out.println(e.getMessage());
         }

    }
}