package GUI.BookFrames;

import Service.BooksService;
import Code.Book;
import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import GUI.AdditionalClasses.CreateDialogBox;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DisplayBookFrame implements ActionListener {

    JFrame dbFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Display Books");

    BooksService service = new BooksService();

    DisplayBookFrame(){

        JCheckBox availableOnly = new JCheckBox("Available books only", true);
        JScrollPane scrollPane = new JScrollPane(createTable(service.getAvailableBooks()));
        availableOnly.addActionListener(e -> {
            scrollPane.setViewportView(createTable(availableOnly.isSelected() ? service.getAvailableBooks() : service.getBooks()));
        });

        backButton.addActionListener(this);

        JPanel body = CreateDialogBox.tablePanel(scrollPane, availableOnly);
        label1.install(dbFrame, body, backButton, exitButton);
        dbFrame.setVisible(true);
    }

    public static JTable createTable(java.util.List<Book> books){
        String[] columns = {"Book ID", "Title", "Author", "Available"};

        String[][] data = new String[books.size()][4];
        for (int i = 0; i < books.size();i++){
            data[i][0] = books.get(i).getId();
            data[i][1] = books.get(i).getBookTitle();
            data[i][2] = books.get(i).getBookAuthor();
            data[i][3] = Integer.toString((books.get(i).getQuantity()));
        }

        return CreateDialogBox.table(data, columns);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        dbFrame.dispose();
        new BooksHomeFrame();
    }
}
