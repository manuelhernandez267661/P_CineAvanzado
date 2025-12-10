/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.asignacion.cineAvanzado.entidades;

public class Asiento {
    private int id;
    private String numero;
    private boolean disponible;
    private int idPelicula; 

    public Asiento(int id, String numero, boolean disponible, int idPelicula) {
        this.id = id;
        this.numero = numero;
        this.disponible = disponible;
        this.idPelicula = idPelicula;
    }

    public int getId() { return id; }
    public String getNumero() { return numero; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public int getIdPelicula() { return idPelicula; }
}
