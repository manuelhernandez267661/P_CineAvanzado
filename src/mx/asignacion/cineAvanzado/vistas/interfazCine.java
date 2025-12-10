/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mx.asignacion.cineAvanzado.vistas;

import javax.swing.JOptionPane;
import java.util.List;
import mx.asignacion.cineAvanzado.entidades.Pelicula;
import mx.asignacion.cineAvanzado.SistemaVentas;
import mx.asignacion.cineAvanzado.entidades.Venta;
/**
 *
 * @author isaac
 */
public class interfazCine extends javax.swing.JFrame {

    public interfazCine() {
        initComponents();
        this.setLocationRelativeTo(null);
        inicializarLogica();
    }

    private void inicializarLogica() {
        
        // --- BOTÓN 1: IR A CARTELERA ---
        btnVentaBoletos.addActionListener(e -> {
            CarteleraDialog dialog = new CarteleraDialog(this, true);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
        });

        // --- BOTÓN 2: REPORTE GENERAL ---
        btnReporteGeneral.addActionListener(e -> mostrarReporteGeneral());

        // --- BOTÓN 3: REPORTE POR FUNCIÓN ---
        
            btnReporteFuncion.addActionListener(e -> mostrarReporteFuncion());
        
    }
    private void mostrarReporteGeneral() {
        SistemaVentas sistema = SistemaVentas.getInstance();
        List<Venta> ventas = sistema.getVentas();
        
        if (ventas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ventas registradas.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE GENERAL ===\n");
        sb.append("Total Recaudado: $").append(sistema.getTotalGananciaGeneral()).append("\n\n");
        
        for (Venta v : ventas) {
            sb.append("Cliente: ").append(v.getNombreCliente())
              .append(" | Película: ").append(v.getPelicula().getNombre())
              .append(" | Asiento: ").append(v.getAsiento().getNumero())
              .append("\n");
        }
        
        JOptionPane.showMessageDialog(this, sb.toString());
}
    private void mostrarReporteFuncion() {
        SistemaVentas sistema = SistemaVentas.getInstance();
        List<Pelicula> cartelera = sistema.getCartelera();
        List<Venta> ventas = sistema.getVentas();

        // Validación: Si no hay películas en el sistema
        if (cartelera.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay películas en cartelera.");
            return;
        }

        // 1. Crear lista desplegable con los nombres de las películas
        String[] nombresPeliculas = new String[cartelera.size()];
        for (int i = 0; i < cartelera.size(); i++) {
            nombresPeliculas[i] = cartelera.get(i).getNombre();
        }

        // 2. Mostrar cuadro de diálogo para seleccionar
        String peliculaSeleccionada = (String) JOptionPane.showInputDialog(
                this,
                "Seleccione la función a consultar:",
                "Reporte por Función",
                JOptionPane.QUESTION_MESSAGE,
                null,
                nombresPeliculas,
                nombresPeliculas[0]
        );

        // Si el usuario cancela, salimos
        if (peliculaSeleccionada == null) return;

        // 3. Generar el reporte filtrado
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE: ").append(peliculaSeleccionada.toUpperCase()).append(" ===\n\n");

        double totalFuncion = 0;
        int boletosVendidos = 0;
        boolean encontroVenta = false;

        // Recorremos todas las ventas y buscamos coincidencias
        for (Venta v : ventas) {
            if (v.getPelicula().getNombre().equals(peliculaSeleccionada)) {
                sb.append("Cliente: ").append(v.getNombreCliente())
                  .append(" | Asiento: ").append(v.getAsiento().getNumero())
                  .append(" | $").append(v.getPrecio())
                  .append("\n");
                
                totalFuncion += v.getPrecio();
                boletosVendidos++;
                encontroVenta = true;
            }
        }

        // 4. Mostrar resultados
        if (!encontroVenta) {
            JOptionPane.showMessageDialog(this, "No se han vendido boletos para: " + peliculaSeleccionada);
        } else {
            sb.append("\n--------------------------------");
            sb.append("\nBoletos vendidos: ").append(boletosVendidos);
            sb.append("\nTotal Recaudado: $").append(totalFuncion);
            
            JOptionPane.showMessageDialog(this, sb.toString());
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnVentaBoletos = new javax.swing.JButton();
        btnReporteGeneral = new javax.swing.JButton();
        btnReporteFuncion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 102, 0));
        jPanel1.setForeground(new java.awt.Color(0, 0, 0));

        jPanel2.setBackground(new java.awt.Color(255, 153, 51));

        jLabel1.setBackground(new java.awt.Color(255, 153, 153));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("BIENVENIDO AL CINE VIP");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 574, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
        );

        btnVentaBoletos.setBackground(new java.awt.Color(255, 153, 51));
        btnVentaBoletos.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnVentaBoletos.setForeground(new java.awt.Color(0, 0, 0));
        btnVentaBoletos.setText("Venta boletos");

        btnReporteGeneral.setBackground(new java.awt.Color(255, 153, 51));
        btnReporteGeneral.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnReporteGeneral.setForeground(new java.awt.Color(0, 0, 0));
        btnReporteGeneral.setText("Reporte General");
        btnReporteGeneral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteGeneralActionPerformed(evt);
            }
        });

        btnReporteFuncion.setBackground(new java.awt.Color(255, 153, 51));
        btnReporteFuncion.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnReporteFuncion.setForeground(new java.awt.Color(0, 0, 0));
        btnReporteFuncion.setText("Reporte funcion");
        btnReporteFuncion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteFuncionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(157, 157, 157)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnVentaBoletos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnReporteFuncion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnReporteGeneral, javax.swing.GroupLayout.DEFAULT_SIZE, 367, Short.MAX_VALUE))))
                .addContainerGap(66, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnVentaBoletos, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnReporteGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnReporteFuncion, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnReporteGeneralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteGeneralActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnReporteGeneralActionPerformed

    private void btnReporteFuncionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteFuncionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnReporteFuncionActionPerformed


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(interfazCine.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new interfazCine().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReporteFuncion;
    private javax.swing.JButton btnReporteGeneral;
    private javax.swing.JButton btnVentaBoletos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
