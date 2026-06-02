package model;

import exception.InvalidBookException;
import java.io.Serializable;

public class Member implements Serializable {
    private static final long serialVersionUID= 1L;


  private int id;
  private String name;
  private String email;

  public Member(int id, String name, String email) throws InvalidBookException {
    if (id <= 0) {
      throw new InvalidBookException("Invalid Member ID.");
    }
    if (name == null || name.isEmpty()) {
      throw new InvalidBookException("Member name cannot be empty.");
    }
    this.id = id;
    this.name = name;
    this.email = email;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  @Override
  public String toString() {
    return id + " | " + name;
  }
}