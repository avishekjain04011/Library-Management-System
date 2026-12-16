public class Searcher {
    static Book binarySearchById(Book[] sorted, int id) {
        int low = 0, high = sorted.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (sorted[mid].id == id) return sorted[mid];
            if (sorted[mid].id < id) low = mid + 1; else high = mid - 1;
        }
        return null;
    }
}
