package GUI.MemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.BooksService;
import GUI.AdditionalClasses.CreateSubmitButton;
import GUI.BookFrames.DisplayIssuedBooksFrame;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IssuedToMemberFrame implements ActionListener {
    BooksService service = new BooksService();
    JFrame itmFrame = new JFrame();
    CreateSubmitButton submitButton = new CreateSubmitButton("Search");
    JTextField idTextField = new JTextField();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Books Issued to Member");
    IssuedToMemberFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(itmFrame,
                CreateSubmitButton.field("Member ID", idTextField));
        label1.install(itmFrame, form, backButton, exitButton);
        itmFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            itmFrame.dispose();
            new MembersHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                CreateDialogBox.showResults(DisplayIssuedBooksFrame.createTable(service.issuedToMember(idTextField.getText())));
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
