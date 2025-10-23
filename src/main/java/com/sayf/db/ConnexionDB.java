package com.sayf.db;
import java.sql.Connection;
import java.sql.DriverManager;
public class ConnexionDB {
    String url="jdbc:mysql://localhost:3308/tptest";
    String user="root";
    String password="";
    static Connection cn;
    private ConnexionDB(){
        super();
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn=DriverManager.getConnection(url,user,password);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }


    }
    public static Connection getConnexion(){
        if (cn==null) {
            new ConnexionDB();
        }

        return cn;
    }



}
