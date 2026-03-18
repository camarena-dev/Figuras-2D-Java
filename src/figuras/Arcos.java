package figuras;

import java.awt.Color;
import static java.awt.Color.BLACK;
import static java.awt.Color.BLUE;
import static java.awt.Color.GREEN;
import static java.awt.Color.MAGENTA;
import static java.awt.Color.PINK;
import static java.awt.Color.RED;
import static java.awt.Color.YELLOW;
import javax.swing.table.DefaultTableModel;

public class Arcos extends javax.swing.JFrame {

    private Plano p;
    private DefaultTableModel model;
    private Color color_l;

    public Arcos() {
        initComponents();
        model = (DefaultTableModel) tbl_pt.getModel();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_plano = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_pt = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        origen_x = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        tipo_metodo = new javax.swing.JComboBox<>();
        tf_x1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        color_linea = new javax.swing.JComboBox<>();
        tf_x2 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        origen_y = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        tf_radio = new javax.swing.JTextField();
        angIni = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        angFin = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        btn_graficar = new javax.swing.JButton();
        btn_limpiar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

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

        tbl_pt.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Puntos", "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tbl_pt);

        jLabel3.setText("Y");

        jLabel4.setText("θ1");

        jLabel5.setText("θ2");

        origen_x.setText("0");

        jLabel7.setText("X");

