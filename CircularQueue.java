public class CircularQueue {

    private Packet[] queue;
    private int front;
    private int count;

    public CircularQueue() {
        queue = new Packet[4];
        front = 0;
        count = 0;
    }

    public void enqueue(Packet packet) {
        if (isFull()) {
            expandCapacity();
        }
        int rear = (front + count) % queue.length;
        queue[rear] = packet;
        count++;
    }

    public Packet dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        Packet packet = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;
        return packet;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == queue.length;
    }

    public void expandCapacity() {
        Packet[] bigger = new Packet[queue.length * 2];
        for (int i = 0; i < count; i++) {
            bigger[i] = queue[(front + i) % queue.length];
        }
        queue = bigger;
        front = 0;
    }

    public void displayAll() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            int index = (front + i) % queue.length;
            System.out.println("slot " + index + ": " + queue[index]);
        }
    }

    public int getCapacity() {
        return queue.length;
    }

    public int getFront() {
        return front;
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }
        return (front + count - 1) % queue.length;
    }
}
