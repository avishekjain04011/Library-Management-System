public class Sorter {
    static void insertionSortByTitle(Book[] a) {
        for (int i = 1; i < a.length; i++) {
            Book key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].title.compareToIgnoreCase(key.title) > 0) { a[j + 1] = a[j]; j--; }
            a[j + 1] = key;
        }
    }
    static void selectionSortById(Book[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j].id < a[min].id) min = j;
            Book t = a[i]; a[i] = a[min]; a[min] = t;
        }
    }
}
