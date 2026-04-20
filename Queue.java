class Queue {
    String[] arr;
    int front, rear;

    public Queue(int n) {
        arr = new String[n];
        front = rear = 0;
    }

    void enqueue(String x) {
        arr[rear++] = x;
    }

    String dequeue() {
        return arr[front++];
    }

    boolean isEmpty() {
        return front == rear;
    }
}