package figuras;

import java.awt.Color;
import static java.awt.Color.BLACK;
import static java.awt.Color.BLUE;
import static java.awt.Color.GREEN;
import static java.awt.Color.MAGENTA;
import static java.awt.Color.PINK;
import static java.awt.Color.RED;
import static java.awt.Color.YELLOW;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Líneas extends javax.swing.JFrame {

    private Plano p;
    private DefaultTableModel model;
    private Color color;
    private int escala;

    public Líneas() {
        initComponents();
        this.setResizable(false);
        model = (DefaultTableModel) tbl_pt.getModel();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_plano = new javax.swing.JPanel();
        btn_graficar = new javax.swing.JButton();
        btn_menu = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_pt = new javax.swing.JTable();
        minX = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        maxX = new javax.swing.JTextField();
        maxY = new javax.swing.JTextField();
        minY = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btn_limpiar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        tipo_linea = new javax.swing.JComboBox<>();
        tipo_color = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        cb_escala = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout panel_planoLayout = new javax.swing.GroupLayout(panel_plano);
        panel_plano.setLayout(panel_planoLayout);
        panel_planoLayout.setHorizontalGroup(
            panel_planoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );
        panel_planoLayout.setVerticalGroup(
            panel_planoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        btn_graficar.setText("Graficar plano");
        btn_graficar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_graficarActionPerformed(evt);
            }
        });

        btn_menu.setText("Menú");
        btn_menu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_menuActionPerformed(evt);
            }
        });

        tbl_pt.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Puntos", "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tbl_pt);

        minX.setText("0");

        jLabel2.setText("MinX");

        maxX.setText("0");

        maxY.setText("0");

        minY.setText("0");

        jLabel3.setText("MinY");

        jLabel4.setText("MaxX");

        jLabel5.setText("MaxY");

        btn_limpiar.setText("Limpiar plano");
        btn_limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiarActionPerformed(evt);
            }
        });

        jLabel6.setText("Tipo de línea:");

        tipo_linea.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione el tipo de línea-", "Horizontal", "Vertical", "Diagonal" }));
        tipo_linea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tipo_lineaActionPerformed(evt);
            }
        });

        tipo_color.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Negro", "Azul", "Rojo", "Verde", "Amarillo", "Magenta", "Rosa" }));

        jLabel7.setText("Colores");

        jLabel8.setText("Escala");

        cb_escala.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1:1", "2:1", "5:1", "10:1" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(tipo_color, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(63, 63, 63)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(cb_escala, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tipo_linea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(18, 18, 18)
                                    .addComponent(jLabel2)
                                    .addGap(24, 24, 24))
                                .addComponent(minX, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(24, 24, 24)
                                    .addComponent(jLabel3)
                                    .addGap(49, 49, 49)
                                    .addComponent(jLabel4)
                                    .addGap(48, 48, 48)
                                    .addComponent(jLabel5))
                                .addGroup(layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(minY, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(maxX, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(maxY, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btn_graficar)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btn_limpiar)
                            .addGap(18, 18, 18)
                            .addComponent(btn_menu))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(tipo_linea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(minX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(minY, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(maxX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(maxY, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tipo_color, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cb_escala, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_graficar)
                            .addComponent(btn_limpiar)
                            .addComponent(btn_menu))
                        .addGap(28, 28, 28))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_graficarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_graficarActionPerformed
        // TODO add your handling code here:
        p = new Plano(panel_plano);

        String colorString = tipo_color.getSelectedItem().toString();

        //color de la línea
        switch (colorString) {
            case "Negro":
                color = BLACK;
                break;
            case "Azul":
                color = BLUE;
                break;
            case "Rojo":
                color = RED;
                break;
            case "Verde":
                color = GREEN;
                break;
            case "Amarillo":
                color = YELLOW;
                break;
            case "Magenta":
                color = MAGENTA;
                break;
            case "Rosa":
                color = PINK;
                break;
        }

        //puntos iniciales y finales de la línea
        int xI = Integer.parseInt(minX.getText());
        int yI = Integer.parseInt(minY.getText());
        int xF = Integer.parseInt(maxX.getText());
        int yF = Integer.parseInt(maxY.getText());

        int rX = Math.abs(xF - xI);
        int rY = Math.abs(yF - yI);

        //lee el primer número del item del comboBox
        String escalaString = ((String) cb_escala.getSelectedItem());

        switch (escalaString) {
            case "1:1":
                escala = 1;
                break;
            case "2:1":
                escala = 2;
                break;
            case "5:1":
                escala = 5;
                break;
            case "10:1":
                escala = 10;
                break;
        }

        if (xI > 20 || xI < -20 || yI > 20 || yI < -20 || xF > 20 || xF < -20 || yF > 20 || yF < -20) {
            JOptionPane.showMessageDialog(null, "Error, punto fuera de límites");
            return;
        }

        switch (tipo_linea.getSelectedItem().toString()) {
            case "Horizontal":
                if (yI != yF) {
                    JOptionPane.showMessageDialog(null, "No puedes cambiar las coordenadas Y en una línea horizontal");
                    return;
                }
                if (rX % escala != 0) {
                    JOptionPane.showMessageDialog(null, "La escala seleccionada es incorrecta");
                    return;
                }
                for (int i = 0; i <= rX; i += escala) {
                    if (xI > xF) {
                        p.punto(i - xI, yI);
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xI - i, yI});
                    } else {
                        p.punto(i + xI, yI);
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xI + i, yI});
                    }
                }
                p.plano();
                p.linea(xI, yI, xF, yF, color);
                break;

            case "Vertical":
                if (xI != xF) {
                    JOptionPane.showMessageDialog(null, "No puedes cambiar las coordenadas X en una línea vertical");
                    return;
                }
                if (rY % escala != 0) {
                    JOptionPane.showMessageDialog(null, "La escala seleccionada es incorrecta");
                    return;
                }
                for (int i = 0; i <= rY; i += escala) {
                    if (yI > yF) {
                        p.punto(xI, yI - i);
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xI, yI - i});
                    } else {
                        p.punto(xI, yI + i);
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xI, yI + i});
                    }
                }
                p.plano();
                p.linea(xI, yI, xF, yF, color);
                break;

            case "Diagonal":
                if (rX % escala != 0 || rY % escala != 0) {
                    JOptionPane.showMessageDialog(null, "La escala seleccionada es incorrecta");
                    return;
                }
                if (xI == xF || yI == yF) {
                    JOptionPane.showMessageDialog(null, "Los valores insertados en los campos de texto no corresponden a una línea diagonal");
                } else if (rX != rY) {
                    JOptionPane.showMessageDialog(null, "La diagonal tiene que ser proporcional");
                } else if (xI > xF) {
                    for (int i = 0; i <= rX; i += escala) {
                        p.punto(xI - i, yI - i);
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xI - i, yI - i});
                    }
                } else {
                    for (int i = 0; i <= rX; i += escala) {
                        p.punto(i + xI, i + yI);
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xI + i, yI + i});
                    }
                }
                p.plano();
                p.linea(xI, yI, xF, yF, color);
                break;
        }
    }//GEN-LAST:event_btn_graficarActionPerformed

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        // TODO add your handling code here:
        model.setRowCount(0);
        repaint();
    }//GEN-LAST:event_btn_limpiarActionPerformed

    private void tipo_lineaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tipo_lineaActionPerformed
        // TODO add your handling code here:
        model.setRowCount(0);
        repaint();

        switch (tipo_linea.getSelectedItem().toString()) {
            case "Horizontal":
                minX.setText("5");
                maxX.setText("10");
                minY.setText("3");
                maxY.setText("3");
                break;
            case "Vertical":
                minX.setText("3");
                maxX.setText("3");
                minY.setText("5");
                maxY.setText("10");
                break;
            case "Diagonal":
                minX.setText("5");
                maxX.setText("10");
                minY.setText("5");
                maxY.setText("10");
                break;
    }//GEN-LAST:event_tipo_lineaActionPerformed
    }

    private void btn_menuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_menuActionPerformed
        // TODO add your handling code here:
        this.dispose();
        Menú m = new Menú();
        m.setVisible(true);
    }//GEN-LAST:event_btn_menuActionPerformed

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
            java.util.logging.Logger.getLogger(Líneas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Líneas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Líneas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Líneas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Líneas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_graficar;
    private javax.swing.JButton btn_limpiar;
    private javax.swing.JButton btn_menu;
    private javax.swing.JComboBox<String> cb_escala;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField maxX;
    private javax.swing.JTextField maxY;
    private javax.swing.JTextField minX;
    private javax.swing.JTextField minY;
    private javax.swing.JPanel panel_plano;
    private javax.swing.JTable tbl_pt;
    private javax.swing.JComboBox<String> tipo_color;
    private javax.swing.JComboBox<String> tipo_linea;
    // End of variables declaration//GEN-END:variables
}
