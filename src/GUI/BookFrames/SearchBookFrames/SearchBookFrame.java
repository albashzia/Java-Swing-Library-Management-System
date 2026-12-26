package GUI.BookFrames.SearchBookFrames;

import GUI.AdditionalClasses.CreateFrameButton;
import GUI.BookFrames.BooksHomeFrame;
import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchBookFrame implements ActionListener {

    JFrame sbFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();

    CreateFrameButton button1 = new CreateFrameButton("Use Book ID");
    CreateFrameButton button2 = new CreateFrameButton("Use Book Title");
    CreateFrameButton button3 = new CreateFrameButton("Use Author Name");
    CreateLabel label1 = new CreateLabel("Search a Book");

    public SearchBookFrame(){
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane menu = CreateFrameButton.menu(button1, button2, button3);
        label1.install(sbFrame, menu, backButton, exitButton);
        sbFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==backButton){
            sbFrame.dispose();
            new BooksHomeFrame();
        }
        if (e.getSource()==button1){
            sbFrame.dispose();
            new SearchBookByIdFrame();
        }

        if (e.getSource()==button2){
            sbFrame.dispose();
            new SearchBookByTitleFrame();
        }

        if (e.getSource()==button3){
            sbFrame.dispose();
            new SearchBookByAuthorFrame();
        }
    }
}
