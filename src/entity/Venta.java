/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author franshesko
 */
public class Venta {
    
   int CodigoVenta;
    Flor Codigoflor;
   String NombreCliente;
   String fechaCompra;
   int Cantidad;
   double precio;
   double total;

    public Venta() {
    }

    public Venta(int CodigoVenta, Flor Codigoflor, String NombreCliente, String fechaCompra, int Cantidad, double precio, double total) {
        this.CodigoVenta = CodigoVenta;
        this.Codigoflor = Codigoflor;
        this.NombreCliente = NombreCliente;
        this.fechaCompra = fechaCompra;
        this.Cantidad = Cantidad;
        this.precio = precio;
        this.total = total;
    }

    public int getCodigoVenta() {
        return CodigoVenta;
    }

    public void setCodigoVenta(int CodigoVenta) {
        this.CodigoVenta = CodigoVenta;
    }

    public Flor getCodigoflor() {
        return Codigoflor;
    }

    public void setCodigoflor(Flor Codigoflor) {
        this.Codigoflor = Codigoflor;
    }

    public String getNombreCliente() {
        return NombreCliente;
    }

    public void setNombreCliente(String NombreCliente) {
        this.NombreCliente = NombreCliente;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
   
   
    
    
    
}
