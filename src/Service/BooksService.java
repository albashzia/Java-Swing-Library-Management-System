package Service;

import Code.ArrayListsManager;
import Code.Book;
import Code.IssuedBook;

import Code.Member;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

public class BooksService {
    private final ArrayListsManager manager = ArrayListsManager.instance;
    private final ArrayList<Book> bookArrayList = manager.returnBooksArrayList();

    public ArrayList<Book> getBooks(){
        return new ArrayList<>(bookArrayList);
    }

    public ArrayList<Book> getAvailableBooks(){
        ArrayList<Book> available = getBooks();
        available.removeIf(book -> book.getQuantity() <= 0);
        return available;
    }

    public boolean addBook(String id,String name,String author,int quantity){
        if (searchBookById(id) != null){
            throw new IllegalArgumentException("Book ID already exists.");
        }
        if (name.trim().isEmpty() || author.trim().isEmpty()){
            throw new IllegalArgumentException("Enter the book title and author.");
        }
        if (quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        return manager.addBook(new Book(id.trim(), name.trim(), author.trim(), quantity));
    }

    public void removeBook(String id){
        Book book = requireBook(id);
        for (IssuedBook loan : manager.returnIssuedBooks()){
            if (loan.getBook() == book){
                throw new IllegalArgumentException("Return all issued copies first.");
            }
        }
        manager.removeBookById(book);
    }

    public Book searchBookById(String id){
        if (id.trim().isEmpty()){
            throw new IllegalArgumentException("Enter a book ID.");
        }
        for (Book book : bookArrayList){
            if (book.getId().equalsIgnoreCase(id.trim())){
                return book;
            }
        }
        return null;
    }

    public Book requireBook(String id){
        Book book = searchBookById(id);
        if (book == null){
            throw new IllegalArgumentException("Book not found.");
        }
        return book;
    }

    public ArrayList<Book> searchBookByTitle(String title){
        return searchBooks(title, true);
    }

    public ArrayList<Book> searchBookByAuthor(String author){
        return searchBooks(author, false);
    }

    private ArrayList<Book> searchBooks(String text, boolean byTitle){
        String query = text.trim().toLowerCase(Locale.ROOT);
        if (query.isEmpty()){
            throw new IllegalArgumentException("Enter a search term.");
        }
        ArrayList<Book> matches = new ArrayList<>();
        for (Book book : bookArrayList){
            String value = byTitle ? book.getBookTitle() : book.getBookAuthor();
            if (value.toLowerCase(Locale.ROOT).contains(query)){
                matches.add(book);
            }
        }
        return matches;
    }

    private final MembersService members = new MembersService();
    private final ArrayList<IssuedBook> loans = manager.returnIssuedBooks();

    public ArrayList<IssuedBook> getIssuedBooks(){
        return loans;
    }

    public ArrayList<IssuedBook> issuedToMember(String id){
        Member member = members.requireMember(id);
        ArrayList<IssuedBook> matches = new ArrayList<>();
        for (IssuedBook loan : loans){
            if (loan.getMember() == member){
                matches.add(loan);
            }
        }
        return matches;
    }

    private IssuedBook findLoan(Book book, Member member){
        for (IssuedBook loan : loans){
            if (loan.getBook() == book && loan.getMember() == member){
                return loan;
            }
        }
        return null;
    }

    public void issueBook(String bookId, String memberId){
        Book book = requireBook(bookId);
        Member member = members.requireMember(memberId);
        if (findLoan(book, member) != null){
            throw new IllegalArgumentException("Member already has this book.");
        }
        book.issueCopy();
        IssuedBook loan = new IssuedBook(book, member, LocalDate.now().toString());
        loans.add(loan);
        manager.saveChanges(() -> {
            loans.remove(loan);
            book.returnCopy();
        });
    }

    public void returnBook(String bookId, String memberId){
        Book book = requireBook(bookId);
        Member member = members.requireMember(memberId);
        IssuedBook loan = findLoan(book, member);
        if (loan == null){
            throw new IllegalArgumentException("This book is not issued to that member.");
        }
        int index = loans.indexOf(loan);
        loans.remove(index);
        book.returnCopy();
        manager.saveChanges(() -> {
            loans.add(index, loan);
            book.issueCopy();
        });
    }
}
