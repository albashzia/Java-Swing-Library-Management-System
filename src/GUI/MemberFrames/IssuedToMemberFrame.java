package GUI.MemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.BooksService;
import GUI.AdditionalClasses.CreateSubmitButton;
import GUI.BookFrames.DisplayIssuedBooksFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IssuedToMemberFrame implements ActionListener {
    BooksService service = new BooksService();
    JFrame itmFrame = new JFrame();
    CreateSubmitButton submitButton = new CreateSubmitButton(350,220,"Search");
    JLabel idLabel = new JLabel();
    JTextField idTextField = new JTextField();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Books Issued to Member");
    IssuedToMemberFrame(){

        idLabel.setText("Enter Member ID : ");
        idLabel.setBounds(10,80,200,100);
        idLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,20));

        idTextField.setBounds(10,150,760,30);
        idTextField.setFont(new Font("Consolas",Font.BOLD,20));
        idTextField.setForeground(Color.WHITE);
        idTextField.setBackground(Color.BLACK);
        idTextField.setCaretColor(Color.WHITE);

        itmFrame.setSize(800,600);
        itmFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        itmFrame.setLayout(null);
        itmFrame.setLocationRelativeTo(null);
        itmFrame.setTitle("Book Issued to Member");

        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        itmFrame.add(submitButton);
        itmFrame.add(idLabel);
        itmFrame.add(idTextField);
        itmFrame.add(exitButton);
        itmFrame.add(label1);
        itmFrame.add(backButton);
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
