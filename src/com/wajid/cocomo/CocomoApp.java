package com.wajid.cocomo;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Swing desktop UI and optional headless CLI wrapper for the Basic COCOMO model.
 */
public final class CocomoApp {

    private CocomoApp() {
    }

    public static void launchGui() {
        JFrame frame = new JFrame("COCOMO Effort & Schedule Estimator");
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Basic COCOMO Estimator");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Project Size (KLOC):"), gbc);

        JTextField klocField = new JTextField("32", 14);
        gbc.gridx = 1;
        panel.add(klocField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Project Mode:"), gbc);

        JComboBox<CocomoModel.ProjectMode> modeBox = new JComboBox<>(CocomoModel.ProjectMode.values());
        gbc.gridx = 1;
        panel.add(modeBox, gbc);

        JButton calcButton = new JButton("Calculate");
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(calcButton, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 4;
        gbc.gridx = 0;
        panel.add(new JLabel("Effort (Person-Months):"), gbc);
        JTextField effortField = readOnlyField();
        gbc.gridx = 1;
        panel.add(effortField, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        panel.add(new JLabel("Development Time (Months):"), gbc);
        JTextField timeField = readOnlyField();
        gbc.gridx = 1;
        panel.add(timeField, gbc);

        gbc.gridy = 6;
        gbc.gridx = 0;
        panel.add(new JLabel("Average Staff (Persons):"), gbc);
        JTextField staffField = readOnlyField();
        gbc.gridx = 1;
        panel.add(staffField, gbc);

        calcButton.addActionListener(e -> {
            try {
                double kloc = Double.parseDouble(klocField.getText().trim());
                CocomoModel.ProjectMode mode = (CocomoModel.ProjectMode) modeBox.getSelectedItem();
                CocomoModel.Estimate est = CocomoModel.estimate(kloc, mode);
                effortField.setText(String.format(Locale.ROOT, "%.2f", est.getEffortPersonMonths()));
                timeField.setText(String.format(Locale.ROOT, "%.2f", est.getDevelopmentMonths()));
                staffField.setText(String.format(Locale.ROOT, "%.2f", est.getAverageStaff()));
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Please enter a valid positive number for KLOC.\nDetails: " + ex.getMessage(),
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        frame.add(panel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static JTextField readOnlyField() {
        JTextField field = new JTextField(14);
        field.setEditable(false);
        return field;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            Double kloc = null;
            CocomoModel.ProjectMode mode = CocomoModel.ProjectMode.ORGANIC;
            for (int i = 0; i < args.length; i++) {
                if ("--kloc".equals(args[i]) && i + 1 < args.length) {
                    kloc = Double.parseDouble(args[++i]);
                } else if ("--mode".equals(args[i]) && i + 1 < args.length) {
                    mode = CocomoModel.ProjectMode.fromLabel(args[++i]);
                }
            }
            if (kloc == null) {
                System.out.println("Usage: CocomoApp [--kloc <number> --mode <organic|semi-detached|embedded>]");
                return;
            }
            CocomoModel.Estimate est = CocomoModel.estimate(kloc, mode);
            System.out.println(mode.getLabel() + " (" + kloc + " KLOC) -> " + est);
            return;
        }

        SwingUtilities.invokeLater(CocomoApp::launchGui);
    }
}
