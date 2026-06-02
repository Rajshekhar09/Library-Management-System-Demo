package model;

import exception.InvalidBookException;
import java.io.Serializable;

public class Book implements Serializable {
  private static final long serialVersionUID = 1L;

  private int id;
  private String name;
  private String author;
  private int quantity;
  private int availableQuantity;

  public Book(int id, String name, String author, int quantity) throws InvalidBookException {

    if (id <= 0)
      throw new InvalidBookException("Book ID must be positive");

    if (name == null || name.isEmpty())
      throw new InvalidBookException("Book name cannot be empty");

    if (quantity < 0)
      throw new InvalidBookException("Quantity cannot be negative");
    this.id = id;
    this.name = name;
    this.author = author;
    this.quantity = quantity;
    this.availableQuantity = quantity;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getAuthor() {
    return author;
  }

  public int getQuantity() {
    return quantity;
  }

  public int getAvailableQuantity(){
    return availableQuantity;
  }

  public void setQuantity(String name) throws InvalidBookException {
    if (name == null || name.isEmpty())
      throw new InvalidBookException("Book name cannot be empty");

    this.name = name;
  }

  public void setAuthor(String author) throws InvalidBookException {
    if (author == null || author.isEmpty())
      throw new InvalidBookException("Author name cannot be empty");

    this.author = author;
  }

  public void setQuantity(int quantity) throws InvalidBookException {
    if (quantity < 0)
      throw new InvalidBookException("Quantity cannot be negative");

    this.quantity = quantity;
  }

  public void setAvailableQuantity(int availableQuantity) throws InvalidBookException {
    if (availableQuantity < 0)
      throw new InvalidBookException("Available quantity cannot be negative");

    this.availableQuantity = availableQuantity;
  }

  @Override
  public String toString() {
    return id + " | " + name + " | " + author + " | Qty: " + quantity;
  }
}


// we can replace toString() to System.out.println(books); but it will give so type of garbage value.