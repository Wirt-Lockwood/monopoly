package Monopoly.DS;

public class MyQueue <T>{
    private T[] queue;
    private int front;
    private int rear;
    private int size;
    public MyQueue(int queueSize) {
        front = -1;
        rear = -1;
        size = queueSize;
        queue = (T[]) new Object[queueSize];
    }
    public void enqueue(T data) {
        if (rear == size-1 && front == -1) {
            System.out.println("Queue is full");
        }
        else if(rear == size-1 && front != -1) {
            int temp= front;
            front=front -1;
            while(temp != rear) {
                queue[temp] = queue[temp+1];
                temp++;
            }
            queue[rear] = data;
        }
        rear=rear+1;
        queue[rear] = data;
    }
    public T dequeue() {
        if (rear == front) {
            System.out.println("Queue is empty");
        }
        front = front + 1;
        T data = queue[front];
        queue[front] = null;
        return data;
    }

    public boolean isEmpty() {
        return front == rear ;
    }
    public T peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        }
        return queue[front+1];
    }
}
