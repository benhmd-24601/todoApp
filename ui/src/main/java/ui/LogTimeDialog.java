package ui;

import javax.swing.*;
import java.awt.*;

final class LogTimeDialog extends JDialog {
    private boolean ok = false;
    private final JTextField txtStart = new JTextField(25);
    private final JTextField txtEnd = new JTextField(25);

    LogTimeDialog(Frame owner, String taskId) {
        super(owner, "Log Manual Time", true);
        var panel = new JPanel(new GridBagLayout());
        var gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.anchor = GridBagConstraints.WEST;
        gc.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;
        gc.gridx = 0; gc.gridy = y; panel.add(new JLabel("Task ID"), gc);
        gc.gridx = 1; panel.add(nonEditable(taskId), gc); y++;

        gc.gridx = 0; gc.gridy = y; panel.add(new JLabel("Start (ISO 8601 'Z')"), gc);
        gc.gridx = 1; panel.add(txtStart, gc); y++;

        gc.gridx = 0; gc.gridy = y; panel.add(new JLabel("End (ISO 8601 'Z')"), gc);
        gc.gridx = 1; panel.add(txtEnd, gc); y++;

        var hint = new JLabel("e.g. 2025-10-25T14:05:00Z");
        hint.setFont(hint.getFont().deriveFont(Font.ITALIC, 11f));
        gc.gridx = 1; gc.gridy = y; gc.gridwidth = 1;
        panel.add(hint, gc);

        var buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        var okBtn = UiKit.buttonPrimary("Log");
        var cancelBtn = UiKit.buttonGhost("Cancel");
        buttons.add(okBtn);
        buttons.add(cancelBtn);

        okBtn.addActionListener(e -> { ok = true; dispose(); });
        cancelBtn.addActionListener(e -> dispose());

        var wrap = new JPanel(new BorderLayout());
        wrap.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        wrap.add(panel, BorderLayout.CENTER);
        wrap.add(buttons, BorderLayout.SOUTH);

        setContentPane(wrap);
        pack();
        setLocationRelativeTo(owner);
    }

    private JComponent nonEditable(String text) {
        var fld = new JTextField(text);
        fld.setEditable(false);
        fld.setBorder(BorderFactory.createEmptyBorder());
        return fld;
    }

    boolean isOk() { return ok; }
    String getStartIso() { return txtStart.getText().trim(); }
    String getEndIso() { return txtEnd.getText().trim(); }
}
