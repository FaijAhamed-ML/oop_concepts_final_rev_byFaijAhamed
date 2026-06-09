package finalmodeloncourseweb.q4;
import java.util.Scanner;
import java.util.ArrayList;
public class test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Book> inventory = new ArrayList<>();

        System.out.println("--- Library Inventory System ---");
        System.out.println("Enter book details (Enter '-99' as ISBN to stop).");

        while (true) {
            System.out.print("Enter ISBN: ");
            String isbn = input.nextLine();

            if (isbn.equals("-99")) {
                break; // Exit loop when sentinel value is entered
            }

            System.out.print("Enter Title: ");
            String title = input.nextLine();

            // Instantiate a new Book and add it to inventory
            Book newBook = new Book(isbn, title);
            inventory.add(newBook);
            System.out.println("Book added.\n");
        }

        System.out.print("\nEnter the ISBN of the book you wish to remove: ");
        String removeIsbn = input.nextLine();

        boolean isFound = false;
        Book bookToRemove = null;

        // Search for the book by ISBN
        for (Book book : inventory) {
            if (book.getISBN().equals(removeIsbn)) {
                bookToRemove = book;
                isFound = true;
                break;
            }
        }

        // Remove and display appropriate message
        if (isFound) {
            inventory.remove(bookToRemove);
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("ISBN not found. No book removed.");
        }

        // d) Display the total number of books currently in inventory
        System.out.println("\nTotal number of books in inventory: " + inventory.size());

        // e) Print all remaining books by calling displayDetails()
        System.out.println("\n--- Remaining Books in Inventory ---");
        if (inventory.isEmpty()) {
            System.out.println("The inventory is currently empty.");
        } else {
            for (Book book : inventory) {
                book.displayDetails();
            }
        }

        
    }
}
