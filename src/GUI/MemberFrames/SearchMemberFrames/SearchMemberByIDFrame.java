package GUI.MemberFrames.SearchMemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.MembersService;
import GUI.MemberFrames.DisplayMembersFrame;
import java.util.Collections;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchMemberByIDFrame implements ActionListener {

    MembersService service = new MembersService();
    JFrame smiFrame = new JFrame();
    CreateLabel label = new CreateLabel("Search Member by ID");
    CreateExitButton exitButton = new CreateExitButton();
    CreateBackButton backButton = new CreateBackButton();
    CreateSubmitButton submitButton = new CreateSubmitButton(280,270,"Search");
    JLabel idLabel = new JLabel();
    JTextField idTextField = new JTextField();

    SearchMemberByIDFrame(){
        smiFrame.setSize(800,600);
        smiFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        smiFrame.setLayout(null);
        smiFrame.setLocationRelativeTo(null);
        smiFrame.setTitle("Search Members by ID");

        idLabel.setText("Enter Member ID : ");
        idLabel.setBounds(10,150,200,100);
        idLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,20));

        idTextField.setBounds(10,220,760,30);
        idTextField.setFont(new Font("Consolas",Font.BOLD,20));
        idTextField.setForeground(Color.WHITE);
        idTextField.setBackground(Color.BLACK);
        idTextField.setCaretColor(Color.WHITE);

        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        smiFrame.add(submitButton);
        smiFrame.add(idTextField);
        smiFrame.add(idLabel);
        smiFrame.add(backButton);
        smiFrame.add(exitButton);
        smiFrame.add(label);
        smiFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            smiFrame.dispose();
            new SearchMemberFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                CreateDialogBox.showResults(DisplayMembersFrame.createTable(Collections.singletonList(service.requireMember(idTextField.getText()))));
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
