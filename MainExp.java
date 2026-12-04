package exp13;

//Name:M.VARSHA 
//Register Number:2117250020493

import javax.swing.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class MainExp {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Temperature Converter");

        JLabel label = new JLabel("Enter Temperature:");
        JTextField text = new JTextField(10);

        JButton button = new JButton("C to F");
        JButton button1 = new JButton("F to C");
        JButton clear = new JButton("Clear");

        JLabel result = new JLabel("Result:");

        JPanel panel = new JPanel();

        panel.add(label);
        panel.add(text);
        panel.add(button);
        panel.add(button1);
        panel.add(clear);
        panel.add(result);

        DecimalFormat df = new DecimalFormat("0.0#");

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (text.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame,
                            "Please enter temperature value.");
                        return;
                    }

                    double c = Double.parseDouble(text.getText().trim());
                    double f = (c * 9 / 5) + 32;

                    result.setText("Result: " + df.format(f) + " °F");
                }
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Invalid input! Please enter a numeric value.");
                }
            }
        });

        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (text.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame,
                            "Please enter temperature value.");
                        return;
                    }

                    double f = Double.parseDouble(text.getText().trim());
                    double c = (f - 32) * 5 / 9;

                    result.setText("Result: " + df.format(c) + " °C");
                }
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Invalid input! Please enter a numeric value.");
                }
            }
        });

        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                text.setText("");
                result.setText("Result:");
            }
        });

        frame.add(panel);
        frame.setSize(450, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name: M.Varsha");
        System.out.println("Reg. no: 2117250020493");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

    }
}
