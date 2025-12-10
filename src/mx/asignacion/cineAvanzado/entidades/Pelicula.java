/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.asignacion.cineAvanzado.entidades;
import java.util.ArrayList;
import java.util.List;

public class Pelicula {
    private int id;
    private String nombre;
    private String horario;
    private double precio;
    private List<Asiento> asientos;

    public Pelicula(int id, String nombre, String horario, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.horario = horario;
        this.precio = precio;
        this.asientos = new ArrayList<>(); 
    }


    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getHorario() { return horario; }
    public double getPrecio() { return precio; }
    public List<Asiento> getAsientos() { return asientos; }
    public void setAsientos(List<Asiento> asientos) { this.asientos = asientos; }
    

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    @Override
    public String toString() { return nombre; }
}

