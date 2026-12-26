package GUI.BookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.BooksService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReturnBookFrame implements ActionListener {

    BooksService service = new BooksService();
    JFrame rbFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    JLabel idLabel = new JLabel();
    JLabel memberIdLabel = new JLabel();
    JTextField idTextField = new JTextField();
    JTextField memberIdTextField = new JTextField();
    CreateLabel label1 = new CreateLabel("Return a Book");
    CreateSubmitButton sb = new CreateSubmitButton(350,290,"Return");

    ReturnBookFrame(){

        rbFrame.setSize(800,600);
        rbFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        rbFrame.setLayout(null);
        rbFrame.setLocationRelativeTo(null);
        rbFrame.setTitle("Return Book");

        idLabel.setText("Enter book id : ");
        idLabel.setBounds(10,80,200,100);
        idLabel.setFont(new Font("Comic Sans",Font.PLAIN,25));

        idTextField.setBounds(10,150,760,30);
        idTextField.setFont(new Font("Comic",Font.BOLD,20));
        idTextField.setForeground(Color.WHITE);
        idTextField.setBackground(Color.BLACK);
        idTextField.setCaretColor(Color.WHITE);

        memberIdLabel.setText("Enter member id : ");
        memberIdLabel.setBounds(10,150,300,100);
        memberIdLabel.setFont(new Font("Comic Sans",Font.PLAIN,25));

        memberIdTextField.setBounds(10,220,760,30);
        memberIdTextField.setFont(new Font("Comic",Font.BOLD,20));
        memberIdTextField.setForeground(Color.WHITE);
        memberIdTextField.setBackground(Color.BLACK);
        memberIdTextField.setCaretColor(Color.WHITE);

        sb.addActionListener(this);
        backButton.addActionListener(this);

        rbFrame.add(sb);
        rbFrame.add(idLabel);
        rbFrame.add(idTextField);
        rbFrame.add(memberIdLabel);
        rbFrame.add(memberIdTextField);
        rbFrame.add(exitButton);
        rbFrame.add(label1);
        rbFrame.add(backButton);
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
