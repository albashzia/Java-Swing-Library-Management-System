package GUI.BookFrames;

import GUI.AdditionalClasses.CreateFrameButton;
import GUI.BookFrames.SearchBookFrames.SearchBookFrame;
import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.HomeFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BooksHomeFrame implements ActionListener {
    JFrame bhFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Books Management");

    CreateFrameButton button1 = new CreateFrameButton("Add Book");
    CreateFrameButton button2 = new CreateFrameButton("Remove Book");
    CreateFrameButton button3 = new CreateFrameButton("Search Book");
    CreateFrameButton button4 = new CreateFrameButton("Display Books");
    CreateFrameButton button5 = new CreateFrameButton("Issue Book");
    CreateFrameButton button6 = new CreateFrameButton("Return Book");
    CreateFrameButton button7 = new CreateFrameButton("All  Issued Books");

    public BooksHomeFrame(){
        backButton.addActionListener(this);
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        button4.addActionListener(this);
        button5.addActionListener(this);
        button6.addActionListener(this);
        button7.addActionListener(this);

        JScrollPane menu = CreateFrameButton.menu(button1, button2, button3, button4, button5, button6, button7);
        label1.install(bhFrame, menu, backButton, exitButton);
        bhFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==backButton){
            bhFrame.dispose();
            new HomeFrame();
        }
        if (e.getSource()==button1){
            bhFrame.dispose();
            new AddBookFrame();
        }
        if (e.getSource()==button2){
            bhFrame.dispose();
            new RemoveBookFrame();
        }
        if (e.getSource()==button3){
            bhFrame.dispose();
            new SearchBookFrame();
        }
        if (e.getSource()==button4){
            bhFrame.dispose();
            new DisplayBookFrame();
        }
        if (e.getSource()==button5){
            bhFrame.dispose();
            new IssueBookFrame();
        }
        if (e.getSource()==button6){
            bhFrame.dispose();
            new ReturnBookFrame();
        }
        if (e.getSource()==button7){
            bhFrame.dispose();
            new DisplayIssuedBooksFrame();
        }
    }
}
