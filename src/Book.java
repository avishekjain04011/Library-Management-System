public class Book {
    final int id;
    final String title, author;
    String issuedTo; // null means available
    final WaitingQueue queue = new WaitingQueue();
    Book(int id, String title, String author) { this.id = id; this.title = title; this.author = author; }
}
