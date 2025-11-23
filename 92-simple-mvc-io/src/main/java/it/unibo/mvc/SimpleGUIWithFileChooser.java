package it.unibo.mvc;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * A very simple program using a graphical interface.
 * 
 */
public final class SimpleGUIWithFileChooser {

    private final JFrame frame = new JFrame();
    private final Controller controller;

    /**
     * Custructor for SimpeGUIQWithFileChooser.
     * 
     * @throws IOException  for reference
     * 
     */
    public SimpleGUIWithFileChooser() throws IOException {
        final JPanel canva = new JPanel();
        final JButton browse = new JButton("Browse...");
        final JFileChooser fileChooser = new JFileChooser();
        final JTextArea secondfield = new JTextArea();
        final JTextArea mainfield = new JTextArea();
        final JButton save = new JButton("save");
        final JPanel upper = new JPanel();

        secondfield.setEditable(false);
        mainfield.setAutoscrolls(true);
        frame.setTitle(this.getClass().getName());
        upper.setLayout(new BorderLayout());
        upper.add(secondfield, BorderLayout.CENTER);
        upper.add(browse, BorderLayout.EAST);
        canva.setLayout(new BorderLayout());
        canva.add(upper, BorderLayout.NORTH);
        canva.add(mainfield, BorderLayout.CENTER);
        canva.add(save, BorderLayout.SOUTH);

        frame.setContentPane(canva);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        controller = new Controller();
        browse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                if (fileChooser.showSaveDialog(browse) == JFileChooser.APPROVE_OPTION) {

                    try {
                        controller.setCurrentFile(fileChooser.getSelectedFile());
                        secondfield.setText(controller.getCurrentPath());
                        mainfield.setText(controller.read());
                    } catch (final IOException error) {
                        JOptionPane.showMessageDialog(frame, error);
                        error.printStackTrace(); // NOPMD
                    }
                }
            }
        });

        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                try {
                    controller.write(mainfield.getText());
                    mainfield.setText("");
                    secondfield.setText("");
                } catch (final IOException error) {
                    JOptionPane.showMessageDialog(frame, "from the save: " + error);
                    error.printStackTrace(); // NOPMD
                }
            }
        });
    }

    /**
     * The method display the gui.
     * 
     */
    public void display() {
        final Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) dimension.getWidth();
        final int sh = (int) dimension.getHeight();
        final int prop = 5;

        frame.setSize(sw / prop, sh / prop);
        frame.setLocationByPlatform(true);
        //frame.pack();
        frame.setVisible(true);
    }

    /**
     * Launches the application.
     *
     * @param args ignored
     * @throws IOException for reference
     * @throws FileNotFoundException for reference
     */
    public static void main(final String... args) throws FileNotFoundException, IOException {
       new SimpleGUIWithFileChooser().display();
    }
}
