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
        saveData(books, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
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
