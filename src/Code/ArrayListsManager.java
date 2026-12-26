package Code;

import DataManager.BooksData;
import java.util.ArrayList;

public class ArrayListsManager {
    public static final ArrayListsManager instance = new ArrayListsManager();
    private final BooksData data = new BooksData();
    private final ArrayList<Book> bookArrayList = new ArrayList<>();
    private final ArrayList<Member> memberArrayList = new ArrayList<>();
    private final ArrayList<IssuedBook> issuedBooks = new ArrayList<>();
    private final ArrayList<StudyRoom> rooms = new ArrayList<>();

    private ArrayListsManager(){
        data.loadData(bookArrayList, memberArrayList, issuedBooks, rooms);
        if (rooms.isEmpty()){
            for (int i = 1; i <= 10; i++){
                rooms.add(new StudyRoom(String.valueOf(i), null));
            }
        }
    }

    public void saveChanges(Runnable undo){
        try {
            data.saveData(bookArrayList, memberArrayList, issuedBooks, rooms);
        } catch (IllegalStateException e){
            undo.run();
            throw e;
        }
    }

    public boolean addBook(Book book){
        bookArrayList.add(book);
        saveChanges(() -> bookArrayList.remove(book));
        return true;
    }

    public void removeBookById(Book book){
        int index = bookArrayList.indexOf(book);
        if (bookArrayList.remove(book)){
            saveChanges(() -> bookArrayList.add(index, book));
        }
    }

    public ArrayList<Book> returnBooksArrayList(){
        return bookArrayList;
    }

    public void addMember(Member member){
        memberArrayList.add(member);
        saveChanges(() -> memberArrayList.remove(member));
    }

    public ArrayList<Member> returnMembersArrayList(){
        return memberArrayList;
    }

    public ArrayList<IssuedBook> returnIssuedBooks(){
        return issuedBooks;
    }

    public ArrayList<StudyRoom> returnRooms(){
        return rooms;
    }
}
