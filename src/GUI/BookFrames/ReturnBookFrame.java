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

public class ReturnBookFrame implements ActionListener {

    BooksService service = new BooksService();
    JFrame rbFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    JTextField idTextField = new JTextField();
    JTextField memberIdTextField = new JTextField();
    CreateLabel label1 = new CreateLabel("Return a Book");
    CreateSubmitButton sb = new CreateSubmitButton("Return");

    ReturnBookFrame(){
        sb.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = sb.form(rbFrame,
                CreateSubmitButton.field("Book ID", idTextField),
                CreateSubmitButton.field("Member ID", memberIdTextField));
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
        if (e.getSource() == sb){
            try {
                service.returnBook(idTextField.getText(), memberIdTextField.getText());
                new CreateDialogBox("Success", "Book returned.");
                idTextField.setText("");
                memberIdTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
