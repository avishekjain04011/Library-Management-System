import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Small web backend. Run from the project folder. */
public class Server {
    static final Library lib = new Library();

    public static void main(String[] args) throws IOException {
        lib.add(103, "Data Structures", "Seymour Lipschutz");
        lib.add(101, "Java: The Complete Reference", "Herbert Schildt");
        lib.add(105, "Algorithms", "Robert Sedgewick");
        HttpServer s = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);
        s.createContext("/", x -> send(x, "text/html", Files.readString(Path.of("web/index.html"))));
        s.createContext("/api", Server::api);
        s.start();
        System.out.println("Open http://localhost:8080");
    }

    static void api(HttpExchange x) throws IOException {
        Map<String, String> p = new HashMap<>();
        String body = new String(x.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        for (String pair : body.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) p.put(kv[0], URLDecoder.decode(kv[1], StandardCharsets.UTF_8).trim());
        }
        String op = p.getOrDefault("op", "list"), msg = "";
        int id;
        try { id = Integer.parseInt(p.getOrDefault("id", "0")); }
        catch (NumberFormatException e) { id = 0; }

        Book found = null;
        switch (op) {
            case "add" -> msg = lib.add(id, p.getOrDefault("title", ""), p.getOrDefault("author", ""));
            case "remove" -> msg = lib.remove(id);
            case "issue" -> msg = lib.issue(id, p.getOrDefault("name", ""));
            case "return" -> msg = lib.giveBack(id);
            case "hash" -> {
                found = lib.index.get(id);
                msg = found == null ? "Book not found." : "Found by hashing (bucket " + lib.index.bucketOf(id) + ").";
            }
            case "binary" -> {
                Book[] sorted = lib.list.toArray();
                Sorter.selectionSortById(sorted);
                found = Searcher.binarySearchById(sorted, id);
                msg = found == null ? "Book not found." : "Found by binary search.";
            }
            case "title" -> {
                String key = p.getOrDefault("q", "");
                found = key.isEmpty() ? null : lib.list.searchByTitle(key);
                msg = found == null ? "Book not found." : "Found by linear search.";
            }
        }

        boolean search = op.equals("hash") || op.equals("binary") || op.equals("title");
        Book[] books = !search ? lib.list.toArray() : found == null ? new Book[0] : new Book[]{found};
        if (op.equals("sortTitle")) Sorter.insertionSortByTitle(books);
        if (op.equals("sortId")) Sorter.selectionSortById(books);

        StringJoiner j = new StringJoiner(",", "[", "]");
        for (Book b : books)
            j.add("{\"id\":" + b.id + ",\"title\":" + q(b.title) + ",\"author\":" + q(b.author)
                    + ",\"issuedTo\":" + (b.issuedTo == null ? "null" : q(b.issuedTo))
                    + ",\"queue\":" + q(b.queue.toString()) + "}");
        send(x, "application/json", "{\"msg\":" + q(msg) + ",\"books\":" + j + "}");
    }

    static String q(String s) {
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"").replaceAll("\\p{Cntrl}", " ") + "\"";
    }

    static void send(HttpExchange x, String type, String text) throws IOException {
        byte[] data = text.getBytes(StandardCharsets.UTF_8);
        x.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
        x.sendResponseHeaders(200, data.length);
        try (OutputStream o = x.getResponseBody()) { o.write(data); }
    }
}
