/**
 * MyLinkedList - a custom singly linked list implementation
 * used primarily to maintain a log of events in the Train Station Simulator
 * supports adding elements to the end and traversing all elements
 * 
 * @param <T> the type of elements stored in the list
 */
public class MyLinkedList<T> {
    // points to the first node
    private LLNode<T> head;  
    // points to the last node
    private LLNode<T> tail;  
    // number of elements in the list
    private int size;         

    //constructs an empty linked list
    public MyLinkedList() {
        head = tail = null;
        size = 0;
    }

    /**
     * appends an element to the end of the list
     * this operation runs in O(1) time due to the tail pointer
     * @param value the element to add to the end of the list
     */
    public void addLast(T value) {
        LLNode<T> newNode = new LLNode<>(value);
        
        if (head == null) {
            // list is empty, new node becomes both head and tail
            head = tail = newNode;
        } else {
            // add to the end and update tail
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * returns the number of elements in the list 
     * @return the size of the list
     */
    public int size() {
        return size;
    }

    /**
     * checks if the list is empty
     * @return true if the list has no elements, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * prints all elements in the list to standard output, one per line
     * useful for displaying the log in order
     */
    public void printAll() {
        LLNode<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    /**
     * returns a string representation of the list
     * format: [elem1 -> elem2 -> elem3]
     * @return a string showing all elements in order
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        
        LLNode<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        
        sb.append("]");
        return sb.toString();
    }
}

