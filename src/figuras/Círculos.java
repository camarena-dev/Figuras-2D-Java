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

public class Círculos extends javax.swing.JFrame {

    private Plano p;
    private DefaultTableModel model;
    private Color color_l;
    private Color color_r;

    public Círculos() {
        initComponents();
        this.setResizable(false);
        model = (DefaultTableModel) tbl_pt.getModel();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_plano = new javax.swing.JPanel();
        tipo_metodo = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_pt = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        maxY = new javax.swing.JTextField();
        minY = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        minX = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        maxX = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        lb_formula = new javax.swing.JLabel();
        color_linea = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        color_relleno = new javax.swing.JComboBox<>();
        btn_graficar = new javax.swing.JButton();
        btn_limpiar = new javax.swing.JButton();
        btn_menu = new javax.swing.JButton();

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
                "Puntos", "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tbl_pt);

        jLabel2.setText("Elige el método:");

        maxY.setText("5");

        minY.setText("2");

        jLabel3.setText("Y");

        jLabel4.setText("X");

        jLabel5.setText("Y");

        minX.setText("2");

        jLabel7.setText("X");

        maxX.setText("5");

        jLabel8.setText("Origen");

        lb_formula.setText("Fórmula");

        color_linea.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Negro", "Azul", "Rojo", "Verde", "Amarillo", "Magenta", "Rosa" }));

        jLabel9.setText("Color de línea");

        jLabel11.setText("Color de relleno");

        color_relleno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vacío", "Azul", "Rojo", "Verde", "Amarillo", "Magenta", "Rosa" }));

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

        btn_menu.setText("Menú");
        btn_menu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_menuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(color_linea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(color_relleno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel2)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(tipo_metodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lb_formula)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addGap(112, 112, 112)
                                            .addComponent(jLabel8)
                                            .addGap(110, 110, 110))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGap(99, 99, 99)
                                            .addComponent(jLabel4)
                                            .addGap(75, 75, 75)
                                            .addComponent(jLabel5)
                                            .addGap(71, 71, 71)))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(btn_graficar, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(btn_limpiar)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(btn_menu))
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(minX, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGroup(layout.createSequentialGroup()
                                                    .addComponent(jLabel7)
                                                    .addGap(35, 35, 35)))
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                    .addGap(34, 34, 34)
                                                    .addComponent(jLabel3))
                                                .addGroup(layout.createSequentialGroup()
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(minY, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(maxX, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(maxY, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                                .addGap(10, 10, 10)))))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(tipo_metodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(lb_formula, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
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
                        .addGap(44, 44, 44)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(color_linea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(color_relleno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_graficar)
                            .addComponent(btn_limpiar)
                            .addComponent(btn_menu)))
                    .addComponent(panel_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_graficarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_graficarActionPerformed
        // TODO add your handling code here:
        p = new Plano(panel_plano);
        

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

        String stringRelleno = color_relleno.getSelectedItem().toString();

        //color relleno
        switch (stringRelleno) {
            case "Vacío":
                color_r = BLACK;
                break;
            case "Azul":
                color_r = BLUE;
                break;
            case "Rojo":
                color_r = RED;
                break;
            case "Verde":
                color_r = GREEN;
                break;
            case "Amarillo":
                color_r = YELLOW;
                break;
            case "Magenta":
                color_r = MAGENTA;
                break;
            case "Rosa":
                color_r = PINK;
                break;
        }

        int h = Integer.parseInt(minX.getText());
        int k = Integer.parseInt(minY.getText());
        int x = Integer.parseInt(maxX.getText());
        int y = Integer.parseInt(maxY.getText());

        int origen;
        int diametro = 0;

        double radio = 0;

        if (x == h || y == k) {
            JOptionPane.showMessageDialog(null, "Los datos ingresados forman un punto");
            return;
        }
        
        p.plano();

        switch (tipo_metodo.getSelectedItem().toString()) {
            case "Polinomial":
                if (Integer.parseInt(minX.getText().toString()) != 0 || Integer.parseInt(minY.getText().toString()) != 0) {
                    lb_formula.setText("(x-h)^2 + (y-k)^2 = r^2");
                    radio = Math.sqrt(Math.pow(x - h, 2) + Math.pow(y - k, 2));
                    origen = (int) Math.round(radio);
                    diametro = (int) Math.round(radio * 2);

                    p.relleno(h - origen, -origen + k * -1, diametro, diametro, color_r);
                    p.circulo(h - origen, -origen + k * -1, diametro, diametro, color_l);
                    p.centro(h,k);

                    int[] puntosX = {h + origen, h, h - origen, h};
                    int[] puntosY = {k, k - origen, k, k + origen};

                    for (int i = 0; i < 4; i++) {
                        p.punto(puntosX[i], puntosY[i]);
                        p.puntoString("P" + (i + 1));
                        model.addRow(new Object[]{"P" + (i + 1), puntosX[i], puntosY[i]});
                    }
                } else {
                    lb_formula.setText("y^2=r^2-x^2");
                    radio = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
                    diametro = (int) Math.round(radio * 2);
                    origen = (int) Math.round(radio) * -1;

                    p.relleno(origen, origen, diametro, diametro, color_r);
                    p.circulo(origen, origen, diametro, diametro, color_l);

                    int[] puntosX = {x, Math.abs(origen), x, 0, -x, origen, -x, 0};
                    int[] puntosY = {y, 0, -y, origen, -y, 0, y, Math.abs(origen)};

                    for (int i = 0; i < 8; i++) {
                        p.punto(puntosX[i], puntosY[i]);
                        p.puntoString("P" + (i + 1));
                        model.addRow(new Object[]{"P" + (i + 1), puntosX[i], puntosY[i]});
                    }
                }
                break;
            case "Trigonométrico":
                lb_formula.setText("x=rcosθ; y=rsenθ");

                if (Integer.parseInt(minX.getText().toString()) != 0 || Integer.parseInt(minY.getText().toString()) != 0) {
                    radio = Math.sqrt(Math.pow(x - h, 2) + Math.pow(y - k, 2));
                    origen = (int) Math.round(radio);
                    diametro = (int) Math.round(radio * 2);

                    p.relleno(h - origen, -origen + k * -1, diametro, diametro, color_r);
                    p.circulo(h - origen, -origen + k * -1, diametro, diametro, color_l);
                    p.centro(h, k);

                    for (double i = 0; i < 360; i += 45) {
                        double radianes = Math.toRadians(i);
                        p.punto((int) Math.round(h + radio * Math.cos(radianes)), (int) Math.round(k + radio * Math.sin(radianes)));
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), Math.abs(origen), (int) i});
                    }
                } else {
                    radio = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
                    diametro = (int) Math.round(radio * 2);
                    origen = (int) Math.round(radio) * -1;

                    p.relleno(origen, origen, diametro, diametro, color_r);
                    p.circulo(origen, origen, diametro, diametro, color_l);

                    for (double i = 0; i < 360; i += 45) {
                        double radianes = Math.toRadians(i);
                        p.punto((int) Math.round(radio * Math.cos(radianes)), (int) Math.round(radio * Math.sin(radianes)));
                        p.puntoString("P" + (model.getRowCount() + 1));
                        model.addRow(new Object[]{"P" + (model.getRowCount() + 1), Math.abs(x), (int) i});
                    }
                }
                break;
        }
    }//GEN-LAST:event_btn_graficarActionPerformed

    private void tipo_metodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tipo_metodoActionPerformed
        // TODO add your handling code here:
        repaint();
        model.setRowCount(0);
        
        switch (tipo_metodo.getSelectedItem().toString()) {
            case "Polinomial":
                model.setColumnIdentifiers(new String[]{"Puntos", "X", "Y"});
                lb_formula.setText("y^2=r^2-x^2");
                jLabel4.setText("X");
                jLabel5.setText("Y");
                break;
            case "Trigonométrico":
                model.setColumnIdentifiers(new String[]{"Puntos", "R", "θ"});
                lb_formula.setText("x=rcosθ; y=rsenθ");
                jLabel4.setText("R");
                jLabel5.setText("θ");
                break;
            case "-Seleccione el método-":
                lb_formula.setText("Fórmula");
                break;
        }
    }//GEN-LAST:event_tipo_metodoActionPerformed

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        // TODO add your handling code here:
        model.setRowCount(0);
        repaint();
    }//GEN-LAST:event_btn_limpiarActionPerformed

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
            java.util.logging.Logger.getLogger(Círculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Círculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Círculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Círculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Círculos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_graficar;
    private javax.swing.JButton btn_limpiar;
    private javax.swing.JButton btn_menu;
    private javax.swing.JComboBox<String> color_linea;
    private javax.swing.JComboBox<String> color_relleno;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lb_formula;
    private javax.swing.JTextField maxX;
    private javax.swing.JTextField maxY;
    private javax.swing.JTextField minX;
    private javax.swing.JTextField minY;
    private javax.swing.JPanel panel_plano;
    private javax.swing.JTable tbl_pt;
    private javax.swing.JComboBox<String> tipo_metodo;
    // End of variables declaration//GEN-END:variables
}
