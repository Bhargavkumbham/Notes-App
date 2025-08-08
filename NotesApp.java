import java.io.*;
import java.util.Scanner;

public class NotesApp {
    private static final String NOTES_DIR = "notes";
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        File dir = new File(NOTES_DIR);
        if (!dir.exists()) {
            dir.mkdir();
        }
        
        while (true) {
            System.out.println("\n=== Notes App ===");
            System.out.println("1. Create Note");
            System.out.println("2. Read Note");
            System.out.println("3. List Notes");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    createNote();
                    break;
                case 2:
                    readNote();
                    break;
                case 3:
                    listNotes();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void createNote() {
        System.out.print("Enter filename: ");
        String filename = scanner.nextLine() + ".txt";
        
        System.out.println("Enter content (type 'END' to finish):");
        StringBuilder content = new StringBuilder();
        String line;
        
        while (!(line = scanner.nextLine()).equals("END")) {
            content.append(line).append("\n");
        }
        
        try {
            FileWriter writer = new FileWriter(NOTES_DIR + "/" + filename);
            writer.write(content.toString());
            writer.close();
            System.out.println("Note saved!");
        } catch (IOException e) {
            System.out.println("Error saving note: " + e.getMessage());
        }
    }
    
    private static void readNote() {
        System.out.print("Enter filename: ");
        String filename = scanner.nextLine();
        if (!filename.endsWith(".txt")) {
            filename += ".txt";
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(NOTES_DIR + "/" + filename));
            String line;
            System.out.println("\n--- Note Content ---");
            
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading note: " + e.getMessage());
        }
    }
    
    private static void listNotes() {
        File dir = new File(NOTES_DIR);
        File[] files = dir.listFiles();
        
        if (files == null || files.length == 0) {
            System.out.println("No notes found!");
            return;
        }
        
        System.out.println("\n--- Available Notes ---");
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".txt")) {
                System.out.println(file.getName());
            }
        }
    }
}
