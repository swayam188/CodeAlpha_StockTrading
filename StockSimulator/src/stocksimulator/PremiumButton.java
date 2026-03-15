package stocksimulator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PremiumButton extends JButton {

    private boolean isHovered = false;
    private Color originalColor;

    public PremiumButton(String text, Color bgColor, Color fgColor) {
        super(text);
        this.originalColor = bgColor;

        setForeground(fgColor);
        setBackground(bgColor);
        setFont(UIConstants.FONT_BOLD);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw background
        int radius = 10;
        if (getModel().isPressed()) {
            g2.setColor(originalColor.darker());
        } else if (isHovered) {
            g2.setColor(originalColor.brighter());
        } else {
            g2.setColor(originalColor);
        }
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        super.paintComponent(g);
        g2.dispose();
    }
}
