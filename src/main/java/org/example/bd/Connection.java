package org.example.bd;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection  {

    private static final String bdPath = "localhost";
    private static final String door = "3306";
    private static final String name = "library";
    private static final String user = "root";
    private static final String password = "";



    String timeZone = "?useTimezone=true&servTimezone=GMT";
    private static final String URL = "jdbc:mysql://"+bdPath+":"+door+"/"+name;


        public static java.sql.Connection conn;
        public static java.sql.Connection getConnection(){
                    if(conn == null){
                        try {
                            conn = DriverManager.getConnection(URL,user,password);
                            return conn;
                        } catch (SQLException e) {
                            e.printStackTrace();
                            return null;
                        }
                    }else {
                        return conn;
                    }
        }
}

















