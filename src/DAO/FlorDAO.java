/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import entity.Flor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import util.Conexion;


public class FlorDAO {
    
    Connection cn= Conexion.getInstance().Conectar();
    
    public void guardar(Flor flor){
        try {
            String sql ="INSERT INTO Flor VALUES(?,?)";
            PreparedStatement pstm=cn.prepareStatement(sql);
            pstm.setString(1, flor.getNombreFlor());
            pstm.setDouble(2, flor.getPrecio());
            
            pstm.executeUpdate();
            JOptionPane.showMessageDialog(null, "DATOS GUARDADOS");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    public ArrayList<Flor> listar(){
        
        ArrayList<Flor> lstflores = new ArrayList();
        
        try {
            String sql="SELECT * FROM Flor";
            PreparedStatement pstm = cn.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();
            
            while (rs.next()){
                int codigoflor = rs.getInt(1);
                String nombreflor = rs.getString(2);
                double precio = rs.getDouble(3);
                
                Flor flor= new Flor(codigoflor, nombreflor, precio);
                lstflores.add(flor);
                
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return lstflores;
    }
    
    public Flor buscar (int codigoflor){
        Flor flor = null;
        try {
            String sql="SELECT * FROM Flor WHERE CodigoFlor = ?";
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setInt(1, codigoflor);
            
            ResultSet rs = pstm.executeQuery();
            while(rs.next()){
                codigoflor = rs.getInt(1);
                String nombreflor = rs.getString(2);
                double precio = rs.getDouble(3);
                flor = new  Flor(codigoflor, nombreflor, precio);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return flor;
    }
}
