package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

final class Toolbar extends JPanel {
    Toolbar(ActionListener onStart,
            ActionListener onStop,
            ActionListener onLog,
            ActionListener onReport,
            ActionListener onComplete) {
        super(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        var left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        left.setOpaque(false);

        var start    = UiKit.buttonPrimary("Start");
        var stop     = UiKit.buttonDanger("Stop");
        var complete = UiKit.buttonSecondary("Complete");
        var log      = UiKit.buttonGhost("Log Manual");

        start.addActionListener(onStart);
        stop.addActionListener(onStop);
        complete.addActionListener(onComplete);
        log.addActionListener(onLog);

        left.add(start);
        left.add(stop);
        left.add(complete);
        left.add(log);

        var right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        var rep = UiKit.buttonSecondary("Today");
        rep.addActionListener(onReport);
        right.add(rep);

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.EAST);
    }
}
