// Places this class in the project's package so related game classes can use it.
package com.mycompany.racetofifty;

/**
 * A simple singly linked list written for this project.
 */
// Declares the MyLinkedList<T> class, which contains the data and operations for this part of the game.
public class MyLinkedList<T> {

    // Declares a field that stores information used internally by this class.
    private Node<T> head;
    // Declares a field that stores information used internally by this class.
    private int size;

    // Declares the public MyLinkedList method or constructor so other classes can use this operation.
    public MyLinkedList() {
        // Initializes head to null, establishing its starting value.
        head = null;
        // Initializes size to 0, establishing its starting value.
        size = 0;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public add method or constructor so other classes can use this operation.
    public void add(T data) {
        // Creates a new Node<> object and stores its reference in Node<T> newNode.
        Node<T> newNode = new Node<>(data);

        // Checks this condition and runs the following block only when the condition is true.
        if (head == null) {
            // Stores the result of the expression on the right in head.
            head = newNode;
        // Runs this alternative block when the preceding if condition was false.
        } else {
            // Stores the result of the expression on the right in Node<T> current.
            Node<T> current = head;

            // Repeats the following block as long as this condition remains true.
            while (current.getNext() != null) {
                // Reads a value from the object so the surrounding code can use it.
                current = current.getNext();
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Calls current.setNext to perform the operation indicated by its method name.
            current.setNext(newNode);
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Increases this counter by one to record another completed item or event.
        size++;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public get method or constructor so other classes can use this operation.
    public T get(int index) {
        // Checks this condition and runs the following block only when the condition is true.
        if (index < 0 || index >= size) {
            // Stops normal execution by reporting the specified exception to the caller.
            throw new IndexOutOfBoundsException("Index: " + index);
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Stores the result of the expression on the right in Node<T> current.
        Node<T> current = head;

        // Repeats the following block for each value covered by this loop's starting point and stopping condition.
        for (int i = 0; i < index; i++) {
            // Reads a value from the object so the surrounding code can use it.
            current = current.getNext();
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Sends this value back to the code that called the method and ends the current method.
        return current.getData();
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public findBySpaceNumber method or constructor so other classes can use this operation.
    public T findBySpaceNumber(int spaceNumber) {
        // Stores the result of the expression on the right in Node<T> current.
        Node<T> current = head;

        // Repeats the following block as long as this condition remains true.
        while (current != null) {
            // Reads a value from the object so the surrounding code can use it.
            SpecialSpace specialSpace = (SpecialSpace) current.getData();

            // Checks this condition and runs the following block only when the condition is true.
            if (specialSpace.getSpaceNumber() == spaceNumber) {
                // Sends this value back to the code that called the method and ends the current method.
                return current.getData();
            // Ends the current method, constructor, loop, conditional, or class block.
            }

            // Reads a value from the object so the surrounding code can use it.
            current = current.getNext();
        // Ends the current method, constructor, loop, conditional, or class block.
        }

        // Sends this value back to the code that called the method and ends the current method.
        return null;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public size method or constructor so other classes can use this operation.
    public int size() {
        // Sends this value back to the code that called the method and ends the current method.
        return size;
    // Ends the current method, constructor, loop, conditional, or class block.
    }

    // Declares the public isEmpty method or constructor so other classes can use this operation.
    public boolean isEmpty() {
        // Sends this value back to the code that called the method and ends the current method.
        return size == 0;
    // Ends the current method, constructor, loop, conditional, or class block.
    }
// Ends the current method, constructor, loop, conditional, or class block.
}
