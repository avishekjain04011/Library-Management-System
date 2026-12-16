/** FIFO queue of member names. */
public class WaitingQueue {
    private static class Node { String name; Node next; Node(String n) { name = n; } }
    private Node front, rear;
    int size;
    void enqueue(String name) {
        Node n = new Node(name);
        if (front == null) front = rear = n; else { rear.next = n; rear = n; }
        size++;
    }
    String dequeue() {
        if (front == null) return null;
        String name = front.name;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return name;
    }
    boolean contains(String name) {
        for (Node c = front; c != null; c = c.next) if (c.name.equalsIgnoreCase(name)) return true;
        return false;
    }
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (Node c = front; c != null; c = c.next) s.append(s.length() > 0 ? " -> " : "").append(c.name);
        return s.toString();
    }
}
