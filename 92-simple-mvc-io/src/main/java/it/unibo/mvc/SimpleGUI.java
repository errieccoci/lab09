package it.unibo.mvc;

import javax.swing.JButton;
import javax.swing.JFrame;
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
public final class SimpleGUI {

    private final JFrame myFrame = new JFrame();
    private final Controller controller;

    /**
     * The SimpleGUI costructor.
     * 
     * @throws FileNotFoundException for reference
     * @throws IOException for reference
     */
    public SimpleGUI() throws FileNotFoundException, IOException {

        final JPanel canva = new JPanel();
        final JTextArea text = new JTextArea();
        final JButton save = new JButton("save");
        controller = new Controller();
        myFrame.setTitle(this.getClass().getName());
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        canva.setLayout(new BorderLayout());
        canva.add(text, BorderLayout.CENTER);
        canva.add(save, BorderLayout.SOUTH);
        myFrame.setContentPane(canva);
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                controller.saveCurrent();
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

        myFrame.setSize(sw / prop, sh / prop);
        myFrame.setLocationByPlatform(true);
        //myFrame.pack();
        myFrame.setVisible(true);
    }

    /**
     * Launches the application.
     *
     * @param args ignored
     * @throws IOException for reference
     * @throws FileNotFoundException for reference
     */
    public static void main(final String... args) throws FileNotFoundException, IOException {
       new SimpleGUI().display();
    }
}
