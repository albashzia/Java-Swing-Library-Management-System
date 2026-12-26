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

public class RegisterMemberFrame implements ActionListener {
    MembersService service = new MembersService();
    JFrame rmFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Register a Member");
    CreateSubmitButton submitButton = new CreateSubmitButton("Register");

    JTextField idTextField = new JTextField();
    JTextField nameTextField = new JTextField();
    JTextField phoneTextField = new JTextField();
    JTextField emailTextField = new JTextField();

    RegisterMemberFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(rmFrame,
                CreateSubmitButton.field("Member ID", idTextField),
                CreateSubmitButton.field("Member name", nameTextField),
                CreateSubmitButton.field("Phone number", phoneTextField),
                CreateSubmitButton.field("Email address", emailTextField));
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
                service.registerMember(idTextField.getText(), nameTextField.getText(), phoneTextField.getText(), emailTextField.getText());
                new CreateDialogBox("Success", "Member registered.");
                idTextField.setText("");
                nameTextField.setText("");
                phoneTextField.setText("");
                emailTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
