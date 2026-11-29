import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NotesManager {

    static class Note {
        private final int id;
        private String title;
        private String content;
        private final String createdAt;

        public Note(int id, String title, String content) {
            this.id = id;
            this.title = title;
            this.content = content;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            this.createdAt = LocalDateTime.now().format(formatter);
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getContent() {
            return content;
        }

        public boolean matches(String keyword) {
            String lower = keyword.toLowerCase();
            return title.toLowerCase().contains(lower) || content.toLowerCase().contains(lower);
        }

        @Override
        public String toString() {
            return String.format("[%d] %s (%s)%n    %s", id, title, createdAt, content);
        }
    }

    private final List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public void addNote(String title, String content) {
        notes.add(new Note(nextId++, title, content));
        System.out.println("Note saved.");
    }

    public void viewNotes() {
        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }
        System.out.println("\n--- All Notes ---");
        for (Note note : notes) {
            System.out.println(note);
        }
    }

    public void searchNotes(String keyword) {
        List<Note> results = new ArrayList<>();
        for (Note note : notes) {
            if (note.matches(keyword)) {
                results.add(note);
            }
        }
        if (results.isEmpty()) {
            System.out.println("No notes matching \"" + keyword + "\".");
            return;
        }
        System.out.println("\n--- Search Results ---");
        for (Note note : results) {
            System.out.println(note);
        }
    }

    public void deleteNote(int id) {
        boolean removed = notes.removeIf(note -> note.getId() == id);
        if (removed) {
            System.out.println("Note #" + id + " deleted.");
        } else {
            System.out.println("Note #" + id + " not found.");
        }
    }

    public static void main(String[] args) {
        NotesManager manager = new NotesManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Notes Manager ===");
            System.out.println("1. Add Note");
            System.out.println("2. View All Notes");
            System.out.println("3. Search Notes");
            System.out.println("4. Delete Note");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Content: ");
                    String content = scanner.nextLine().trim();
                    if (title.isEmpty() && content.isEmpty()) {
                        System.out.println("Cannot save an empty note.");
                    } else {
                        manager.addNote(title.isEmpty() ? "Untitled" : title, content);
                    }
                    break;
                case "2":
                    manager.viewNotes();
                    break;
                case "3":
                    System.out.print("Enter search keyword: ");
                    String keyword = scanner.nextLine().trim();
                    manager.searchNotes(keyword);
                    break;
                case "4":
                    System.out.print("Enter note ID to delete: ");
                    String idInput = scanner.nextLine().trim();
                    try {
                        int id = Integer.parseInt(idInput);
                        manager.deleteNote(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid numeric ID.");
                    }
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1-5.");
            }
        }

        scanner.close();
    }
}