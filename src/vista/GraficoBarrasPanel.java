/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author pazga
 */

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JPanel;

public class GraficoBarrasPanel extends JPanel {

    private LinkedHashMap<String, Integer> datos;
    private String titulo;
    private String prefijoValor;

    private static final Color[] PALETA_BARRAS = {
        new Color(37, 99, 235),   // Azul acento (#2563EB)
        new Color(14, 116, 144),  // Cian oscuro (#0E7490)
        new Color(79, 70, 229),   // Índigo (#4F46E5)
        new Color(15, 118, 110)   // Verde azulado (#0F766E)
    };

    public GraficoBarrasPanel() {
        this.datos = new LinkedHashMap<>();
        this.titulo = "Estadísticas del Torneo";
        this.prefijoValor = "";
        setBackground(Color.WHITE);
    }

    public void actualizarDatos(LinkedHashMap<String, Integer> nuevosDatos, String titulo, String prefijoValor) {
        this.datos = (nuevosDatos != null) ? nuevosDatos : new LinkedHashMap<>();
        this.titulo = (titulo != null) ? titulo : "";
        this.prefijoValor = (prefijoValor != null) ? prefijoValor : "";
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();

        g2.setColor(new Color(30, 41, 59));
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        FontMetrics fmTitulo = g2.getFontMetrics();
        int xTitulo = (ancho - fmTitulo.stringWidth(titulo)) / 2;
        g2.drawString(titulo, Math.max(20, xTitulo), 35);

        if (datos.isEmpty()) {
            g2.setColor(new Color(100, 116, 139));
            g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
            g2.drawString("No hay datos registrados para graficar.", ancho / 2 - 120, alto / 2);
            return;
        }

        int margenIzq = 65;
        int margenDer = 40;
        int margenSup = 65;
        int margenInf = 65;

        int areaAncho = ancho - margenIzq - margenDer;
        int areaAlto = alto - margenSup - margenInf;

        if (areaAncho <= 0 || areaAlto <= 0) {
            return;
        }

        int maxValor = 1;
        for (int v : datos.values()) {
            if (v > maxValor) {
                maxValor = v;
            }
        }

        g2.setColor(new Color(148, 163, 184));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(margenIzq, margenSup, margenIzq, margenSup + areaAlto);
        g2.drawLine(margenIzq, margenSup + areaAlto, margenIzq + areaAncho, margenSup + areaAlto);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
        for (int i = 0; i <= 4; i++) {
            int yLinea = margenSup + areaAlto - (areaAlto * i / 4);
            int valorMarca = maxValor * i / 4;

            g2.setColor(new Color(226, 232, 240));
            g2.drawLine(margenIzq + 1, yLinea, margenIzq + areaAncho, yLinea);

            g2.setColor(new Color(71, 85, 105));
            String etiquetaY = prefijoValor + valorMarca;
            int anchoEtiqueta = g2.getFontMetrics().stringWidth(etiquetaY);
            g2.drawString(etiquetaY, margenIzq - anchoEtiqueta - 8, yLinea + 4);
        }

        int cantidad = datos.size();
        int espacioSlot = areaAncho / cantidad;
        int anchoBarra = Math.min(90, (int) (espacioSlot * 0.55));
        int indice = 0;

        for (Map.Entry<String, Integer> entry : datos.entrySet()) {
            String etiqueta = entry.getKey();
            int valor = entry.getValue();

            int altoBarra = (int) (((double) valor / maxValor) * (areaAlto - 10));
            int xBarra = margenIzq + (indice * espacioSlot) + (espacioSlot - anchoBarra) / 2;
            int yBarra = margenSup + areaAlto - altoBarra;

            g2.setColor(PALETA_BARRAS[indice % PALETA_BARRAS.length]);
            g2.fillRoundRect(xBarra, yBarra, anchoBarra, altoBarra, 8, 8);

            g2.setColor(new Color(15, 23, 42));
            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            String textoValor = prefijoValor + valor;
            int wVal = g2.getFontMetrics().stringWidth(textoValor);
            g2.drawString(textoValor, xBarra + (anchoBarra - wVal) / 2, yBarra - 6);

            g2.setColor(new Color(51, 65, 85));
            g2.setFont(new Font("SansSerif", Font.BOLD, 12));
            int wEtiq = g2.getFontMetrics().stringWidth(etiqueta);
            g2.drawString(etiqueta, xBarra + (anchoBarra - wEtiq) / 2, margenSup + areaAlto + 22);

            indice++;
        }
    }
}