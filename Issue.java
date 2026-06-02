package model;

import exception.InvalidBookException;
import java.io.Serializable;
import java.time.LocalDate;

public class Issue implements Serializable {
  private static final long serialVersionUID = 1L;

  private int bookId;
  private int memberId;
  private Boolean returned;
  private LocalDate returnDate;
  private LocalDate issueDate;
  private LocalDate dueDate;

  public Issue(int bookId, int memberId) throws InvalidBookException {
    if (bookId <= 0 || memberId <= 0) {
      throw new InvalidBookException("Invalid Book or Member ID.");
    }

    this.bookId = bookId;
    this.memberId = memberId;
    this.issueDate = LocalDate.now();
    dueDate = issueDate.plusDays(7);
    this.returned = false;
  }

  public void markReturned() {
    this.returned = true;
    this.returnDate = LocalDate.now();
  }

  public int getBookId() {
    return bookId;
  }

  public int getMemberId() {
    return memberId;
  }

  public LocalDate getIssueDate() {
    return issueDate;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public boolean isReturned() {
    return returned;
  }

  public LocalDate getReturnDate() {
    return returnDate;
  }

  @Override
  public String toString() {
    return "Book ID: " + bookId + " | Member ID: " + memberId + " | Issue Date: " + issueDate + " | Due Date: "
        + dueDate + " | Returned: " +  returned + " | Return Date: " + returnDate;
  }
}