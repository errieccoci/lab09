package it.unibo.mvc;

import java.util.List;

/**
 * The interface of the Controller.
 *
 * @param <O> the type of object
 */
public interface Controller<O> {

    /**
     * Method to setting the element.
     * 
     * @param object the object to memorize
     */
    void setVariable(O object);

    /**
     * Method to get the element.
     * 
     * @return the element
     */
    List<O> getVariable();

}
