package GUI.BookFrames.SearchBookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;
import Service.BooksService;

import GUI.AdditionalClasses.CreateDialogBox;
import GUI.BookFrames.DisplayBookFrame;
import java.util.Collections;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchBookByIdFrame implements ActionListener {
    JFrame sbiFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    JTextField idTextField = new JTextField();
    CreateLabel label = new CreateLabel("Search Book by ID");
    CreateSubmitButton submitButton = new CreateSubmitButton("Search");
    BooksService service = new BooksService();

    public SearchBookByIdFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(sbiFrame,
                CreateSubmitButton.field("Book ID", idTextField));
        label.install(sbiFrame, form, backButton, exitButton);
        sbiFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            sbiFrame.dispose();
            new SearchBookFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                CreateDialogBox.showResults(DisplayBookFrame.createTable(Collections.singletonList(service.requireBook(idTextField.getText()))));
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
