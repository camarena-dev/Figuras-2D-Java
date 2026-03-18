package figuras;

import java.awt.Color;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class Plano {

    private final JPanel p;
    private final int ancho;
    private final int alto;
    Graphics2D g;
    private int x;
    private int y;

    public Plano(JPanel p) {
        this.p = p;
        ancho = p.getWidth();
        alto = p.getHeight();
        g = (Graphics2D) p.getGraphics();
    }

    public void plano() {
        //Metodo para dibujar la cuadrícula del plano
        g.setColor(new Color(0, 0, 255, 75));
        //líneas verticales Y a partir del centro positivo
        for (int i = alto / 2 + 20; i < alto; i += 20) {
            //drawline(x1,y1,x2,y2)
            g.drawLine(i, 0, i, ancho);
        }
        //verticales Y negativas
        for (int i = 20; i < alto / 2; i += 20) {
            g.drawLine(i, 0, i, ancho);
        }
        //horizontales X positivas
        for (int i = 20; i < ancho / 2; i += 20) {
            g.drawLine(0, i, ancho, i);
        }
        //horizontales X negativas
        for (int i = ancho / 2 + 20; i < ancho; i += 20) {
            g.drawLine(0, i, alto, i);
        }

        //Dibujar las lineas del plano
        g.setColor(Color.BLACK);
        g.drawLine(alto / 2, 0, alto / 2, ancho);
        g.drawLine(0, ancho / 2, alto, ancho / 2);

        //Metodo para dibujar las lineas de los ejes
        //verticales Y negativas
        for (int i = 20; i < ancho / 2; i += 20) {
            g.drawLine(i, alto / 2 - 5, i, alto / 2 + 5);
        }
        //verticales Y postiivas
        for (int i = ancho / 2 + 20; i < ancho; i += 20) {
            g.drawLine(i, alto / 2 - 5, i, alto / 2 + 5);
        }
        //horizontales X postivas
        for (int i = 20; i < alto / 2; i += 20) {
            g.drawLine(ancho / 2 - 5, i, ancho / 2 + 5, i);
        }
        //horizontales X negativas
        for (int i = alto / 2 + 20; i < alto; i += 20) {
            g.drawLine(ancho / 2 - 5, i, ancho / 2 + 5, i);
        }

        //Metodo para dibujar las etiquetas de las marcas
        g.setColor(Color.DARK_GRAY);
        //eje y positivo
        for (int i = alto / 2 - 15, j = 1; i > 15; i -= 20, j++) {
            //drawString(string, x, y)
            g.drawString(String.valueOf(j), ancho / 2 + 10, i);
        }
        //eje y negativo
        for (int i = alto / 2 + 25, j = -1; i < alto; i += 20, j--) {
            g.drawString(String.valueOf(j), ancho / 2 + 10, i);
        }
        //eje x positivo
        for (int i = ancho / 2 + 20, j = 1; i < ancho; i += 20, j++) {
            g.drawString(String.valueOf(j), i, alto / 2 + 20);
        }
        for (int i = ancho / 2 - 25, j = -1; i > 0; i -= 20, j--) {
            g.drawString(String.valueOf(j), i, alto / 2 + 20);
        }

        //metodo para dibujar las etiquetas de los ejes
        g.drawString("Eje X", ancho - 40, alto / 2 - 10);
        g.drawString("Eje Y", ancho / 2 + 30, 20);

        //dibuja punto en origen
        g.setColor(Color.RED);
        g.fillOval(ancho / 2 - 3, alto / 2 - 3, 7, 7);

        //dibuja etiqueta Origen
        g.setColor(Color.DARK_GRAY);
        g.drawString("Origen", ancho / 2 + 2, alto / 2 - 5);
    }

    public void linea(int x1, int y1, int x2, int y2, Color c) {
        g.setColor(c);
        //drawLine(x1,y1,x2,y2)
        //ancho / 2 + x1*20, ancho / 2 + x2*20
        g.drawLine(ancho / 2 + x1 * 20, alto / 2 - y1 * 20, ancho / 2 + x2 * 20, alto / 2 - y2 * 20);
    }

    public void punto(int x, int y) {
        this.x = x;
        this.y = y;

        g.setColor(Color.BLUE);
        g.fillOval(ancho / 2 + x * 20 - 3, alto / 2 - y * 20 - 3, 7, 7);
    }

    public void puntoString(String p) {
        g.setColor(Color.MAGENTA);
        g.drawString(p, ancho / 2 + x * 20 + 2, alto / 2 - y * 20 - 3);
    }

    public void circulo(int h, int k, int x, int y, Color c) {
        g.setColor(c);
        g.drawOval(ancho / 2 + h * 20, alto / 2 + k * 20, x * 20, y * 20);
        System.out.println(ancho / 2 + h * 20);
        System.out.println(alto / 2 + k * 20);
    }

    public void relleno(int h, int k, int x, int y, Color c) {
        if (c == Color.BLACK) {
            return;
        }

        g.setColor(c);
        g.fillOval(ancho / 2 + h * 20, alto / 2 + k * 20, x * 20, y * 20);
    }

    public void arco(int x, int y, int r, int angIni, int angFin, Color c) {
        g.setColor(c);
        //posición del arco(x),posición del arco(y), ancho, alto, angulo en el que empieza, angulo en el que termina
        g.drawArc(ancho / 2 + x * 20, alto / 2 + y * 20, r * 20, r * 20, angIni, angFin);
    }

    public void centro(int x, int y) {
        this.x = x;
        this.y = y;

        g.setColor(Color.GREEN);
        g.fillOval(ancho / 2 + x * 20 - 3, alto / 2 - y * 20 - 3, 7, 7);

        g.setColor(Color.BLACK);
        g.drawString("Centro", ancho / 2 + x * 20 + 2, alto / 2 - y * 20 - 3);
    }
}
