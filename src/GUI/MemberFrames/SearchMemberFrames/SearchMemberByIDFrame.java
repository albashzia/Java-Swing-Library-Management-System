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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SearchMemberByIDFrame implements ActionListener {

    MembersService service = new MembersService();
    JFrame smiFrame = new JFrame();
    CreateLabel label = new CreateLabel("Search Member by ID");
    CreateExitButton exitButton = new CreateExitButton();
    CreateBackButton backButton = new CreateBackButton();
    CreateSubmitButton submitButton = new CreateSubmitButton("Search");
    JTextField idTextField = new JTextField();

    SearchMemberByIDFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(smiFrame,
                CreateSubmitButton.field("Member ID", idTextField));
        label.install(smiFrame, form, backButton, exitButton);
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
