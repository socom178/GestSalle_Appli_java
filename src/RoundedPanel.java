

import java.awt.*;
import javax.swing.*;

public class RoundedPanel extends JPanel {

    private int cornerRadius = 30; // valeur par défaut

    // Constructeur vide (OBLIGATOIRE pour NetBeans Design)
    public RoundedPanel() {
        setOpaque(false);
    }

    // Constructeur avec paramètre (pour ton code personnalisé)
    public RoundedPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(),
                cornerRadius, cornerRadius);
    }
}