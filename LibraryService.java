package service;

import exception.BookNotFoundException;
import exception.BookUnavailableException;
import exception.DuplicateBookException;
import exception.InvalidBookException;
import java.util.*;
import model.Book;
import model.Issue;
import model.Member;

public class LibraryService {
  Scanner sc = new Scanner(System.in);

  ArrayList<Book> books;
  ArrayList<Member> members;
  ArrayList<Issue> issues;

  public LibraryService() {
    books = (ArrayList<Book>) FileUtil.loadData("books.dat");

    members = (ArrayList<Member>) FileUtil.loadData("members.dat");

    issues = (ArrayList<Issue>) FileUtil.loadData("issues.dat");
  }

  // ADD BOOK

  public void addBook() {
    try {

      System.out.print("Enter Book ID: ");
      int id = sc.nextInt();
      sc.nextLine();

      for (Book b : books) {

        if (b.getId() == id) {
          throw new DuplicateBookException("Book ID already exists.");
        }
      }

      System.out.print("Enter Book Name: ");
      String name = sc.nextLine();

      System.out.print("Enter Author: ");
      String author = sc.nextLine();

      System.out.print("Enter Quantity: ");
      int qty = sc.nextInt();

      books.add(new Book(id, name, author, qty));

      FileUtil.saveData("books.dat", books);

      System.out.println("Book Added Successfully");

    } catch (DuplicateBookException e) {
      System.out.println(e.getMessage());
    } catch (InvalidBookException e) {
      System.out.println(e.getMessage());
    } catch (InputMismatchException e) {
      System.out.println("Invalid Input.");
      sc.nextLine();
    }
  }

  // DISPLAY BOOKS

  public void displayBooks() {
    if (books.isEmpty()) {

      System.out.println("No Books Available");
      return;
    }

    for (Book b : books) {

      System.out.println(b);
    }
  }

  // FIND BOOK
  private Book findBook(int id) throws BookNotFoundException {
    for (Book b : books) {

      if (b.getId() == id) {
        return b;
      }
    }
    throw new BookNotFoundException("Book ID " + id + " not found.");
  }

  // SEARCH BOOK

  public void searchBook() {
    try {

      System.out.print("Enter Book ID: ");
      int id = sc.nextInt();

      Book book = findBook(id);

      System.out.println(book);

    } catch (BookNotFoundException e) {
      System.out.println(e.getMessage());
    }
  }

  // DELETE BOOK

  public void deleteBook() {

    System.out.print("Enter Book ID: ");
    int id = sc.nextInt();

    Iterator<Book> iterator = books.iterator();

    while (iterator.hasNext()) {

      Book b = iterator.next();

      if (b.getId() == id) {

        iterator.remove();

        FileUtil.saveData("books.dat", books);

        System.out.println("Book Deleted");

        return;
      }
    }
    System.out.println("Book Not Found");
  }

  // ADD MEMBER

  public void addMember() {
    try {

      System.out.print("Enter Member ID: ");
      int id = sc.nextInt();
      sc.nextLine();

      System.out.print("Enter Member Name: ");
      String name = sc.nextLine();

      System.out.print("Enter Member Email: ");
      String email = sc.nextLine();

      Member member = new Member(id, name, email);

      members.add(member);

      FileUtil.saveData("members.dat", members);

      System.out.println("Member Added");

    } catch (InvalidBookException e) {
      System.out.println(e.getMessage());
    } catch (InputMismatchException e) {
      System.out.println("Invalid Input.");
      sc.nextLine();
    }
  }

  // DISPLAY MEMBERS

  public void displayMembers() {

    if (members.isEmpty()) {

      System.out.println("No Members");
      return;
    }

    for (Member m : members) {

      System.out.println(m);
    }
  }

  // ISSUE BOOK

  public void issueBook() {
    try {

      System.out.print("Enter Book ID: ");
      int bookId = sc.nextInt();

      System.out.print("Enter Member ID: ");
      int memberId = sc.nextInt();

      Book book = findBook(bookId);

      if (book.getQuantity() <= 0) {

        throw new BookUnavailableException(
            "Book is currently unavailable.");
      }

      book.setQuantity(book.getQuantity() - 1);

      issues.add(new Issue(bookId, memberId));

      FileUtil.saveData("books.dat", books);

      FileUtil.saveData("issues.dat", issues);

      System.out.println("Book Issued Successfully");

    } catch (BookNotFoundException e) {
      System.out.println(e.getMessage());
    } catch (BookUnavailableException e) {
      System.out.println(e.getMessage());
    } catch (InvalidBookException e) {
      System.out.println(e.getMessage());
    }
  }

  // RETURN BOOK

  public void returnBook() {
    try {

      System.out.print("Enter Book ID: ");
      int id = sc.nextInt();

      Book book = findBook(id);

      book.setQuantity(book.getQuantity() + 1);

      FileUtil.saveData("books.dat", books);

      System.out.println("Book Returned");

    } catch (BookNotFoundException e) {
      System.out.println(e.getMessage());
    } catch (InvalidBookException e) {
      System.out.println(e.getMessage());
    }
  }

  private static class FileUtil {
    public static Object loadData(String fileName) {
      return new ArrayList<>();
    }

    public static void saveData(String fileName, Object data) {
    }
  }
}