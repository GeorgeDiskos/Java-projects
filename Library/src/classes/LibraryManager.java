package classes;

import java.util.Scanner;

public class LibraryManager {
    private Library library;
    private Scanner scanner;

    public LibraryManager() {
        library = new Library();
        scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("Καλώς ήρθες στη Διαχείριση Βιβλιοθήκης!");
        System.out.println("1. Προσθήκη βιβλίου");
        System.out.println("2. Διαγραφή βιβλίου");
        System.out.println("3. Εμφάνιση όλων των βιβλίων");
        System.out.println("4. Έξοδος");
        System.out.print("Επιλέξτε μια επιλογή: ");
    }

    public void handleUserInput() {
        boolean running = true;
        
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Καθαρισμός της εισόδου
            
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    library.DisplayBooks();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Μη έγκυρη επιλογή. Προσπαθήστε ξανά.");
            }
        }
    }

    private void addBook() {
        System.out.print("Εισάγετε τον τίτλο του βιβλίου: ");
        String title = scanner.nextLine();
        System.out.print("Εισάγετε τον συγγραφέα του βιβλίου: ");
        String author = scanner.nextLine();
        System.out.print("Εισάγετε το ISBN του βιβλίου: ");
        String genre = scanner.nextLine();
        System.out.print("Εισάγετε αριθμό σελίδων: ");
        int  numOfPages = scanner.nextInt();

        Book book = new Book(title, author, genre, numOfPages);
        library.AddBook(book);
        System.out.println("Το βιβλίο προστέθηκε με επιτυχία!");
    }

    private void removeBook() {
        System.out.print("Εισάγετε τον τίτλο του βιβλίου προς διαγραφή: ");
        String title = scanner.nextLine();

        // Βρες το βιβλίο με τον τίτλο αυτό στη βιβλιοθήκη και διαγραφή του
        for (Book book : library.getBooks()) {
            if (book.getTitle().equals(title)) {
                library.removeBook(book);
                System.out.println("Το βιβλίο διαγράφηκε με επιτυχία!");
                return;
            }
        }
        System.out.println("Το βιβλίο δεν βρέθηκε.");
    }

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.handleUserInput();
    }
}

