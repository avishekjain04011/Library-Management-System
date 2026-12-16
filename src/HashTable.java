/** Hash table with separate chaining, bucket = id % 11. */
public class HashTable {
    private static class Entry { Book book; Entry next; Entry(Book b, Entry n) { book = b; next = n; } }
    private final Entry[] buckets = new Entry[11];
    int bucketOf(int id) { return Math.floorMod(id, buckets.length); }
    void put(Book b) { int i = bucketOf(b.id); buckets[i] = new Entry(b, buckets[i]); }
    Book get(int id) {
        for (Entry e = buckets[bucketOf(id)]; e != null; e = e.next)
            if (e.book.id == id) return e.book;
        return null;
    }
    void remove(int id) {
        int i = bucketOf(id);
        Entry prev = null;
        for (Entry e = buckets[i]; e != null; prev = e, e = e.next) {
            if (e.book.id != id) continue;
            if (prev == null) buckets[i] = e.next; else prev.next = e.next;
            return;
        }
    }
}
