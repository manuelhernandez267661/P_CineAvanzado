/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.asignacion.cineAvanzado.entidades;

/**
 *
 * @author isaac
 */
public class Venta {
    private String nombreCliente;
    private Pelicula pelicula;
    private Asiento asiento;
    private double precio;
    public Venta(String nombreCliente, Pelicula pelicula, Asiento asiento, double precio) {
        this.nombreCliente = nombreCliente;
        this.pelicula = pelicula;
        this.asiento = asiento;
        this.precio = precio;
    }
    // Getters
    public String getNombreCliente() { return nombreCliente; }
    public Pelicula getPelicula() { return pelicula; }
    public Asiento getAsiento() { return asiento; }
    public double getPrecio() { return precio; }
}
