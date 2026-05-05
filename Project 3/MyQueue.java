/**
 * MyQueue - a custom FIFO (First-In-First-Out) queue implementation
 * using a singly linked list structure.
 * 
 * @param <T> the type of elements stored in the queue
 */
public class MyQueue<T> {
    // Points to the first node (dequeue from here)
    private QueueNode<T> front;  
    // points to the last node (enqueue to here)
    private QueueNode<T> rear;   
    private int size;

    // Constructs an empty queue.
    public MyQueue() {
        front = rear = null;
        size = 0;
    }

    /**
     * enqueues (adds) an element to the rear of the queue
     * 
     * @param value the element to add
     */
    public void enqueue(T value) {
        QueueNode<T> newNode = new QueueNode<>(value);
        
        if (isEmpty()) {
            // queue is empty, new node becomes both front and rear
            front = rear = newNode;
        } else {
            // add to the rear
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /**
     * dequeues (removes and returns) the front element from the queue
     * returns null if the queue is empty (avoids crash)
     * @return the front element, or null if queue is empty
     */
    public T dequeue() {
        if (isEmpty()) {
            // avoid crash on empty dequeue
            return null;  
        }
        
        T value = front.data;
        front = front.next;
        size--;
        
        // ff queue becomes empty, rear should also be null
        if (isEmpty()) {
            rear = null;
        }
        
        return value;
    }

    /**
     * peeks at the front element without removing it
     * @return the front element, or null if queue is empty
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return front.data;
    }

    /**
     * checks if the queue is empty
     * @return true if queue has no elements, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * returns the number of elements in the queue
     * @return The size of the queue
     */
    public int size() {
        return size;
    }

    /**
     * returns a string representation of the queue.
     * format: front -> elements-> rear
     * @return a string showing the queue contents
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FRONT -> ");
        
        QueueNode<T> current = front;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        
        sb.append(" <- REAR");
        return sb.toString();
    }
}

/**
 * QueueNode - helper node class for MyQueue
 * each node contains data and a reference to the next node
 * @param <T> the type of data stored in the node
 */
class QueueNode<T> {
    T data;
    QueueNode<T> next;

    /**
     * constructs a node with the given data
     * 
     * @param data the data to store in this node
     */
    QueueNode(T data) {
        this.data = data;
        this.next = null;
    }
}
