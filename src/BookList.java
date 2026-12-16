/** Singly linked list of books. */
public class BookList {
    private static class Node { Book book; Node next; Node(Book b) { book = b; } }
    private Node head, tail;
    private int size;
    void addLast(Book b) {
        Node n = new Node(b);
        if (head == null) head = tail = n; else { tail.next = n; tail = n; }
        size++;
    }
    void remove(int id) {
        Node prev = null;
        for (Node c = head; c != null; prev = c, c = c.next) {
            if (c.book.id != id) continue;
            if (prev == null) head = c.next; else prev.next = c.next;
            if (c == tail) tail = prev;
            size--;
            return;
        }
    }
    /** Linear search: first title containing the keyword. */
    Book searchByTitle(String key) {
        for (Node c = head; c != null; c = c.next)
            if (c.book.title.toLowerCase().contains(key.toLowerCase())) return c.book;
        return null;
    }
    Book[] toArray() {
        Book[] a = new Book[size];
        int i = 0;
        for (Node c = head; c != null; c = c.next) a[i++] = c.book;
        return a;
    }
}
