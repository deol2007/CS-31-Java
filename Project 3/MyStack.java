/**
 * MyStack - a custom LIFO (Last-In-First-Out) stack implementation
 * using a singly linked list structure.
 * 
 * used to store trains in the holding track at the train station.
 * 
 * @param <T> the type of elements stored in the stack
 */
public class MyStack<T> {
    private StackNode<T> top;  // points to the top of the stack
    private int size;          // number of elements in the stack

    /**
     * constructs an empty stack.
     */
    public MyStack() {
        top = null;
        size = 0;
    }

    /**
     * pushes (adds) an element onto the top of the stack.
     * 
     * @param value the element to add to the stack
     */
    public void push(T value) {
        StackNode<T> newNode = new StackNode<>(value);
        newNode.next = top;  // new node points to the old top
        top = newNode;       // new node becomes the top
        size++;
    }

    /**
     * pops (removes and returns) the top element from the stack.
     * returns null if the stack is empty (avoids crash).
     * 
     * @return the top element, or null if stack is empty
     */
    public T pop() {
        if (isEmpty()) {
            return null;  // avoid crash on empty pop
        }
        
        T value = top.data;
        top = top.next;
        size--;
        return value;
    }

    /**
     * peeks at the top element without removing it.
     * 
     * @return the top element, or null if stack is empty
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    /**
     * checks if the stack is empty.
     * 
     * @return true if stack has no elements, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * returns the number of elements in the stack.
     * 
     * @return the size of the stack
     */
    public int size() {
        return size;
    }

    /**
     * returns a string representation of the stack.
     * format: top -> elements -> bottom
     * 
     * @return a string showing the stack contents with top at the left
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TOP -> ");
        
        StackNode<T> current = top;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" | ");
            }
            current = current.next;
        }
        
        sb.append(" -> BOTTOM");
        return sb.toString();
    }
}

