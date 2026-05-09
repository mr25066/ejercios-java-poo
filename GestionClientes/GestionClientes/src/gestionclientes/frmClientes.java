package gestionclientes;

import javax.swing.DefaultComboBoxModel;

public class frmClientes extends javax.swing.JFrame {

    DefaultComboBoxModel municipios = new DefaultComboBoxModel();
    DefaultComboBoxModel distritos = new DefaultComboBoxModel();

    public frmClientes() {
        initComponents();
        cmbDepartamentos.setMaximumRowCount(4);
        cmbDepartamentos.setSelectedIndex(0);
        this.llenarMunicipos();
        cmbMunicipios.setSelectedIndex(0);
        this.llenarDistritos();
        cmbDistritos.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDui = new javax.swing.JLabel();
        txtDui = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        cmbDepartamentos = new javax.swing.JComboBox<>();
        lblDepartamento = new javax.swing.JLabel();
        lblMunicipio = new javax.swing.JLabel();
        cmbMunicipios = new javax.swing.JComboBox<>();
        lblDistritos = new javax.swing.JLabel();
        cmbDistritos = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        t = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblDui.setText("DUI");

        lblNombre.setText("Nombre");

        cmbDepartamentos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<Selecione>", "Ahuachapán", "Santa Ana", "Sonsonate" }));
        cmbDepartamentos.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbDepartamentosItemStateChanged(evt);
            }
        });
        cmbDepartamentos.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                cmbDepartamentosFocusGained(evt);
            }
        });
        cmbDepartamentos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDepartamentosActionPerformed(evt);
            }
        });

        lblDepartamento.setText("Departamento");

        lblMunicipio.setText("Municipio");

        cmbMunicipios.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbMunicipiosItemStateChanged(evt);
            }
        });

        lblDistritos.setText("Distrito");

        t.setColumns(20);
        t.setRows(5);
        jScrollPane1.setViewportView(t);

        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblNombre)
                                .addComponent(lblDui)
                                .addComponent(lblDepartamento))
                            .addComponent(lblMunicipio)
                            .addComponent(lblDistritos))
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDui, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(cmbDistritos, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbMunicipios, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbDepartamentos, javax.swing.GroupLayout.Alignment.LEADING, 0, 186, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addComponent(jButton1))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDui)
                    .addComponent(txtDui, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDepartamento)
                    .addComponent(cmbDepartamentos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMunicipio)
                    .addComponent(cmbMunicipios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDistritos)
                            .addComponent(cmbDistritos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton1)
                        .addGap(8, 8, 8)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbDepartamentosItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbDepartamentosItemStateChanged
        this.llenarMunicipos();
        cmbMunicipios.requestFocus();
    }//GEN-LAST:event_cmbDepartamentosItemStateChanged

    private void llenarDistritos() {
        distritos.removeAllElements();
        int cualDepartamento = cmbDepartamentos.getSelectedIndex();
        int cualMunicipio = cmbMunicipios.getSelectedIndex();
        switch (cualDepartamento) {
            case 0://seleccione
                switch (cualMunicipio) {
                    case 0:
                        distritos.addElement("<Seleccione>");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                }
                break;
            case 1://Ahuachapán
                switch (cualMunicipio) {
                    case 0:
                        distritos.addElement("<Seleccione>");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 1:
                        distritos.addElement("Atiquizaya");
                        distritos.addElement("El Refugio");
                        distritos.addElement("San Lorenzo");
                        distritos.addElement("Turín");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 2:
                        distritos.addElement("Ahuachapán");
                        distritos.addElement("Apaneca");
                        distritos.addElement("Concepción de Ataco");
                        distritos.addElement("Tacuba");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 3:
                        distritos.addElement("Guaymango");
                        distritos.addElement("Jujutla");
                        distritos.addElement("San Francisco Menendez");
                        distritos.addElement("San Pedro Puxtla");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                }
                break;
            case 2://Santa Ana
                switch (cualMunicipio) {
                    case 0:
                        distritos.addElement("<Seleccione>");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 1:
                        distritos.addElement("Masahuat");
                        distritos.addElement("Metapán");
                        distritos.addElement("Santa Rosa Guachipilín");
                        distritos.addElement("Texistepeque");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 2:
                        distritos.addElement("Santa Ana");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 3:
                        distritos.addElement("Coatepeque");
                        distritos.addElement("El Congo");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 4:
                        distritos.addElement("Candelaria de la Frontera");
                        distritos.addElement("Chalchuapa");
                        distritos.addElement("El Porvenir");
                        distritos.addElement("San Antonio Pajonal");
                        distritos.addElement("San Sebastián Salitrillo");
                        distritos.addElement("Santiago de la Frontera");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                }
                break;
            case 3://Sonsonate
                switch (cualMunicipio) {
                    case 0:
                        distritos.addElement("<Seleccione>");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 1:
                        distritos.addElement("Juayúa");
                        distritos.addElement("Nahuizalco");
                        distritos.addElement("Salcoatitán");
                        distritos.addElement("Santa Catarina Mazahuat");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 2:
                        distritos.addElement("Sonsonate");
                        distritos.addElement("Sonzacate");
                        distritos.addElement("Nahulingo");
                        distritos.addElement("San antonio del Monte");
                        distritos.addElement("Santo Domingo de Guzmán");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 3:
                        distritos.addElement("Izalco");
                        distritos.addElement("Armenia");
                        distritos.addElement("Caluco");
                        distritos.addElement("San Julián");
                        distritos.addElement("Cuisnahuat");
                        distritos.addElement("Santa Isabel lshuatán");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                    case 4:
                        distritos.addElement("Acajutla");
                        cmbDistritos.setModel(distritos);
                        cmbDistritos.requestFocus();
                        break;
                }
                break;
        }

    }

    private void llenarMunicipos() {
        municipios.removeAllElements();
        int cualDepartamento = cmbDepartamentos.getSelectedIndex();
        switch (cualDepartamento) {
            case 0://seleccione
                municipios.addElement("<Seleccione>");
                cmbMunicipios.setModel(municipios);
                cmbMunicipios.requestFocus();
                break;
            case 1://Ahuachapán
                municipios.addElement("<Seleccione>");
                municipios.addElement("Norte");
                municipios.addElement("Centro");
                municipios.addElement("Sur");
                cmbMunicipios.setModel(municipios);
                cmbMunicipios.requestFocus();
                break;
            case 2://Santa Ana
                municipios.addElement("<Seleccione>");
                municipios.addElement("Norte");
                municipios.addElement("Centro");
                municipios.addElement("Este");
                municipios.addElement("Oeste");
                cmbMunicipios.setModel(municipios);
                cmbMunicipios.requestFocus();
                break;
            case 3://Sonsonate
                municipios.addElement("<Seleccione>");
                municipios.addElement("Norte");
                municipios.addElement("Centro");
                municipios.addElement("Este");
                municipios.addElement("Oeste");
                cmbMunicipios.setModel(municipios);
                cmbMunicipios.requestFocus();
                break;
        }
    }


    private void cmbDepartamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDepartamentosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDepartamentosActionPerformed

    private void cmbMunicipiosItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbMunicipiosItemStateChanged
        this.llenarDistritos();
        cmbDistritos.requestFocus();
    }//GEN-LAST:event_cmbMunicipiosItemStateChanged

    private void cmbDepartamentosFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_cmbDepartamentosFocusGained

    }//GEN-LAST:event_cmbDepartamentosFocusGained

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         String salida = "";
         salida = salida + "Id\tDepartamento\t\tMunicipio\tDistrito\n";
         salida = salida + "Id\t"+cmbDepartamentos.getSelectedItem()+"\t\t"+cmbMunicipios.getSelectedItem()+"\t"+cmbDistritos.getSelectedItem();
         t.setText(salida);
         
         
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the commanyd line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmClientes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbDepartamentos;
    private javax.swing.JComboBox<String> cmbDistritos;
    private javax.swing.JComboBox<String> cmbMunicipios;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDepartamento;
    private javax.swing.JLabel lblDistritos;
    private javax.swing.JLabel lblDui;
    private javax.swing.JLabel lblMunicipio;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextArea t;
    private javax.swing.JTextField txtDui;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
