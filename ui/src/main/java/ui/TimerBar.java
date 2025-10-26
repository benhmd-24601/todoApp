package ui;

import javax.swing.*;
import java.awt.*;
import java.time.Duration;
import java.time.Instant;
import java.util.function.Supplier;

final class TimerBar extends JPanel {
    private final JLabel status = new JLabel("No active timer");
    private final Supplier<Instant> activeStartSupplier;
    private final javax.swing.Timer swingTimer;

    TimerBar(Supplier<Instant> activeStartSupplier) {
        super(new BorderLayout());
        this.activeStartSupplier = activeStartSupplier;
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        setBackground(new Color(245, 248, 252));

        status.setFont(status.getFont().deriveFont(Font.BOLD, 13f));
        add(status, BorderLayout.WEST);

        swingTimer = new javax.swing.Timer(1000, e -> updateText());
        swingTimer.start();
        updateText();
    }

    void refreshNow() { updateText(); }

    private void updateText() {
        Instant start = activeStartSupplier.get();
        if (start == null) {
            status.setText("No active timer");
            return;
        }
        long secs = Duration.between(start, Instant.now()).getSeconds();
        long h = secs / 3600;
        long m = (secs % 3600) / 60;
        long s = secs % 60;
        status.setText(String.format("⏱  Running: %02d:%02d:%02d  (since %sZ)", h, m, s, start));
    }
}
