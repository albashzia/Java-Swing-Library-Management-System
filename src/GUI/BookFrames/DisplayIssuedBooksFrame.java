package GUI.BookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import Code.IssuedBook;
import Service.BooksService;
import java.util.List;
import GUI.AdditionalClasses.CreateDialogBox;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DisplayIssuedBooksFrame implements ActionListener {

    JFrame dibFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Display Issued Books");

    DisplayIssuedBooksFrame(){

        JTable table = createTable(new BooksService().getIssuedBooks());
        JScrollPane scrollPane = new JScrollPane(table);

        backButton.addActionListener(this);

        JPanel body = CreateDialogBox.tablePanel(scrollPane, null);
        label1.install(dibFrame, body, backButton, exitButton);
        dibFrame.setVisible(true);
    }

    public static JTable createTable(List<IssuedBook> loans){
        String[] columns = {"Book ID", "Title", "Member ID", "Name", "Issue Date"};
        String[][] data = new String[loans.size()][5];
        for (int i = 0; i < loans.size(); i++){
            IssuedBook loan = loans.get(i);
            data[i][0] = loan.getBook().getId();
            data[i][1] = loan.getBook().getBookTitle();
            data[i][2] = loan.getMember().getId();
            data[i][3] = loan.getMember().getName();
            data[i][4] = loan.getIssueDate();
        }
        return CreateDialogBox.table(data, columns);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        dibFrame.dispose();
        new BooksHomeFrame();
    }
}
