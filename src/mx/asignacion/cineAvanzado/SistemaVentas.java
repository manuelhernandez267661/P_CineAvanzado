/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.asignacion.cineAvanzado;

// Si conexion.java tiene "package mx.asignacion.cineAvanzado;" 
// y están en la misma carpeta, esta línea 3 SE PUEDE BORRAR.
// Si te marca error, bórrala:
// import mx.asignacion.cineAvanzado.conexion; 
import mx.asignacion.cineAvanzado.conexion;
import mx.asignacion.cineAvanzado.entidades.Asiento;
import mx.asignacion.cineAvanzado.entidades.Pelicula;
import mx.asignacion.cineAvanzado.entidades.Venta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import mx.asignacion.cineAvanzado.entidades.Cliente;
import mx.asignacion.cineAvanzado.entidades.Sala;

public class SistemaVentas {
    private static SistemaVentas instance;

    private SistemaVentas() { }

    public static SistemaVentas getInstance() {
        if (instance == null) instance = new SistemaVentas();
        return instance;
    }

    // 1. OBTENER CARTELERA
    public List<Pelicula> getCartelera() {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM pelicula";
        conexion miConexion = new conexion(); 

        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula p = new Pelicula(
                    rs.getInt("id_pelicula"),
                    rs.getString("nombre"),
                    rs.getString("horario"),
                    rs.getDouble("precio")
                );
                p.setAsientos(obtenerAsientosPorPelicula(p.getId()));
                lista.add(p);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    private List<Asiento> obtenerAsientosPorPelicula(int idPelicula) {
        List<Asiento> asientos = new ArrayList<>();
        String sql = "SELECT * FROM asiento WHERE id_pelicula = ?";
        conexion miConexion = new conexion();

        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql)) {
             
            ps.setInt(1, idPelicula);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                asientos.add(new Asiento(
                    rs.getInt("id_asiento"),
                    rs.getString("numero"),
                    rs.getBoolean("disponible"),
                    idPelicula
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return asientos;
    }


    public boolean registrarVenta(String nombreCliente, Pelicula pelicula, Asiento asiento) {
        String sqlVenta = "INSERT INTO venta (nombre_cliente, precio_pagado, id_pelicula, id_asiento) VALUES (?, ?, ?, ?)";
        String sqlUpdateAsiento = "UPDATE asiento SET disponible = 0 WHERE id_asiento = ?";

        conexion miConexion = new conexion();

        try (Connection con = miConexion.getConexionSQL()) {
            con.setAutoCommit(false); 

            try (PreparedStatement psVenta = con.prepareStatement(sqlVenta)) {
                psVenta.setString(1, nombreCliente);
                psVenta.setDouble(2, pelicula.getPrecio());
                psVenta.setInt(3, pelicula.getId());
                psVenta.setInt(4, asiento.getId());
                psVenta.executeUpdate();
            }

            try (PreparedStatement psAsiento = con.prepareStatement(sqlUpdateAsiento)) {
                psAsiento.setInt(1, asiento.getId());
                psAsiento.executeUpdate();
            }

            con.commit();
            asiento.setDisponible(false);
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Venta> getVentas() {
        List<Venta> listaVentas = new ArrayList<>();
        String sql = "SELECT v.nombre_cliente, v.precio_pagado, " +
                     "p.id_pelicula, p.nombre, p.horario, p.precio, " +
                     "a.id_asiento, a.numero, a.disponible " +
                     "FROM venta v " +
                     "JOIN pelicula p ON v.id_pelicula = p.id_pelicula " +
                     "JOIN asiento a ON v.id_asiento = a.id_asiento";

        conexion miConexion = new conexion(); 

        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pelicula p = new Pelicula(
                    rs.getInt("p.id_pelicula"), rs.getString("p.nombre"),
                    rs.getString("p.horario"), rs.getDouble("p.precio")
                );
                Asiento a = new Asiento(
                    rs.getInt("a.id_asiento"), rs.getString("a.numero"),
                    rs.getBoolean("a.disponible"), p.getId()
                );
                Venta venta = new Venta(
                    rs.getString("v.nombre_cliente"), p, a, rs.getDouble("v.precio_pagado")
                );
                listaVentas.add(venta);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return listaVentas;
    }
    

    public double getTotalGananciaGeneral() {
        String sql = "SELECT SUM(precio_pagado) FROM venta";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0.0;
    }

    public void agregarPelicula(String nombre, String horario, double precio) {
        String sqlPeli = "INSERT INTO pelicula (nombre, horario, precio) VALUES (?, ?, ?)";
        String sqlAsiento = "INSERT INTO asiento (numero, id_pelicula) VALUES (?, ?)";
        conexion miConexion = new conexion();

        try (Connection con = miConexion.getConexionSQL()) {
            con.setAutoCommit(false);
            int idPelicula = -1;

            try (PreparedStatement ps = con.prepareStatement(sqlPeli, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, nombre);
                ps.setString(2, horario);
                ps.setDouble(3, precio);
                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) idPelicula = rs.getInt(1);
            }

            if (idPelicula != -1) {
                try (PreparedStatement psA = con.prepareStatement(sqlAsiento)) {
                    String[] filas = {"A", "B", "C", "D"};
                    for (String fila : filas) {
                        for (int i = 1; i <= 4; i++) {
                            psA.setString(1, fila + i);
                            psA.setInt(2, idPelicula);
                            psA.addBatch();
                        }
                    }
                    psA.executeBatch();
                }
            }
            con.commit();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public boolean eliminarPelicula(String nombrePelicula) {

    String sqlBuscarId = "SELECT id_pelicula FROM pelicula WHERE nombre = ?";
    String sqlBorrarVentas = "DELETE FROM venta WHERE id_pelicula = ?";
    String sqlBorrarAsientos = "DELETE FROM asiento WHERE id_pelicula = ?";
    String sqlBorrarPelicula = "DELETE FROM pelicula WHERE id_pelicula = ?";
    
    conexion miConexion = new conexion(); 

    try (Connection conn = miConexion.getConexionSQL()) {
        conn.setAutoCommit(false); // Iniciamos una transacción manual
        
        int idPelicula = -1;

        // PASO 1: Obtener el ID de la película por el nombre
        try (PreparedStatement ps = conn.prepareStatement(sqlBuscarId)) {
            ps.setString(1, nombrePelicula);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idPelicula = rs.getInt("id_pelicula");
            }
        }

        // Si no encontramos la película, cancelamos
        if (idPelicula == -1) return false;

        // PASO 2: Borrar Ventas asociadas a esa película
        try (PreparedStatement ps = conn.prepareStatement(sqlBorrarVentas)) {
            ps.setInt(1, idPelicula);
            ps.executeUpdate();
        }

        // PASO 3: Borrar Asientos asociados a esa película
        try (PreparedStatement ps = conn.prepareStatement(sqlBorrarAsientos)) {
            ps.setInt(1, idPelicula);
            ps.executeUpdate();
        }

        // PASO 4: Finalmente borrar la Película
        try (PreparedStatement ps = conn.prepareStatement(sqlBorrarPelicula)) {
            ps.setInt(1, idPelicula);
            ps.executeUpdate();
        }

        conn.commit(); // Confirmar todos los cambios
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


    public boolean editarPelicula(String nombreOriginal, String nuevoNombre, String nuevoHorario, double nuevoPrecio) {
        String sql = "UPDATE pelicula SET nombre = ?, horario = ?, precio = ? WHERE nombre = ?";
        

        conexion miConexion = new conexion();


        try (Connection conn = miConexion.getConexionSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nuevoNombre);
            pstmt.setString(2, nuevoHorario);
            pstmt.setDouble(3, nuevoPrecio);
            pstmt.setString(4, nombreOriginal); 
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void agregarCliente(String nombre, String dni) {
        String sql = "INSERT INTO cliente (nombre, dni) VALUES (?, ?)";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, dni);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }


    public List<Cliente> getclientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             ResultSet rs = con.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cliente(rs.getInt("id_cliente"), rs.getString("nombre"), rs.getString("dni")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }


    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }


    public void agregarsala(String nombre, int capacidad) {
        String sql = "INSERT INTO sala (nombre, capacidad) VALUES (?, ?)";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, capacidad);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }


    public List<Sala> getsalas() {
        List<Sala> lista = new ArrayList<>();
        String sql = "SELECT * FROM sala";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             ResultSet rs = con.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Sala(rs.getInt("id_sala"), rs.getString("nombre"), rs.getInt("capacidad")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
    public List<Sala> getSalas() {
        List<Sala> lista = new ArrayList<>();
        String sql = "SELECT * FROM sala";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             ResultSet rs = con.createStatement().executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Sala(
                    rs.getInt("id_sala"), 
                    rs.getString("nombre"), 
                    rs.getInt("capacidad")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

 
    public void agregarSala(String nombre, int capacidad) {
        String sql = "INSERT INTO sala (nombre, capacidad) VALUES (?, ?)";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, capacidad);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }


    public boolean eliminarSala(int idSala) {
        String sql = "DELETE FROM sala WHERE id_sala = ?";
        conexion miConexion = new conexion();
        try (Connection con = miConexion.getConexionSQL();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSala);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { 
            e.printStackTrace(); 
            return false; 
        }
    }
    public boolean resetearSistema() {
        conexion miConexion = new conexion();
        
        try (Connection con = miConexion.getConexionSQL()) {
            con.setAutoCommit(false); // Para borrar todo o nada (seguridad)
            
            Statement st = con.createStatement();
            
            // 1. Borrar tablas en orden (Hijos primero -> Padres después)
            st.executeUpdate("DELETE FROM venta");
            st.executeUpdate("DELETE FROM asiento");
            st.executeUpdate("DELETE FROM pelicula");
            st.executeUpdate("DELETE FROM cliente");
            st.executeUpdate("DELETE FROM sala");
            


            try {
                st.executeUpdate("ALTER TABLE venta AUTO_INCREMENT = 1");
                st.executeUpdate("ALTER TABLE asiento AUTO_INCREMENT = 1");
                st.executeUpdate("ALTER TABLE pelicula AUTO_INCREMENT = 1");
                st.executeUpdate("ALTER TABLE cliente AUTO_INCREMENT = 1");
                st.executeUpdate("ALTER TABLE sala AUTO_INCREMENT = 1");
            } catch (Exception e) {
                // Si falla el reset de ID no es grave, ignoramos
                System.out.println("No se pudieron reiniciar los contadores ID (no es crítico).");
            }

            con.commit(); 
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}