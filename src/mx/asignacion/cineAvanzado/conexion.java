package mx.asignacion.cineAvanzado;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class conexion {    

    String usuario = "root";
    String clave = "manu";
    

    String url = "jdbc:mariadb://localhost:3306/cine"; 
    
    Connection con;
    Statement stmt;
    ResultSet rs;

    public conexion() {
        try {

            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error: No se encontró el Driver de MariaDB (org.mariadb.jdbc.Driver).");
        }
        
        try {
            con = DriverManager.getConnection(url, usuario, clave);
            stmt = con.createStatement(); 
            // System.out.println("Conectado a MariaDB"); 
        } catch (SQLException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error de conexión SQL: " + ex.getMessage());
        }
    }
    

    public Connection getConexionSQL() {
        return con;
    }

    public int query(String consulta){
        try {
           return stmt.executeUpdate(consulta);
        } catch (SQLException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
            return 0;
        }
    }
    
    public ResultSet select(String consulta){
        try {
            rs = stmt.executeQuery(consulta);
        } catch (SQLException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return rs;
    }
    
    // Prueba rápida
    public static void main(String[] args){  
         conexion test = new conexion();
         if(test.con != null){
             System.out.println("¡ÉXITO! Conectado usando mariadb-java-client-3.5.1");
         }
    } 
}