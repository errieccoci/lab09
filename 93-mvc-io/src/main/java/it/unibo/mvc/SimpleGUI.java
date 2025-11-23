package it.unibo.mvc;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {

    private static final int PROPORTIONS = 5;
    private final JFrame frame = new JFrame();
    private final SimpleController controller;

    /**
     * Costructor of SimpleGUI.
     */
    public SimpleGUI() {
        final JTextArea textArea = new JTextArea();
        final JTextField textField = new JTextField();
        final JButton print = new JButton("print");
        final JButton show = new JButton("show history");
        final JPanel panel = new JPanel();

        controller = new SimpleController();
        textArea.setEditable(false);
        panel.setLayout(new BorderLayout());
        panel.add(textField, BorderLayout.NORTH);
        panel.add(textArea, BorderLayout.CENTER);
        panel.add(show, BorderLayout.WEST);
        panel.add(print, BorderLayout.EAST);
        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        show.addActionListener(e -> {
            String sBuilder = "";
            textArea.setText("");
            for (final var i : controller.getVariable()) {
                sBuilder = sBuilder.concat(i + System.lineSeparator());
            }
            textArea.setText(sBuilder);
            textField.setText("");
        });

        print.addActionListener(e -> {
            controller.setVariable(textField.getText());
            System.out.println(textField.getText()); // NOPMD
            textField.setText("");

        });
    }

    /**
     * Method to display the gui.
     */
    public void display() {
        final Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        final int sy = (int) dim.getHeight();
        final int sx = (int) dim.getWidth();

        frame.setSize(sx / PROPORTIONS, sy / PROPORTIONS);
        frame.setLocationByPlatform(true);
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * main method.
     * 
     * @param args the array of params
     */
    public static void main(final String[] args) {
        new SimpleGUI().display();
    }
}
