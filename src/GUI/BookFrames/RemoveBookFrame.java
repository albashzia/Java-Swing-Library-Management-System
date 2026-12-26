package GUI.BookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;
import Service.BooksService;

import GUI.AdditionalClasses.CreateDialogBox;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RemoveBookFrame implements ActionListener {

    JFrame rbFrame = new JFrame();

    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton("Remove Book");
    CreateLabel label1 = new CreateLabel("Remove a Book");

    BooksService service = new BooksService();

    JTextField idTextField = new JTextField();

    RemoveBookFrame() {
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(rbFrame,
                CreateSubmitButton.field("Book ID", idTextField));
        label1.install(rbFrame, form, backButton, exitButton);
        rbFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            rbFrame.dispose();
            new BooksHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                service.removeBook(idTextField.getText());
                new CreateDialogBox("Success", "Book removed.");
                idTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
