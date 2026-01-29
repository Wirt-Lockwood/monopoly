package Monopoly.DS;

public class MyCircularLinkedList<T> {

    private Node<T> head;
    private Node<T> tail;
    private Node<T> current;
    private int size;

    public MyCircularLinkedList() {
        head = null;
        tail = null;
        current = null;
        size = 0;
    }


    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.setNext(newNode);
            current = head;
        } else {
            newNode.setNext(head);
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }


    public T getCurrent() {
        return current.getData();
    }


    public void move(int steps) {
        for (int i = 0; i < steps; i++) {
            current = current.getNext();
        }
    }

    public boolean passedGo(int steps) {
        Node<T> temp = current;

        for (int i = 0; i < steps; i++) {
            temp = temp.getNext();
            if (temp == head) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }
}