package GUI.BookFrames.SearchBookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.BooksService;
import GUI.BookFrames.DisplayBookFrame;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchBookByTitleFrame implements ActionListener {
    BooksService service = new BooksService();
    JFrame sbtFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label = new CreateLabel("Search Book By Title");
    JTextField titleTextField = new JTextField();
    CreateSubmitButton sb = new CreateSubmitButton("Search");

    public SearchBookByTitleFrame(){
        sb.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = sb.form(sbtFrame,
                CreateSubmitButton.field("Book title", titleTextField));
        label.install(sbtFrame, form, backButton, exitButton);
        sbtFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            sbtFrame.dispose();
            new SearchBookFrame();
            return;
        }
        if (e.getSource() == sb){
            try {
                CreateDialogBox.showResults(DisplayBookFrame.createTable(service.searchBookByTitle(titleTextField.getText())));
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
