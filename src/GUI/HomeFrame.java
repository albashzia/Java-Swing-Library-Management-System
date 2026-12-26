package GUI;

import GUI.AdditionalClasses.CreateFrameButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;
import GUI.BookFrames.BooksHomeFrame;
import GUI.MemberFrames.MembersHomeFrame;
import GUI.RoomFrames.RoomsHomeFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomeFrame implements ActionListener {

    JFrame homeFrame = new JFrame();
    CreateFrameButton button1 = new CreateFrameButton("Books Management");
    CreateFrameButton button2 = new CreateFrameButton("Member Management");
    CreateFrameButton button3 = new CreateFrameButton("Room Management");

    CreateLabel label = new CreateLabel("Library Management System");

    JButton exitButton = new CreateSubmitButton("Exit");

    public HomeFrame(){
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        exitButton.addActionListener(this);

        JScrollPane menu = CreateFrameButton.menu(button1, button2, button3);
        label.install(homeFrame, menu, null, exitButton);
        homeFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==button1){
            homeFrame.dispose();
            new BooksHomeFrame();
        }
        if(e.getSource()==button2){
            homeFrame.dispose();
            new MembersHomeFrame();
        }
        if (e.getSource()==button3){
            homeFrame.dispose();
            new RoomsHomeFrame();
        }
        if (e.getSource()==exitButton){
            homeFrame.dispose();
        }
    }
}
