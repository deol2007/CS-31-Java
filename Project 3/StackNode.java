/**
 * Sarika Deol
 * StackNode - A helper node class for MyStack.
 * each node contains generic data and a reference to the next node.
 * 
 * @param <T> the type of data stored in the node
 */
class StackNode<T> {
    T data;             // the data stored in this node
    StackNode<T> next;  // reference to the next node (lower in the stack)

    /**
     * constructs a node with the given data.
     * the next reference is initialized to null.
     * 
     * @param data the data to store in this node
     */
    StackNode(T data) {
        this.data = data;
        this.next = null;
    }
}
