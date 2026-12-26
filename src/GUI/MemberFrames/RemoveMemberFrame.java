package GUI.MemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.MembersService;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RemoveMemberFrame implements ActionListener {
    MembersService service = new MembersService();
    JFrame rmFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Remove a Member");
    JTextField idTextField = new JTextField();
    CreateSubmitButton submitButton = new CreateSubmitButton("Remove");
    RemoveMemberFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(rmFrame,
                CreateSubmitButton.field("Member ID", idTextField));
        label1.install(rmFrame, form, backButton, exitButton);
        rmFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            rmFrame.dispose();
            new MembersHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                service.removeMember(idTextField.getText());
                new CreateDialogBox("Success", "Member removed.");
                idTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
