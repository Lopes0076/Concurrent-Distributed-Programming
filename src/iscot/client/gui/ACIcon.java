package iscot.client.gui;

import java.awt.*;
import java.awt.geom.*;

import iscot.enums.AirConditioningMode;

public class ACIcon extends ComponentState {

    private AirConditioningMode mode = AirConditioningMode.Desligado;
    private double temperature = -1;

    public boolean isLigado() {
        return isAtivo();
    }

    /**
     * 
     * @param modo: valores
     */
    public void setModo(AirConditioningMode mode) {
        this.mode = mode;
        setAtivo(mode != AirConditioningMode.Desligado);
        repaint();
    }

    public AirConditioningMode getModo() {
        return mode;
    }

    public void setTemperatura(double temperatura) {
        if (temperatura < 16 || temperatura > 30) {
            throw new IllegalArgumentException(
                    "A temperatura deve estar entre 16 e 30 °C.");
        }

        this.temperature = temperatura;
    }

    public double getTemperatura() {
        return temperature;
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;

        g2.setStroke(new BasicStroke(4));

        if (mode == AirConditioningMode.Desligado) {

            g2.setColor(Color.GRAY);
            g2.fillOval(cx - 22, cy - 22, 44, 44);

        } else if (mode == AirConditioningMode.Frio) {

            g2.setColor(new Color(0, 135, 220));

            for (int angulo = 0; angulo < 180; angulo += 60) {

                double a = Math.toRadians(angulo);

                int dx = (int) (28 * Math.cos(a));
                int dy = (int) (28 * Math.sin(a));

                g2.drawLine(cx - dx, cy - dy,
                        cx + dx, cy + dy);
            }

        } else if (mode == AirConditioningMode.Aquecimento) {

            g2.setColor(Color.ORANGE);
            g2.fillOval(cx - 20, cy - 20, 40, 40);

            for (int angulo = 0; angulo < 360; angulo += 45) {

                double a = Math.toRadians(angulo);

                g2.drawLine(
                        cx + (int) (26 * Math.cos(a)),
                        cy + (int) (26 * Math.sin(a)),
                        cx + (int) (36 * Math.cos(a)),
                        cy + (int) (36 * Math.sin(a)));
            }

        } else if (mode == AirConditioningMode.Ventilação) {

            g2.setColor(corEstado());

            for (int i = 0; i < 3; i++) {

                Graphics2D folha = (Graphics2D) g2.create();

                folha.rotate(
                        Math.toRadians(i * 120), cx, cy);

                Path2D forma = new Path2D.Double();

                forma.moveTo(cx, cy - 5);

                forma.curveTo(
                        cx - 8, cy - 18,
                        cx - 12, cy - 35,
                        cx, cy - 39);

                forma.curveTo(
                        cx + 12, cy - 35,
                        cx + 8, cy - 18,
                        cx, cy - 5);

                forma.closePath();
                folha.fill(forma);
                folha.dispose();
            }

            g2.setColor(Color.GRAY);
            g2.fillOval(cx - 9, cy - 9, 18, 18);
        }

        g2.setColor(Color.DARK_GRAY);

        String texto = mode.toString();

        int largura = g2.getFontMetrics().stringWidth(texto);

        g2.drawString(texto, cx - largura / 2, cy + 60);

        g2.dispose();
    }
}