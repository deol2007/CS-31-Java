/**
 * LLNode - a helper node class for MyLinkedList
 * each node contains generic data and a reference to the next node
 * @param <T> the type of data stored in the node
 */
class LLNode<T> {
    T data;           // the data stored in this node
    LLNode<T> next;   // reference to the next node in the list

    /**
     * constructs a node with the given data
     * the next reference is initialized to null
     * @param data the data to store in this node
     */
    LLNode(T data) {
        this.data = data;
        this.next = null;
    }
}
