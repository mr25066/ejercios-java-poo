package operacionesaritmeticas;

import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;

public class frmOperaciones extends javax.swing.JFrame {

    //variables globales
    double primerNumero, segundoNumero, resultado;

    public frmOperaciones() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblPrimerNumero = new javax.swing.JLabel();
        lblSegundoNumero = new javax.swing.JLabel();
        lblResultado = new javax.swing.JLabel();
        txtPrimerNumero = new javax.swing.JTextField();
        txtSegundoNumero = new javax.swing.JTextField();
        txtResultado = new javax.swing.JTextField();
        btnSumar = new javax.swing.JButton();
        btnRestar = new javax.swing.JButton();
        btnMultiplicar = new javax.swing.JButton();
        btnDividir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Operaciones aritméticas");
        setResizable(false);
        setType(java.awt.Window.Type.UTILITY);

        lblPrimerNumero.setText("Primer número");

        lblSegundoNumero.setText("Segundo número");

        lblResultado.setText("Resultado");

        txtPrimerNumero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrimerNumeroActionPerformed(evt);
            }
        });
        txtPrimerNumero.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPrimerNumeroKeyTyped(evt);
            }
        });

        txtSegundoNumero.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSegundoNumeroKeyTyped(evt);
            }
        });

        txtResultado.setEditable(false);

        btnSumar.setText("+");
        btnSumar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSumarActionPerformed(evt);
            }
        });

        btnRestar.setText("-");
        btnRestar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestarActionPerformed(evt);
            }
        });

        btnMultiplicar.setText("*");
        btnMultiplicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultiplicarActionPerformed(evt);
            }
        });

        btnDividir.setText("/");
        btnDividir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDividirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(btnSumar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRestar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMultiplicar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDividir))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblResultado)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtResultado, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblSegundoNumero)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtSegundoNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(lblPrimerNumero)
                            .addGap(32, 32, 32)
                            .addComponent(txtPrimerNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPrimerNumero)
                    .addComponent(txtPrimerNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSegundoNumero)
                    .addComponent(txtSegundoNumero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblResultado)
                    .addComponent(txtResultado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSumar)
                    .addComponent(btnRestar)
                    .addComponent(btnMultiplicar)
                    .addComponent(btnDividir))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSumarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSumarActionPerformed
        primerNumero = Double.parseDouble(txtPrimerNumero.getText());
        segundoNumero = Double.parseDouble(txtSegundoNumero.getText());
        resultado = primerNumero + segundoNumero;
        txtResultado.setText(String.valueOf(resultado));
    }//GEN-LAST:event_btnSumarActionPerformed

    private void btnRestarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestarActionPerformed
        primerNumero = Double.parseDouble(txtPrimerNumero.getText());
        segundoNumero = Double.parseDouble(txtSegundoNumero.getText());
        resultado = primerNumero - segundoNumero;
        txtResultado.setText(String.valueOf(resultado));
    }//GEN-LAST:event_btnRestarActionPerformed

    private void btnMultiplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMultiplicarActionPerformed
        primerNumero = Double.parseDouble(txtPrimerNumero.getText());
        segundoNumero = Double.parseDouble(txtSegundoNumero.getText());
        resultado = primerNumero * segundoNumero;
        txtResultado.setText(String.valueOf(resultado));
    }//GEN-LAST:event_btnMultiplicarActionPerformed

    private void btnDividirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDividirActionPerformed
        primerNumero = Double.parseDouble(txtPrimerNumero.getText());
        segundoNumero = Double.parseDouble(txtSegundoNumero.getText());
        if (segundoNumero != 0) {
            resultado = primerNumero / segundoNumero;
            txtResultado.setText(String.valueOf(resultado));
        } else {
            txtResultado.setText("");
            JOptionPane.showMessageDialog(null, "No es posible dividir por cero");
        }
    }//GEN-LAST:event_btnDividirActionPerformed

    private void txtPrimerNumeroKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPrimerNumeroKeyTyped
        char caracter = evt.getKeyChar();
        String texto = txtPrimerNumero.getText();
        // Permitir borrar
        if (caracter == KeyEvent.VK_BACK_SPACE || caracter == KeyEvent.VK_DELETE) {
            return;
        }

        // Permitir dígitos
        if (Character.isDigit(caracter)) {
            // Si ya hay un punto o coma, contar cuántos decimales hay
            if (texto.contains(".") || texto.contains(",")) {
                int index = Math.max(texto.indexOf("."), texto.indexOf(","));
                //encontrar la posición del punto o la coma
                String decimales = texto.substring(index + 1);
                //buscar una cadena dentro de otra a partir de una ubicación
                if (decimales.length() >= 2) {
                    evt.consume(); // Más de 2 decimales ? bloquear
                }
            }
            return;
        }

        // Permitir un solo punto o coma decimal
        if ((caracter == '.' || caracter == ',') && !texto.contains(".") && !texto.contains(",")) {
            return;
        }

        // Bloquear cualquier otra cosa
        evt.consume();

    }//GEN-LAST:event_txtPrimerNumeroKeyTyped

    private void txtSegundoNumeroKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSegundoNumeroKeyTyped
        char caracter = evt.getKeyChar();
        String texto = txtSegundoNumero.getText();
        // Permitir borrar
        if (caracter == KeyEvent.VK_BACK_SPACE || caracter == KeyEvent.VK_DELETE) {
            return;
        }

        // Permitir dígitos
        if (Character.isDigit(caracter)) {
            // Si ya hay un punto o coma, contar cuántos decimales hay
            if (texto.contains(".") || texto.contains(",")) {
                int index = Math.max(texto.indexOf("."), texto.indexOf(","));
                //encontrar la posición del punto o la coma
                String decimales = texto.substring(index + 1);
                //buscar una cadena dentro de otra a partir de una ubicación
                if (decimales.length() >= 2) {
                    evt.consume(); // Más de 2 decimales ? bloquear
                }
            }
            return;
        }

        // Permitir un solo punto o coma decimal
        if ((caracter == '.' || caracter == ',') && !texto.contains(".") && !texto.contains(",")) {
            return;
        }

        // Bloquear cualquier otra cosa
        evt.consume();

    }//GEN-LAST:event_txtSegundoNumeroKeyTyped

    private void txtPrimerNumeroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrimerNumeroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrimerNumeroActionPerformed

    /**
     * @param args the command line arguments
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
            java.util.logging.Logger.getLogger(frmOperaciones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmOperaciones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmOperaciones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmOperaciones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmOperaciones().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDividir;
    private javax.swing.JButton btnMultiplicar;
    private javax.swing.JButton btnRestar;
    private javax.swing.JButton btnSumar;
    private javax.swing.JLabel lblPrimerNumero;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JLabel lblSegundoNumero;
    private javax.swing.JTextField txtPrimerNumero;
    private javax.swing.JTextField txtResultado;
    private javax.swing.JTextField txtSegundoNumero;
    // End of variables declaration//GEN-END:variables
}
