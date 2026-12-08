// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

/**
 * One node in the custom linked list.
 */
// Declares the Node<T> class, which contains the data and operations for this part of the game.
public class Node<T> {

    // Declares a field that stores this object's data and cannot be reassigned after initialization.
    private final T data;
    // Declares a field that stores information used internally by this class.
    private Node<T> next;

    // Declares the public Node method or constructor so other classes can use this operation.
    public Node(T data) {
        // Stores the result of the expression on the right in this.data.
        this.data = data;
        // Initializes this.next to null, establishing its starting value.
        this.next = null;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getData method or constructor so other classes can use this operation.
    public T getData() {
        // Sends this value back to the code that called the method and ends the current method.
        return data;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public getNext method or constructor so other classes can use this operation.
    public Node<T> getNext() {
        // Sends this value back to the code that called the method and ends the current method.
        return next;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public setNext method or constructor so other classes can use this operation.
    public void setNext(Node<T> next) {
        // Stores the result of the expression on the right in this.next.
        this.next = next;
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}
