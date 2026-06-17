package com.mycompany.practicoprogramacionb;

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Vista extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Vista.class.getName());
    
    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    private DefaultTableModel modeloTabla;

    public Vista() {
        initComponents();
        configurarEstructuraTabla();
        cargarComboDepartamentos(); 
        cargarDatosTabla();
        configurarEventoSeleccion();
    }

    private void configurarEstructuraTabla() {
        modeloTabla = new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID", "Nombre", "Departamento"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        jTable1.setModel(modeloTabla);
    }

    private void cargarComboDepartamentos() {
        DEPARTAMENTO_COMBO.removeAllItems(); 
        ArrayList<Departamento> listaDeptos = empleadoDAO.consultarDepartamentos();
        
        for (Departamento depto : listaDeptos) {
            DEPARTAMENTO_COMBO.addItem(depto); 
        }
    }

    private void cargarDatosTabla() {
        modeloTabla.setRowCount(0);
        ArrayList<Empleado> lista = empleadoDAO.consultarTodos();
        
        for (Empleado emp : lista) {
            Object[] fila = {
                emp.getId(),          // Usa tu atributo 'id'
                emp.getNombre(),      // Usa tu atributo 'nombre'
                emp.getDepartamento() // Usa tu atributo 'departamento' (String)
            };
            modeloTabla.addRow(fila);
        }
    }

    private void configurarEventoSeleccion() {
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int filaSeleccionada = jTable1.getSelectedRow();
                if (filaSeleccionada != -1) {
                    ID.setText(jTable1.getValueAt(filaSeleccionada, 0).toString());
                    NOMBRE.setText(jTable1.getValueAt(filaSeleccionada, 1).toString());
                    
                    String nombreDeptoFila = jTable1.getValueAt(filaSeleccionada, 2).toString();
                    for (int i = 0; i < DEPARTAMENTO_COMBO.getItemCount(); i++) {
                        Departamento item = DEPARTAMENTO_COMBO.getItemAt(i);
                        if (item.getNombreDepto().equals(nombreDeptoFila)) {
                            DEPARTAMENTO_COMBO.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        });
    }

    private void limpiarFormulario() {
        ID.setText("");
        NOMBRE.setText("");
        if (DEPARTAMENTO_COMBO.getItemCount() > 0) {
            DEPARTAMENTO_COMBO.setSelectedIndex(0);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        ID = new javax.swing.JTextField();
        NOMBRE = new javax.swing.JTextField();
        MODIFICAR = new javax.swing.JButton();
        ELIMINAR = new javax.swing.JButton();
        DEPARTAMENTO_COMBO = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        ID.setText("ID");
        ID.addActionListener(this::IDActionPerformed);

        NOMBRE.setText("NOMBRE");
        NOMBRE.addActionListener(this::NOMBREActionPerformed);

        MODIFICAR.setText("MODIFICAR");
        MODIFICAR.addActionListener(this::MODIFICARActionPerformed);

        ELIMINAR.setText("ELIMINAR");
        ELIMINAR.addActionListener(this::ELIMINARActionPerformed);

        DEPARTAMENTO_COMBO.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        DEPARTAMENTO_COMBO.addActionListener(this::DEPARTAMENTO_COMBOActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(NOMBRE, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(43, 43, 43)
                        .addComponent(ELIMINAR, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(43, 43, 43)
                        .addComponent(MODIFICAR))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DEPARTAMENTO_COMBO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(247, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MODIFICAR))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NOMBRE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ELIMINAR))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DEPARTAMENTO_COMBO, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(84, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ELIMINARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ELIMINARActionPerformed
        if (ID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccioná un empleado de la tabla para eliminarlo.");
            return;
        }
        
        int respuestaConfirmacion = JOptionPane.showConfirmDialog(
            this, 
            "¿Estás seguro de que querés eliminar a este empleado?", 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION
        );
        
        if (respuestaConfirmacion == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(ID.getText());
                if (empleadoDAO.eliminar(id)) {
                    JOptionPane.showMessageDialog(this, "Empleado eliminado con éxito.");
                    cargarDatosTabla();
                    limpiarFormulario();
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo eliminar el registro.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error con el formato del ID numérico.");
            }}
        
             }//GEN-LAST:event_ELIMINARActionPerformed

    private void NOMBREActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NOMBREActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NOMBREActionPerformed

    private void IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IDActionPerformed

    private void MODIFICARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MODIFICARActionPerformed
       if (ID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccioná primero un empleado de la tabla.");
            return;
        }
        
        String nombre = NOMBRE.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre del empleado no puede quedar vacío.");
            return;
        }
        
        Departamento deptoSeleccionado = (Departamento) DEPARTAMENTO_COMBO.getSelectedItem();
        if (deptoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un departamento válido.");
            return;
        }

        try {
            int id = Integer.parseInt(ID.getText());
            
            // Construimos el empleado usando tus campos clásicos String de texto
            Empleado emp = new Empleado();
            emp.setId(id);
            emp.setNombre(nombre);
            emp.setDepartamento(deptoSeleccionado.getNombreDepto()); // Le pasamos el texto ("Ventas", etc.)
            
            // Le mandamos también el id_depto por separado al método para que el DAO actualice con la FK de la BD
            if (empleadoDAO.actualizarRelacional(emp, deptoSeleccionado.getIdDepto())) {
                JOptionPane.showMessageDialog(this, "¡Empleado modificado correctamente!");
                cargarDatosTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al intentar actualizar en la base de datos.");
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error con el formato del ID numérico.");
        }
    
    }//GEN-LAST:event_MODIFICARActionPerformed

    private void DEPARTAMENTO_COMBOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DEPARTAMENTO_COMBOActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DEPARTAMENTO_COMBOActionPerformed

   
    public static void main(String args[]) {
                //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        
        java.awt.EventQueue.invokeLater(() -> new Vista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> DEPARTAMENTO_COMBO;
    private javax.swing.JButton ELIMINAR;
    private javax.swing.JTextField ID;
    private javax.swing.JButton MODIFICAR;
    private javax.swing.JTextField NOMBRE;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
