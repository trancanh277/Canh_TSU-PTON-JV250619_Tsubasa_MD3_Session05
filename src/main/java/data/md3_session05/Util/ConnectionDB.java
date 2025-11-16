package data.md3_session05.Util;

import jdk.vm.ci.code.site.Call;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionDB {
    private static final String driver = "com.mysql.cj.jdbc.Driver";
    private static final String url = "jdbc:mysql://localhost:3306/student_session05";
    private static final String name = "root";
    private static final String password = "tam221099";

    public static Connection openConnection(){
        Connection conn =null;
        try{
            Class.forName(driver);
            conn = DriverManager.getConnection(url,name,password);
    }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }
    public static void closeConnection(Connection conn, CallableStatement callSt){
        if(conn!=null){
            try{
                conn.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        if(callSt != null){
            try{
                callSt.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }


    }
}
