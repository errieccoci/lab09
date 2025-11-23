package it.unibo.mvc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/**
 * Application controller. Performs the I/O.
 */
public class Controller {

    private static final String DEFAULTNAME = "output.txt";
    private File current;

    /**
     * Costructor for Controller.
     * 
     * @param fileName name or namepath of the file
     * 
     * @throws IOException for reference
     */
    public Controller(final String fileName) throws IOException {
        if (fileName.isBlank() || fileName.isEmpty()) {
            throw new IllegalArgumentException("illegal name of file");
        }
        this.current = new File(fileName);
    }

    /**
     * Costruttor of Controller.
     * 
     * @throws IOException for refences
     */
    public Controller() throws IOException {
        this(DEFAULTNAME);
    }

    /**
     * Method that set a new current file.
     * 
     * @param newCurrent the new current file to set 
     * 
     * @throws IOException for reference
     * 
     */
    public void setCurrentFile(final File newCurrent) throws IOException {
        Objects.requireNonNull(newCurrent, "File is null");
        if (newCurrent.isDirectory() && newCurrent.exists()) {
            throw new FileNotFoundException("file is a dir");
        }
        if (newCurrent.exists()) {
            this.current = newCurrent;
        } else {
            throw new IllegalArgumentException("File doesn't exist");
        }
    }

    /**
     * method to read from file.
     * 
     * @return the file content 
     * 
     * @throws IOException for reference
     */
    public String read() throws IOException {
        String stringBuilder = "";

        for (final var line : Files.readAllLines(Path.of(getCurrentPath()), StandardCharsets.UTF_8)) {
            stringBuilder = stringBuilder.concat(line + System.lineSeparator());
        }
        return stringBuilder;

    }

    /**
     * Method that return the current file.
     * 
     * @return the current file
     */
    public File getCurrentFile() {
        return current;
    }

    /**
     * Method that return (in String format) the path
     * of the current file.
     * 
     * @return the name string path of the current file
     */
    public String getCurrentPath() {
        return current.getAbsolutePath();
    }

    /**
     * method that save the file.
     */
    public void saveCurrent() {

    }

    /**
     * Method that write a string in the 
     * current file.
     * 
     * @param newString the string to insert
     * @throws IOException for reference
     */
    public void write(final String newString) throws IOException {
        Objects.requireNonNull(newString);
        final PrintStream writer = new PrintStream(current, StandardCharsets.UTF_8);
        if (newString.isBlank() || newString.isEmpty()) {
            writer.close();
            throw new IllegalArgumentException("string not valid.");
        } 
        writer.print(newString);
        writer.close();
    }

}