        tipo_metodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione el método-", "Polinomial", "Trigonométrico" }));
        tipo_metodo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tipo_metodoActionPerformed(evt);
            }
        });

        tf_x1.setText("0");

        jLabel2.setText("Elige el método:");

        color_linea.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Negro", "Azul", "Rojo", "Verde", "Amarillo", "Magenta", "Rosa" }));

        tf_x2.setText("2");

        jLabel9.setText("Color de línea");

        origen_y.setText("0");

        jLabel1.setText("Origen");

        jLabel6.setText("Ángulos");

        jLabel8.setText("Radio");

        tf_radio.setText("10");

        angIni.setText("0");

        jLabel10.setText("X1");

        angFin.setText("90");

        jLabel12.setText("X2");

        btn_graficar.setText("Graficar plano");
        btn_graficar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_graficarActionPerformed(evt);
            }
        });

        btn_limpiar.setText("Limpiar plano");
        btn_limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiarActionPerformed(evt);
            }
        });

        jButton1.setText("Menú");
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
                .addGap(14, 14, 14)
                .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tipo_metodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_graficar)
                                .addGap(18, 18, 18)
                                .addComponent(btn_limpiar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(origen_x, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(jLabel7)
                                            .addGap(35, 35, 35)))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(origen_y, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(tf_x1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(tf_x2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(46, 46, 46)
                                            .addComponent(jLabel3)
                                            .addGap(82, 82, 82)
                                            .addComponent(jLabel10)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel12)
                                            .addGap(31, 31, 31))))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(tf_radio, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(angIni, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(63, 63, 63)
                                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel4)
                                            .addGap(46, 46, 46)))
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(angFin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(29, 29, 29)
                                            .addComponent(jLabel5))))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel9)
                                        .addComponent(color_linea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(127, 127, 127)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel6)
                                .addGap(53, 53, 53)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(tipo_metodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, 0)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel3)
                            .addComponent(jLabel10)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(origen_x, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(origen_y, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_x1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_x2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(tf_radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(angIni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(angFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(color_linea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_graficar)
                            .addComponent(btn_limpiar)
                            .addComponent(jButton1)))
                    .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_graficarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_graficarActionPerformed
        // TODO add your handling code here:
        p = new Plano(panel_plano);

        p.plano();

        String stringLinea = color_linea.getSelectedItem().toString();

        //color de la línea
        switch (stringLinea) {
            case "Negro":
                color_l = BLACK;
                break;
            case "Azul":
                color_l = BLUE;
                break;
            case "Rojo":
                color_l = RED;
                break;
            case "Verde":
                color_l = GREEN;
                break;
            case "Amarillo":
                color_l = YELLOW;
                break;
            case "Magenta":
                color_l = MAGENTA;
                break;
            case "Rosa":
                color_l = PINK;
                break;
        }

        int x = Integer.parseInt(origen_x.getText());
        int y = Integer.parseInt(origen_y.getText());
        int ini = Integer.parseInt(angIni.getText());
        int fin = Integer.parseInt(angFin.getText());
        int radio = Integer.parseInt(tf_radio.getText());
        int x1 = Integer.parseInt(tf_x1.getText());
        int x2 = Integer.parseInt(tf_x2.getText());

        int angFin = Math.abs(fin - ini);
        int angPFin = x2 * 45;
        int angPIni = x1 * 45;
        int puntoFin = fin / 45;
        int angActual = 0;

        switch (tipo_metodo.getSelectedItem().toString()) {
            case "Trigonométrico":
                if (x == 0 && y == 0) {
                    p.arco(-radio - x, -radio + y, radio * 2, ini, angFin, color_l);
                    for (int i = 0; i < puntoFin + 1; i++) {
                        double angle = 2 * Math.PI * i / 8;

                        int xP = x + (int) (radio * Math.cos(angle));
                        int yP = y + (int) (radio * Math.sin(angle));

                        p.punto(xP, yP);
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), radio, angActual});
                        angActual += 45;
                    }
                }
                if (x != 0 || y != 0) {
                    p.arco(-radio + x, -radio - y, radio * 2, ini, angFin, color_l);
                    for (int i = 0; i < puntoFin + 1; i++) {
                        double angle = 2 * Math.PI * i / 8;

                        // Calcular coordenadas (x, y) del punto
                        int xP = x + (int) (radio * Math.cos(angle));
                        int yP = y + (int) (radio * Math.sin(angle));

                        p.punto(xP, yP);
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), radio, angActual});
                        angActual += 45;
                    }
                }
                break;

            case "Polinomial":
                if (x == 0 && y == 0) {
                    p.arco(-radio - x, -radio + y, radio * 2, angPIni, angPFin, color_l);
                    for (int i = 0; i < puntoFin + 1; i++) {
                        double angle = 2 * Math.PI * i / 8;

                        int xP = x + (int) (radio * Math.cos(angle));
                        int yP = y + (int) (radio * Math.sin(angle));

                        p.punto(xP, yP);
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xP, yP});
                        angActual += 45;
                    }
                }
                if (x != 0 || y != 0) {
                    p.arco(-radio + x, -radio - y, radio * 2, angPIni, angPFin, color_l);
                    for (int i = 0; i < puntoFin + 1; i++) {
                        double angle = 2 * Math.PI * i / 8;

                        int xP = x + (int) (radio * Math.cos(angle));
                        int yP = y + (int) (radio * Math.sin(angle));

                        p.punto(xP, yP);
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), xP, yP});
                        angActual += 45;
                    }
                }
                break;
        }
    }//GEN-LAST:event_btn_graficarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        this.dispose();
        Menú m = new Menú();
        m.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        // TODO add your handling code here:
        model.setRowCount(0);
        repaint();
    }//GEN-LAST:event_btn_limpiarActionPerformed

    private void tipo_metodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tipo_metodoActionPerformed
        // TODO add your handling code here:
        repaint();
        model.setRowCount(0);

        switch (tipo_metodo.getSelectedItem().toString()) {
            case "Polinomial":
                model.setColumnIdentifiers(new String[]{"Puntos", "A", "B"});
                jLabel4.setText("X");
                jLabel5.setText("Y");
                break;
            case "Trigonométrico":
                model.setColumnIdentifiers(new String[]{"Puntos", "R", "θ"});
                jLabel4.setText("R");
                jLabel5.setText("θ");
                break;
    }//GEN-LAST:event_tipo_metodoActionPerformed
    }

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
            java.util.logging.Logger.getLogger(Arcos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Arcos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Arcos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Arcos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Arcos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField angFin;
    private javax.swing.JTextField angIni;
    private javax.swing.JButton btn_graficar;
    private javax.swing.JButton btn_limpiar;
    private javax.swing.JComboBox<String> color_linea;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField origen_x;
    private javax.swing.JTextField origen_y;
    private javax.swing.JPanel panel_plano;
    private javax.swing.JTable tbl_pt;
    private javax.swing.JTextField tf_radio;
    private javax.swing.JTextField tf_x1;
    private javax.swing.JTextField tf_x2;
    private javax.swing.JComboBox<String> tipo_metodo;
    // End of variables declaration//GEN-END:variables
}
