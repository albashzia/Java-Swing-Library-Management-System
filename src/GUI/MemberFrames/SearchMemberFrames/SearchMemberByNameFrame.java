package GUI.MemberFrames.SearchMemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.MembersService;
import GUI.MemberFrames.DisplayMembersFrame;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchMemberByNameFrame implements ActionListener {

    MembersService service = new MembersService();
    JFrame smnFrame = new JFrame();
    CreateLabel label = new CreateLabel("Search Member by Name");
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton("Search");
    JTextField nameTextField = new JTextField();
    CreateBackButton backButton = new CreateBackButton();

    SearchMemberByNameFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(smnFrame,
                CreateSubmitButton.field("Member name", nameTextField));
        label.install(smnFrame, form, backButton, exitButton);
        smnFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            smnFrame.dispose();
            new SearchMemberFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                CreateDialogBox.showResults(DisplayMembersFrame.createTable(service.searchMemberByName(nameTextField.getText())));
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
