package GUI.BookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.BooksService;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IssueBookFrame implements ActionListener {

    BooksService service = new BooksService();
    JFrame ibFrame = new JFrame();

    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton("Issue");
    CreateLabel label1 = new CreateLabel("Issue a Book");

    JTextField idTextField = new JTextField();
    JTextField memberIdTextField = new JTextField();

    IssueBookFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(ibFrame,
                CreateSubmitButton.field("Book ID", idTextField),
                CreateSubmitButton.field("Member ID", memberIdTextField));
        label1.install(ibFrame, form, backButton, exitButton);
        ibFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            ibFrame.dispose();
            new BooksHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                service.issueBook(idTextField.getText(), memberIdTextField.getText());
                new CreateDialogBox("Success", "Book issued.");
                idTextField.setText("");
                memberIdTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
