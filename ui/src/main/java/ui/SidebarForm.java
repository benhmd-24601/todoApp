package ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.BiConsumer;

final class SidebarForm extends JPanel {
    private final JTextField title = new JTextField();
    private final JSpinner estimate = new JSpinner(new SpinnerNumberModel(25, 0, 9999, 5));

    SidebarForm(BiConsumer<String, Integer> onCreate) {
        super(new GridBagLayout());
        setBorder(BorderFactory.createMatteBorder(0,0,0,1,new Color(230,235,240)));
        setPreferredSize(new Dimension(300, 10));
        setBackground(new Color(250, 252, 255));

        var header = new JLabel("New Task");
        header.setFont(header.getFont().deriveFont(Font.BOLD, 14f));

        var create = UiKit.buttonPrimary("Create");

        var gc = new GridBagConstraints();
        gc.insets = new Insets(8, 12, 8, 12);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1;

        gc.gridx = 0; gc.gridy = 0; add(header, gc);

        gc.gridy = 1; add(new JLabel("Title"), gc);
        gc.gridy = 2; add(title, gc);

        gc.gridy = 3; add(new JLabel("Estimate (min)"), gc);
        gc.gridy = 4; add(estimate, gc);

        gc.gridy = 5; gc.insets = new Insets(16, 12, 8, 12);
        add(create, gc);

        create.addActionListener(e -> {
            var t = title.getText().trim();
            if (t.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a task title.");
                return;
            }
            int est = (Integer) estimate.getValue();
            onCreate.accept(t, est == 0 ? null : est);
            title.setText("");
            estimate.setValue(25);
        });
    }
}
