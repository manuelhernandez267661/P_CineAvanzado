/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package mx.asignacion.cineAvanzado.vistas;
import mx.asignacion.cineAvanzado.vistas.SeleccionAsientosDialog;
import java.util.List;
import mx.asignacion.cineAvanzado.entidades.Pelicula;
import mx.asignacion.cineAvanzado.SistemaVentas;
import mx.asignacion.cineAvanzado.vistas.GestionClientesDialog;
/**
 *
 * @author isaac
 */
public class CarteleraDialog extends javax.swing.JDialog {

/**
     * Constructor: Inicializa los componentes
     */
    public CarteleraDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null); // Centrar ventana
        refrescarBotones(); // Cargar datos de la BD al iniciar
}
    private void abrirSeleccionAsientos(Pelicula pelicula) {
        this.dispose(); 
        SeleccionAsientosDialog dialog = new SeleccionAsientosDialog(null, pelicula, true);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }

    // --- MÉTODO PARA TRAER DATOS DE SQL Y ACTUALIZAR BOTONES ---
    private void refrescarBotones() {
    // 1. Pedir la lista actualizada a la Base de Datos
    List<Pelicula> lista = SistemaVentas.getInstance().getCartelera();

    // 2. Definir los botones DISPONIBLES (asegúrate que se llamen así en Design)
    // Usamos nombres genéricos porque la película puede cambiar.
    javax.swing.JButton[] botones = {btnSlot1, btnSlot2, btnSlot3};
    
    // 3. Limpiar y Ocultar todos los botones primero
    for (javax.swing.JButton btn : botones) {
        if (btn != null) {
            btn.setVisible(false); // Los ocultamos por defecto
            
            
            for (java.awt.event.ActionListener al : btn.getActionListeners()) {
                btn.removeActionListener(al);
            }
        }
    }

    // 4. Rellenar los botones con las películas que existan en la lista
    for (int i = 0; i < lista.size() && i < botones.length; i++) {
        Pelicula p = lista.get(i);
        javax.swing.JButton btn = botones[i];
        
        if (btn != null) {
            btn.setText(p.getNombre()); 
            btn.setVisible(true);       
            
            // Le agregamos la acción de abrir la selección de asientos
            btn.addActionListener(e -> abrirSeleccionAsientos(p)); 
        }
    }
}




    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        button1 = new java.awt.Button();
        jButton1 = new javax.swing.JButton();
        pn = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnSlot1 = new javax.swing.JButton();
        btnSlot2 = new javax.swing.JButton();
        btnSlot3 = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnSalas = new javax.swing.JButton();
        btnResetear = new javax.swing.JButton();

        button1.setLabel("button1");

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        pn.setBackground(new java.awt.Color(255, 153, 0));
        pn.setForeground(new java.awt.Color(0, 0, 0));

        jLabel1.setBackground(new java.awt.Color(204, 102, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Elige una pelicula");

        btnSlot1.setBackground(new java.awt.Color(255, 153, 0));
        btnSlot1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnSlot1.setForeground(new java.awt.Color(0, 0, 0));
        btnSlot1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSlot1ActionPerformed(evt);
            }
        });

        btnSlot2.setBackground(new java.awt.Color(255, 153, 0));
        btnSlot2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnSlot2.setForeground(new java.awt.Color(0, 0, 0));
        btnSlot2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSlot2ActionPerformed(evt);
            }
        });

        btnSlot3.setBackground(new java.awt.Color(255, 153, 0));
        btnSlot3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnSlot3.setForeground(new java.awt.Color(0, 0, 0));

        btnEditar.setBackground(new java.awt.Color(255, 153, 0));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(0, 0, 0));
        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setBackground(new java.awt.Color(255, 153, 0));
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(0, 0, 0));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnAgregar.setBackground(new java.awt.Color(255, 153, 0));
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(0, 0, 0));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnClientes.setBackground(new java.awt.Color(255, 153, 0));
        btnClientes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnClientes.setForeground(new java.awt.Color(0, 0, 0));
        btnClientes.setText("Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        btnSalas.setBackground(new java.awt.Color(255, 153, 0));
        btnSalas.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSalas.setForeground(new java.awt.Color(0, 0, 0));
        btnSalas.setText("Sala");
        btnSalas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalasActionPerformed(evt);
            }
        });

        btnResetear.setBackground(new java.awt.Color(204, 0, 0));
        btnResetear.setForeground(new java.awt.Color(0, 0, 0));
        btnResetear.setText("RESETEAR TODO");
        btnResetear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnLayout = new javax.swing.GroupLayout(pn);
        pn.setLayout(pnLayout);
        pnLayout.setHorizontalGroup(
            pnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnLayout.createSequentialGroup()
                .addGroup(pnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnLayout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(btnEditar)
                        .addGap(18, 18, 18)
                        .addComponent(btnAgregar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btnClientes))
                    .addGroup(pnLayout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addGroup(pnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnSlot2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSlot3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSlot1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(26, 26, 26)))
                .addGap(42, 42, 42))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(101, 101, 101))
            .addGroup(pnLayout.createSequentialGroup()
                .addGap(219, 219, 219)
                .addComponent(btnSalas)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnResetear)
                .addGap(195, 195, 195))
        );
        pnLayout.setVerticalGroup(
            pnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(24, 24, 24)
                .addComponent(btnSlot1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnSlot2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnSlot3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(19, 19, 19)
                .addGroup(pnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar)
                    .addComponent(btnEditar)
                    .addComponent(btnEliminar)
                    .addComponent(btnClientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(29, 29, 29)
                .addComponent(btnSalas)
                .addGap(63, 63, 63)
                .addComponent(btnResetear)
                .addGap(63, 63, 63))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        String nombre = javax.swing.JOptionPane.showInputDialog(this, "Nombre de la Película:");
        String horario = javax.swing.JOptionPane.showInputDialog(this, "Horario (ej. 18:00):");
        String precioStr = javax.swing.JOptionPane.showInputDialog(this, "Precio (ej. 150):");

        if (nombre != null && horario != null && precioStr != null) {
            try {
                double precio = Double.parseDouble(precioStr);
                
                // GUARDAR EN BASE DE DATOS
                SistemaVentas.getInstance().agregarPelicula(nombre, horario, precio);
                
                javax.swing.JOptionPane.showMessageDialog(this, "¡Película guardada en Base de Datos!");
                refrescarBotones(); // Actualizar pantalla para ver la nueva peli
                
            } catch (NumberFormatException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Error: El precio debe ser un número.");
            }
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
    // 1. Obtener lista actual
    List<Pelicula> lista = SistemaVentas.getInstance().getCartelera();
    if (lista.isEmpty()) return;

    // 2. Crear array de nombres para que el usuario elija
    String[] nombres = new String[lista.size()];
    for (int i = 0; i < lista.size(); i++) nombres[i] = lista.get(i).getNombre();

    // 3. Mostrar selector
    String seleccionado = (String) javax.swing.JOptionPane.showInputDialog(this, 
            "Elige la película a eliminar:", "Eliminar Película", 
            javax.swing.JOptionPane.WARNING_MESSAGE, null, nombres, nombres[0]);

    // 4. Si eligió algo, proceder a borrar
    if (seleccionado != null) {
        int confirmacion = javax.swing.JOptionPane.showConfirmDialog(this, 
                "¿Seguro que deseas borrar '" + seleccionado + "'?",
                "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
            // LLAMADA REAL A LA BASE DE DATOS
            boolean exito = SistemaVentas.getInstance().eliminarPelicula(seleccionado);
            
            if (exito) {
                javax.swing.JOptionPane.showMessageDialog(this, "Película eliminada.");
                refrescarBotones(); // ¡Importante! Actualizar la pantalla
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar en SQL.");
            }
        }
    }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
// 1. Obtener lista actual
    List<Pelicula> lista = SistemaVentas.getInstance().getCartelera();
    if (lista.isEmpty()) return;

    String[] nombres = new String[lista.size()];
    for (int i = 0; i < lista.size(); i++) nombres[i] = lista.get(i).getNombre();

    // 2. Elegir cuál editar
    String nombreOriginal = (String) javax.swing.JOptionPane.showInputDialog(this, 
            "Elige película a editar:", "Editar", 
            javax.swing.JOptionPane.QUESTION_MESSAGE, null, nombres, nombres[0]);

    if (nombreOriginal != null) {
        // 3. Pedir nuevos datos 
        String nuevoNombre = javax.swing.JOptionPane.showInputDialog(this, "Nuevo Nombre:", nombreOriginal);
        String nuevoHorario = javax.swing.JOptionPane.showInputDialog(this, "Nuevo Horario:", "18:00");
        String nuevoPrecioStr = javax.swing.JOptionPane.showInputDialog(this, "Nuevo Precio:", "0.0");

        if (nuevoNombre != null && nuevoHorario != null && nuevoPrecioStr != null) {
            try {
                double nuevoPrecio = Double.parseDouble(nuevoPrecioStr);
                
                // LLAMADA REAL A LA BASE DE DATOS
                boolean exito = SistemaVentas.getInstance().editarPelicula(nombreOriginal, nuevoNombre, nuevoHorario, nuevoPrecio);
                
                if (exito) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Película actualizada correctamente.");
                    refrescarBotones(); // Actualizar botones para ver los cambios
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Error al actualizar SQL.");
                }

            } catch (NumberFormatException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "El precio debe ser un número válido.");
            }
        }
    }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnSlot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSlot2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSlot2ActionPerformed

    private void btnSlot1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSlot1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSlot1ActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
GestionClientesDialog ventanaClientes = new GestionClientesDialog(null, true);
    
    // Centrar la ventana en la pantalla
    ventanaClientes.setLocationRelativeTo(null);
    
    // Mostrarla
    ventanaClientes.setVisible(true);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnSalasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalasActionPerformed
GestionSalaDialog ventanaSalas = new GestionSalaDialog(null, true);
ventanaSalas.setVisible(true);
    }//GEN-LAST:event_btnSalasActionPerformed

    private void btnResetearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetearActionPerformed
