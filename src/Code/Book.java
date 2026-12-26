package Code;

import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 689886772300217320L;
    private String bookId;
    private String bookTitle;
    private String bookAuthor;
    private int quantity;

    public Book(String bookId,
                String bookTitle,
                String bookAuthor,
                int quantity)
    {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.bookAuthor= bookAuthor;
        this.quantity = quantity;
    }

    public String getId(){
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public int getQuantity() {
        return quantity;
    }

    public void issueCopy(){
        if (quantity <= 0){
            throw new IllegalArgumentException("No copies available.");
        }
        quantity--;
    }

    public void returnCopy(){
        quantity++;
    }
}
