/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author franshesko
 */
public class Conexion {
    
    private static Conexion conexion;

    public Conexion() {
    }
    
    public static Conexion getInstance(){
        if(conexion ==null){
            conexion = new Conexion();
        }
        return conexion;
    
    }
    public Connection Conectar(){
        Connection cn = null;
        try {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                cn =DriverManager.getConnection("jdbc:sqlserver://localhost:1433;DataBaseName=BDTarea2", "SA", "17082025franshesko@");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
             return cn;
    }
            
}
