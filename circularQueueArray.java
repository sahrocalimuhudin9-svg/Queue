package practice;

public class circularQueueArray<T> {

    private static final int Distance_Capacity = 4;

    private int front, rear, count;
    private T[] Job;

    @SuppressWarnings("unchecked")
    public circularQueueArray(int initialCapacity) {

        front = rear = count = 0;
        Job = (T[]) new Object[initialCapacity];
    }

    public circularQueueArray() {
        this(Distance_Capacity);
    }

    // Enqueue
    public void enqueue(T element) {

        if (isFull()) {
            expandCapacity();
        }

        Job[rear] = element;
        rear = (rear + 1) % Job.length;
        count++;
    }

    // Expand Capacity
    @SuppressWarnings("unchecked")
    public void expandCapacity() {

        T[] arrayqueue =
                (T[]) new Object[Job.length * 2];

        for (int i = 0; i < count; i++) {

            arrayqueue[i] =
                    Job[(front + i) % Job.length];
        }

        Job = arrayqueue;

        front = 0;
        rear = count;

        System.out.println("Expanded successfully!");
    }

    // Dequeue
    public T dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        T removedElement = Job[front];

        Job[front] = null;

        front = (front + 1) % Job.length;

        count--;

        return removedElement;
    }

    // isFull
    public boolean isFull() {
        return count == Job.length;
    }

    // isEmpty
    public boolean isEmpty() {
        return count == 0;
    }

    // Size
    public int Size() {
        return count;
    }

    // Capacity
    public int getCapacity() {
        return Job.length;
    }

    // Display All
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No waiting jobs!");
            return;
        }

        for (int i = 0; i < count; i++) {

            int index = (front + i) % Job.length;

            System.out.println(Job[index]);
        }
    }
}