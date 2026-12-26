# Java Swing Library Management System

A desktop practice project for learning Java Swing, event handling, collections and object serialization. Run `GUI.Main` to manage books, members and study rooms from one window at a time.

## Features

- Add, remove and list books. Search by ID, title or author.
- Register, remove and list members. Search by ID or name.
- Issue a copy to a registered member and return it using both IDs. View active loans and issue dates for everyone or one member.
- View rooms 1 through 10, check availability, reserve a room for a member and cancel by room number.

IDs are case-insensitive. Title, author and name searches accept partial matches. Book quantity shows available copies. A member can borrow one copy of a given book at a time. Return all copies before removing a book. Clear a member's loans and reservations before removing the member.

## Using the interface

Resize the window to switch between one, two or three menu columns. Forms scroll in short windows, and wide tables scroll horizontally to keep column headings readable. Use Tab to move between fields and Enter to submit a form.

In **Books Management** > **Display Books**, clear **Available books only** to include titles with no copies left.

## Requirements

Use a JDK 8 or newer with a graphical desktop. The application uses the Java standard library, Swing and AWT. No external dependencies or build tools are required.

## Clone

```sh
git clone https://github.com/albashzia/Java-Swing-Library-Management-System.git
cd Java-Swing-Library-Management-System
```

## Run in IntelliJ IDEA

1. Open the cloned project directory and select a JDK as the project SDK.
2. Confirm that `src` is marked as the Sources Root.
3. Open `src/GUI/Main.java` and run its `main` method. Use the project directory as the working directory.

## Run from a terminal

From the project directory, create the output directory if it does not already exist, then compile and run.

```sh
mkdir out
javac -d out -sourcepath src src/GUI/Main.java
java -cp out GUI.Main
```

The compiler follows the source dependencies from the entry point.

## Project structure

```text
src/
  Code/                 Book, Member, IssuedBook, StudyRoom and ArrayListsManager
  DataManager/          BooksData for reading and writing library records
  Service/              BooksService, MembersService and RoomsService
  GUI/
    Main.java           Application entry point
    HomeFrame.java      Main menu
    AdditionalClasses/  Shared buttons, labels and dialogs
    BookFrames/         Book and loan screens
      SearchBookFrames/
    MemberFrames/       Member and borrower screens
      SearchMemberFrames/
    RoomFrames/         Room and reservation screens
```

## Local data

All screens share the lists in `ArrayListsManager`. After each successful change, `BooksData` saves the linked records to `AllBooks.ser` in the working directory using Java serialization. The first run starts with an empty catalog, no members and ten available rooms.

Use the same working directory for each launch and run only one instance at a time. The file includes member contact details and is unencrypted. Use sample records for practice and only load trusted local files. Git ignores the data file and its temporary save file.

If the file cannot be read, startup stops to protect the saved records. Check file permissions or restore a known good backup before restarting.
