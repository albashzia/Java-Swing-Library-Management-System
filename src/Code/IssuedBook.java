package Code;

import java.io.Serializable;

public class IssuedBook implements Serializable {
    private Book book;
    private Member member;
    private String issueDate;

    IssuedBook(){
        this.book = null;
        this.member = null;
        this.issueDate = null;
    }

    public IssuedBook(Book book, Member member, String issueDate){
        this.book = book;
        this.member = member;
        this.issueDate = issueDate;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public String getIssueDate() {
        return issueDate;
    }
}
