package GUI.BookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;
import Service.BooksService;

import GUI.AdditionalClasses.CreateDialogBox;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RemoveBookFrame implements ActionListener {

    JFrame rbFrame = new JFrame();

    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton(320, 300, 160, 50, "Remove Book");
    CreateLabel label1 = new CreateLabel("Remove a Book");

    BooksService service = new BooksService();

    JLabel idLabel = new JLabel();
    JTextField idTextField = new JTextField();

    RemoveBookFrame() {

        rbFrame.setSize(800, 600);
        rbFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        rbFrame.setLayout(null);
        rbFrame.setLocationRelativeTo(null);
        rbFrame.setTitle("Remove Book");

        idLabel.setText("Enter book id : ");
        idLabel.setBounds(10,150,200,100);
        idLabel.setFont(new Font("Comic Sans", Font.PLAIN, 25));

        idTextField.setBounds(10,220,760,30);
        idTextField.setFont(new Font("Comic", Font.BOLD, 20));
        idTextField.setForeground(Color.WHITE);
        idTextField.setBackground(Color.BLACK);
        idTextField.setCaretColor(Color.WHITE);

        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        rbFrame.add(label1);

        rbFrame.add(submitButton);
        rbFrame.add(exitButton);
        rbFrame.add(backButton);

        rbFrame.add(idLabel);
        rbFrame.add(idTextField);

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
