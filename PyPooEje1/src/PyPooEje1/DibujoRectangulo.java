package PyPooEje1;

import javax.swing.*;
import java.awt.*;

public class DibujoRectangulo extends JPanel {

    private Rectangulo r1;
    private Rectangulo r2;

    public DibujoRectangulo(Rectangulo r1, Rectangulo r2) {
        this.r1 = r1;
        this.r2 = r2;
    }

    private int izquierda(Rectangulo r) {
        return (int) Math.min(r.getEsquina1().getX(), r.getEsquina2().getX());
    }

    private int derecha(Rectangulo r) {
        return (int) Math.max(r.getEsquina1().getX(), r.getEsquina2().getX());
    }

    private int arriba(Rectangulo r) {
        return (int) Math.min(r.getEsquina1().getY(), r.getEsquina2().getY());
    }

    private int abajo(Rectangulo r) {
        return (int) Math.max(r.getEsquina1().getY(), r.getEsquina2().getY());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Rectangulo A (azul)
        g.setColor(Color.BLUE);
        g.drawRect(
                izquierda(r1),
                arriba(r1),
                derecha(r1) - izquierda(r1),
                abajo(r1) - arriba(r1));

        // Rectangulo B (rojo)
        g.setColor(Color.RED);
        g.drawRect(
                izquierda(r2),
                arriba(r2),
                derecha(r2) - izquierda(r2),
                abajo(r2) - arriba(r2));
    }
}