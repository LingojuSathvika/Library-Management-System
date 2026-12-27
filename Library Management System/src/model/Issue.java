package model;

public class Issue {

    private int issueId;
    private int bookId;
    private int memberId;
    private String issueDate;
    private String returnDate;
    private String status;

    public Issue(int issueId, int bookId, int memberId,
                 String issueDate, String returnDate, String status) {

        this.issueId = issueId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getIssueId() {
        return issueId;
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String getStatus() {
        return status;
    }
}