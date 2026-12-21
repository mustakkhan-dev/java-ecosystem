public class EnqueueDequeue {
    private final int[] data;
    private int front;
    private int rear;
    private int count;

    public EnqueueDequeue(int capacity) {
        this.data = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue overflow");
        }
        rear = (rear + 1) % data.length;
        data[rear] = value;
        count++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow");
        }
        int value = data[front];
        front = (front + 1) % data.length;
        count--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return data[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public void display() {
        System.out.print("Queue [front -> rear]: ");
        for (int i = 0; i < count; i++) {
            System.out.print(data[(front + i) % data.length] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        EnqueueDequeue queue = new EnqueueDequeue(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();

        System.out.println("Dequeued: " + queue.dequeue());
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);
        queue.display();
        System.out.println("Front element: " + queue.peek());
    }
}