// 1. Preguntar confirmación (Importante para no borrar por error)
    int respuesta = javax.swing.JOptionPane.showConfirmDialog(this, 
            "¿ESTÁS SEGURO?\nEsto borrará TODAS las películas, clientes, ventas y salas.\nNo se puede deshacer.",
            "PELIGRO: Borrado Total",
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.ERROR_MESSAGE);

    if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
        // 2. Pedir contraseña simple (Opcional, para más seguridad/puntos extra)
        String pass = javax.swing.JOptionPane.showInputDialog(this, "Escribe 'admin' para confirmar:");
        
        if (pass != null && pass.equals("admin")) {
            // 3. Ejecutar limpieza
            boolean exito = SistemaVentas.getInstance().resetearSistema();
            
            if (exito) {
                javax.swing.JOptionPane.showMessageDialog(this, "El sistema ha quedado limpio como nuevo.");
                refrescarBotones(); // Actualiza la pantalla para ver que no hay nada
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Hubo un error al intentar resetear.");
            }
        } else {
             if(pass != null) javax.swing.JOptionPane.showMessageDialog(this, "Contraseña incorrecta. Cancelado.");
        }
    }
    }//GEN-LAST:event_btnResetearActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CarteleraDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                CarteleraDialog dialog = new CarteleraDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnResetear;
    private javax.swing.JButton btnSalas;
    private javax.swing.JButton btnSlot1;
    private javax.swing.JButton btnSlot2;
    private javax.swing.JButton btnSlot3;
    private java.awt.Button button1;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel pn;
    // End of variables declaration//GEN-END:variables

}



