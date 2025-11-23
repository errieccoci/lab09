package it.unibo.mvc;

import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

/**
 * ControllerImpl.
 */
public class SimpleController implements Controller<String> {

    private String currentString;
    private List<String> arrayList;

    /**
     * Costructor that set the string currentString to empty.
     */
    public SimpleController() {
        this("");
    }

    /**
     * Costructor that set the string currentString to a string.
     * 
     * @param string the string to set
     */
    public SimpleController(final String string) {
        currentString = string;
        arrayList = new ArrayList<>();
    }

    /**
     * Method to setting the element.
     * 
     * @param object the object to memorize
     * 
     */
    @Override
    public void setVariable(final String object) {
        Objects.requireNonNull(object);
        currentString = object;
        arrayList.add(currentString);
    }

    /**
     * Method to get the element.
     * 
     * @return the history
     */
    @Override
    public List<String> getVariable() {
        if (currentString.isBlank() || currentString.isEmpty()) {
            throw new IllegalStateException("you didn't set the current string");
        }
        currentString = "";
        return new ArrayList<>(arrayList);
    }

}
