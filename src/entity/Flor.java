/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author franshesko
 */
public class Flor {
     int CodigoFlor;
    String NombreFlor;
    double Precio;

    public Flor() {
    }

    public Flor(int CodigoFlor, String NombreFlor, double Precio) {
        this.CodigoFlor = CodigoFlor;
        this.NombreFlor = NombreFlor;
        this.Precio = Precio;
    }

    public int getCodigoFlor() {
        return CodigoFlor;
    }

    public void setCodigoFlor(int CodigoFlor) {
        this.CodigoFlor = CodigoFlor;
    }

    public String getNombreFlor() {
        return NombreFlor;
    }

    public void setNombreFlor(String NombreFlor) {
        this.NombreFlor = NombreFlor;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }
    
    

}
