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

public class SearchBookByAuthorFrame implements ActionListener {
    BooksService service = new BooksService();
    JFrame sbaFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    JTextField authorTextField = new JTextField();
    CreateLabel label = new CreateLabel("Search Book By Author");
    CreateSubmitButton sb = new CreateSubmitButton("Search");

    public SearchBookByAuthorFrame(){
        sb.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = sb.form(sbaFrame,
                CreateSubmitButton.field("Author", authorTextField));
        label.install(sbaFrame, form, backButton, exitButton);
        sbaFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            sbaFrame.dispose();
            new SearchBookFrame();
            return;
        }
        if (e.getSource() == sb){
            try {
                CreateDialogBox.showResults(DisplayBookFrame.createTable(service.searchBookByAuthor(authorTextField.getText())));
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
