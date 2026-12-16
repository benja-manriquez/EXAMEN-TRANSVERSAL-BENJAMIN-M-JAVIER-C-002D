package cl.duoc.proyecto_final.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private Connection cone;

    public Conexion() {
        try {
            String url = "jdbc:mysql://localhost:3306/pajaros_locos";
            String user = "carpintero";
            String pass = "Megustalamadera132";
            cone = DriverManager.getConnection(url,user,pass);
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }
    }

    public Connection getCone() {
        return cone;
    }

}

