package umg.edu.gt.data_structure.stack.manual;

public class StackLinked<T> {

    private Node<T> top;
    private int count;

    // Constructor
    public StackLinked() {
        top = null;
        count = 0;
    }

    // 🔹 Método que tu Main usa (NO lo quitamos)
    public void initStack(T value) {
        top = new Node<>(value);
        count = 1;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.next = top;
        top = newNode;
        count++;
    }

    public T pop() {
        if (isEmpty()) {
            return null;
        }

        T value = top.value;
        top = top.next;
        count--;
        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow");
        }
        return top.value;
    }

    public int size() {
        return count;
    }

    public int getCount() {
        return count;
    }

    public Node<T> getNodeInit() {
        return top;
    }
}
