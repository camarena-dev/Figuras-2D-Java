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

public class Elipses extends javax.swing.JFrame {

    private Plano p;
    private DefaultTableModel model;
    private Color color_l;
    private Color color_r;

    public Elipses() {
        initComponents();
        model = (DefaultTableModel) tbl_pt.getModel();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_plano = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        minX = new javax.swing.JTextField();
        btn_graficar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        btn_limpiar = new javax.swing.JButton();
        maxX = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        tipo_metodo = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_pt = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        maxY = new javax.swing.JTextField();
        minY = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();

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

        jLabel4.setText("A");

        jLabel5.setText("B");

        minX.setText("0");

        btn_graficar.setText("Graficar plano");
        btn_graficar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_graficarActionPerformed(evt);
            }
        });

        jLabel7.setText("H");

        btn_limpiar.setText("Limpiar plano");
        btn_limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiarActionPerformed(evt);
            }
        });

        maxX.setText("12");

        jButton3.setText("Menú");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel8.setText("Origen");

        tipo_metodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Seleccione el método-", "Polinomial", "Trigonométrico" }));
        tipo_metodo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tipo_metodoActionPerformed(evt);
            }
        });

        tbl_pt.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Puntos", "A", "B"
            }
        ));
        jScrollPane1.setViewportView(tbl_pt);

        jLabel2.setText("Elige el método:");

        maxY.setText("6");

        minY.setText("0");

        jLabel3.setText("K");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_graficar, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btn_limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton3))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(minX, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addGap(35, 35, 35)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(34, 34, 34)
                                        .addComponent(jLabel3)
                                        .addGap(72, 72, 72)
                                        .addComponent(jLabel4)
                                        .addGap(70, 70, 70)
                                        .addComponent(jLabel5))
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(minY, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(maxX, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(maxY, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tipo_metodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(tipo_metodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(minX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(minY, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(maxX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(maxY, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(126, 126, 126)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_graficar)
                            .addComponent(btn_limpiar)
                            .addComponent(jButton3))
                        .addGap(21, 21, 21))
                    .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_graficarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_graficarActionPerformed
        // TODO add your handling code here:
        p = new Plano(panel_plano);

        int h = Integer.parseInt(minX.getText());
        int k = Integer.parseInt(minY.getText());
        int a = Integer.parseInt(maxX.getText());
        int b = Integer.parseInt(maxY.getText());

        double radio = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        int origen = (int) Math.round(radio);

        p.plano();

        switch (tipo_metodo.getSelectedItem().toString()) {
            case "Polinomial" -> {
                if (Integer.parseInt(minX.getText()) != 0 || Integer.parseInt(minY.getText()) != 0) {
                    for (double i = 0; i < 360; i += 45) {
                        double radianes = Math.toRadians(i);
                        p.punto((int) Math.round(a * Math.cos(radianes) + h), (int) Math.round(b * Math.sin(radianes) + k));
                        int A = (int) Math.round(a * Math.cos(radianes) + h);
                        int B = (int) Math.round(b * Math.sin(radianes) + k);
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), A, B});
                        p.puntoString("P" + (model.getRowCount()));
                        p.centro(h, k);
                    }
                } else {
                    for (double i = 0; i < 360; i += 45) {
                        double radianes = Math.toRadians(i);
                        p.punto((int) Math.round(a * Math.cos(radianes) + h), (int) Math.round(b * Math.sin(radianes) + k));
                        int A = (int) Math.round(a * Math.cos(radianes) + h);
                        int B = (int) Math.round(b * Math.sin(radianes) + k);
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), A, B});
                        p.puntoString("P" + (model.getRowCount()));
                    }
                }
            }
            case "Trigonométrico" -> {
                if (Integer.parseInt(minX.getText()) != 0 || Integer.parseInt(minY.getText()) != 0) {
                    for (double i = 0; i < 360; i += 45) {
                        double radianes = Math.toRadians(i);
                        p.punto((int) Math.round(a * Math.cos(radianes) + h), (int) Math.round(b * Math.sin(radianes) + k));
                        radio = Math.sqrt((a * Math.cos(radianes) + h) + (b * Math.sin(radianes) + k));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), (int) radio, (int) i});
                        p.puntoString("P" + (model.getRowCount()));
                        p.centro(h, k);
                    }
                } else {
                    for (double i = 0; i < 360; i += 45) {
                        double radianes = Math.toRadians(i);
                        p.punto((int) Math.round(a * Math.cos(radianes) + h), (int) Math.round(b * Math.sin(radianes) + k));
                        radio = Math.sqrt((a * Math.cos(radianes) + h) + (b * Math.sin(radianes) + k));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), (int) radio, (int) i});
                        p.puntoString("P" + (model.getRowCount()));
                    }
                }
            }
        }
    }//GEN-LAST:event_btn_graficarActionPerformed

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
                model.setColumnIdentifiers(new String[]{"Puntos", "X", "Y"});
                break;
            case "Trigonométrico":
                model.setColumnIdentifiers(new String[]{"Puntos", "R", "θ"});
                break;
            case "-Seleccione el método-":
                break;
        }
    }//GEN-LAST:event_tipo_metodoActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        this.dispose();
        Menú m = new Menú();
        m.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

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
            java.util.logging.Logger.getLogger(Elipses.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Elipses.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Elipses.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Elipses.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Elipses().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_graficar;
    private javax.swing.JButton btn_limpiar;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField maxX;
    private javax.swing.JTextField maxY;
    private javax.swing.JTextField minX;
    private javax.swing.JTextField minY;
    private javax.swing.JPanel panel_plano;
    private javax.swing.JTable tbl_pt;
    private javax.swing.JComboBox<String> tipo_metodo;
    // End of variables declaration//GEN-END:variables
}
