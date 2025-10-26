package ui;

import javax.swing.*;
import java.awt.*;

final class UiKit {

    static JButton buttonPrimary(String text) { return styled(text, new Color(34, 120, 212), Color.WHITE, true); }
    static JButton buttonSecondary(String text) { return styled(text, new Color(92, 107, 192), Color.WHITE, true); }
    static JButton buttonDanger(String text) { return styled(text, new Color(220, 53, 69), Color.WHITE, true); }
    static JButton buttonGhost(String text) { return styled(text, new Color(0,0,0,0), new Color(45, 55, 72), false); }

    private static JButton styled(String text, Color bg, Color fg, boolean filled) {
        var btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int arc = 16;
                if (filled) {
                    g2.setColor(getBackground());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
                } else {
                    g2.setColor(new Color(210, 215, 220));
                    g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, arc, arc);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(fg);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        btn.setContentAreaFilled(false); // we paint bg ourselves
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
