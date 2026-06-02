import java.util.Scanner;
import service.LibraryService;

public class Main {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    LibraryService library = new LibraryService();

    while (true) {

      System.out.println("\n----- LIBRARY MANAGEMENT SYSTEM -----");

      System.out.println("1. Add Book");
      System.out.println("2. Display Books");
      System.out.println("3. Search Book");
      System.out.println("4. Delete Book");

      System.out.println("5. Add Member");
      System.out.println("6. Display Members");

      System.out.println("7. Issue Book");
      System.out.println("8. Return Book");

      System.out.println("9. Exit");

      System.out.print("Enter Choice: ");
      int choice = sc.nextInt();

      switch (choice) {

        case 1:
          library.addBook();
          break;

        case 2:
          library.displayBooks();
          break;

        case 3:
          library.searchBook();
          break;

        case 4:
          library.deleteBook();
          break;

        case 5:
          library.addMember();
          break;

        case 6:
          library.displayMembers();
          break;

        case 7:
          library.issueBook();
          break;

        case 8:
          library.returnBook();
          break;

        case 9:
          System.out.println("Thank You");
          System.exit(0);

        default:
          System.out.println("Invalid Choice");
      }
    }
  }
}