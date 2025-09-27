import java.io.*;
import java.util.Scanner;

public class NotesApp {
    // File where all notes will be stored
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== NOTES APP =====");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Delete All Notes");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String note = sc.nextLine();
                    addNote(note);
                    break;
                case 2:
                    viewNotes();
                    break;
                case 3:
                    deleteAllNotes();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // 1. Add a note using FileWriter
    private static void addNote(String note) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) { // append = true
            fw.write(note + "\n");
            System.out.println("✅ Note added successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }

    // 2. View all notes using FileReader + BufferedReader
    private static void viewNotes() {
        try (FileReader fr = new FileReader(FILE_NAME);
             BufferedReader br = new BufferedReader(fr)) {

            String line;
            int count = 0;
            System.out.println("\n--- Your Notes ---");
            while ((line = br.readLine()) != null) {
                count++;
                System.out.println(count + ". " + line);
            }

            if (count == 0) {
                System.out.println("No notes found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("No notes file found. Add some notes first!");
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }
    }

    // 3. Delete all notes
    private static void deleteAllNotes() {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            // Opening in normal mode (append=false) clears the file
            System.out.println("🗑️ All notes have been deleted!");
        } catch (IOException e) {
            System.out.println("❌ Error deleting notes: " + e.getMessage());
        }
    }
}
