package DataManager;

import Code.Book;
import Code.IssuedBook;
import Code.Member;
import Code.StudyRoom;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

public class BooksData {
    private final File bookFile = new File("AllBooks.ser");

    public void saveData(ArrayList<Book> books){
        ArrayList<Member> members = new ArrayList<>();
        ArrayList<IssuedBook> loans = new ArrayList<>();
        ArrayList<StudyRoom> rooms = new ArrayList<>();
        loadData(new ArrayList<>(), members, loans, rooms);

        // Loans must reference the book objects in the replacement catalog.
        for (int i = 0; i < loans.size(); i++){
            IssuedBook loan = loans.get(i);
            Book match = null;
            for (Book book : books){
                if (book.getId().equalsIgnoreCase(loan.getBook().getId())){
                    match = book;
                    break;
                }
            }
            if (match == null){
                throw new IllegalArgumentException("Return all issued copies before removing a book.");
            }
            loans.set(i, new IssuedBook(match, loan.getMember(), loan.getIssueDate()));
        }
        saveData(books, members, loans, rooms);
    }

    public void saveData(ArrayList<Book> books, ArrayList<Member> members,
                         ArrayList<IssuedBook> loans, ArrayList<StudyRoom> rooms){
        File temp = new File("AllBooks.ser.tmp");
        try {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(temp))){
                out.writeObject(books);
                out.write(1);
                out.writeObject(members);
                out.writeObject(loans);
                out.writeObject(rooms);
            }
            Files.move(temp.toPath(), bookFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e){
            throw new IllegalStateException("Could not save AllBooks.ser. Check folder permissions.", e);
        }
    }

    public void loadData(ArrayList<Book> books, ArrayList<Member> members,
                         ArrayList<IssuedBook> loans, ArrayList<StudyRoom> rooms){
        if (!bookFile.exists()){
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(bookFile))){
            readList(in, books, Book.class);
            // Older files contain only the book list.
            int version = in.read();
            if (version == -1){
                return;
            }
            if (version != 1){
                throw new IOException("Unknown library file version.");
            }
            readList(in, members, Member.class);
            readList(in, loans, IssuedBook.class);
            readList(in, rooms, StudyRoom.class);
        } catch (IOException | ClassNotFoundException | RuntimeException e){
            throw new IllegalStateException("Cannot read AllBooks.ser. Check the file or restore a backup.", e);
        }
    }

    private <T> void readList(ObjectInputStream in, ArrayList<T> list, Class<T> type)
            throws IOException, ClassNotFoundException {
        for (Object item : (ArrayList<?>) in.readObject()){
            if (!type.isInstance(item)){
                throw new IOException("Invalid library record.");
            }
            list.add(type.cast(item));
        }
    }
}
