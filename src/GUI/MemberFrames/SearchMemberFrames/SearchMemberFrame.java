package GUI.MemberFrames.SearchMemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateFrameButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.MemberFrames.MembersHomeFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchMemberFrame implements ActionListener {
    JFrame smFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Search Member");

    CreateFrameButton button1 = new CreateFrameButton("Use ID");
    CreateFrameButton button2 = new CreateFrameButton("Use Name");

    public SearchMemberFrame(){
        button1.addActionListener(this);
        button2.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane menu = CreateFrameButton.menu(button1, button2);
        label1.install(smFrame, menu, backButton, exitButton);
        smFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==backButton){
            smFrame.dispose();
            new MembersHomeFrame();
        }
        if (e.getSource()==button1){
            smFrame.dispose();
            new SearchMemberByIDFrame();
        }
        if (e.getSource()==button2){
            smFrame.dispose();
            new SearchMemberByNameFrame();
        }
    }
}
