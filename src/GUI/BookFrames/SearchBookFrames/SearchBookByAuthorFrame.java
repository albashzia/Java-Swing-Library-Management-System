package GUI.BookFrames.SearchBookFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.BooksService;
import GUI.BookFrames.DisplayBookFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchBookByAuthorFrame implements ActionListener {
    BooksService service = new BooksService();
    JFrame sbaFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    JLabel authorLabel = new JLabel();
    JTextField authorTextField = new JTextField();
    CreateLabel label = new CreateLabel("Search Book By Author");
    CreateSubmitButton sb = new CreateSubmitButton(400,280,"Search");

    public SearchBookByAuthorFrame(){

        sbaFrame.setSize(800,600);
        sbaFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sbaFrame.setLayout(null);
        sbaFrame.setLocationRelativeTo(null);
        sbaFrame.setTitle("Search Book By Author");

        authorLabel.setText("Enter author name : ");
        authorLabel.setBounds(10,150,300,100);
        authorLabel.setFont(new Font("Comic Sans",Font.PLAIN,25));

        authorTextField.setBounds(10,220,760,30);
        authorTextField.setFont(new Font("Comic",Font.BOLD,20));
        authorTextField.setForeground(Color.WHITE);
        authorTextField.setBackground(Color.BLACK);
        authorTextField.setCaretColor(Color.WHITE);

        sb.addActionListener(this);
        backButton.addActionListener(this);

        sbaFrame.add(sb);
        sbaFrame.add(authorTextField);
        sbaFrame.add(authorLabel);
        sbaFrame.add(exitButton);
        sbaFrame.add(backButton);
        sbaFrame.add(label);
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
