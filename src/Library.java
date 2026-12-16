public class Library {
    final BookList list = new BookList();
    final HashTable index = new HashTable();
    String add(int id, String title, String author) {
        if (id <= 0 || title.isEmpty() || author.isEmpty()) return "Enter a positive ID, title and author.";
        if (index.get(id) != null) return "A book with this ID already exists.";
        Book b = new Book(id, title, author);
        list.addLast(b);
        index.put(b);
        return "Book added successfully.";
    }
    String remove(int id) {
        Book b = index.get(id);
        if (b == null) return "Book not found.";
        if (b.issuedTo != null) return "Cannot remove: book is currently issued.";
        list.remove(id);
        index.remove(id);
        return "Book removed.";
    }
    String issue(int id, String name) {
        Book b = index.get(id);
        if (b == null) return "Book not found.";
        if (name.isEmpty()) return "Member name cannot be empty.";
        if (b.issuedTo == null) { b.issuedTo = name; return "Book issued to " + name + "."; }
        if (b.issuedTo.equalsIgnoreCase(name)) return name + " already has this book.";
        if (b.queue.contains(name)) return name + " is already in the waiting queue.";
        b.queue.enqueue(name);
        return "Book is issued. " + name + " added to waiting queue (position " + b.queue.size + ").";
    }
    String giveBack(int id) {
        Book b = index.get(id);
        if (b == null) return "Book not found.";
        if (b.issuedTo == null) return "This book is not issued.";
        b.issuedTo = b.queue.dequeue();
        return b.issuedTo == null ? "Book returned."
                : "Book returned and issued to next member in queue: " + b.issuedTo + ".";
    }
}
