package GUI.MemberFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.MembersService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterMemberFrame implements ActionListener {
    MembersService service = new MembersService();
    JFrame rmFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Register a Member");
    CreateSubmitButton submitButton = new CreateSubmitButton(350,400,100,50,"Register");


    JLabel idLabel = new JLabel();
    JLabel nameLabel = new JLabel();
    JLabel phoneLabel = new JLabel();
    JLabel emailLabel = new JLabel();

    JTextField idTextField = new JTextField();
    JTextField nameTextField = new JTextField();
    JTextField phoneTextField = new JTextField();
    JTextField emailTextField = new JTextField();

    RegisterMemberFrame(){

        rmFrame.setSize(800,600);
        rmFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        rmFrame.setLayout(null);
        rmFrame.setLocationRelativeTo(null);
        rmFrame.setTitle("Register a Member");

        idLabel.setText("Enter Member ID : ");
        nameLabel.setText("Enter Member Name : ");
        phoneLabel.setText("Enter Phone Number : ");
        emailLabel.setText("Enter Member Email : ");

        idLabel.setBounds(10,80,200,100);
        nameLabel.setBounds(10,150,200,100);
        phoneLabel.setBounds(10,220,250,100);
        emailLabel.setBounds(10,290,200,100);

        idLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,20));
        nameLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,20));
        phoneLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,20));
        emailLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,20));

        idTextField.setBounds(10,150,760,30);
        nameTextField.setBounds(10,220,760,30);
        phoneTextField.setBounds(10,290,760,30);
        emailTextField.setBounds(10,360,760,30);

        idTextField.setFont(new Font("Consolas",Font.BOLD,20));
        idTextField.setForeground(Color.WHITE);
        idTextField.setBackground(Color.BLACK);
        idTextField.setCaretColor(Color.WHITE);

        nameTextField.setFont(new Font("Consolas",Font.BOLD,20));
        nameTextField.setForeground(Color.WHITE);
        nameTextField.setBackground(Color.BLACK);
        nameTextField.setCaretColor(Color.WHITE);

        phoneTextField.setFont(new Font("Consolas",Font.BOLD,20));
        phoneTextField.setForeground(Color.WHITE);
        phoneTextField.setBackground(Color.BLACK);
        phoneTextField.setCaretColor(Color.WHITE);

        emailTextField.setFont(new Font("Consolas",Font.BOLD,20));
        emailTextField.setForeground(Color.WHITE);
        emailTextField.setBackground(Color.BLACK);
        emailTextField.setCaretColor(Color.WHITE);

        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        rmFrame.add(submitButton);
        rmFrame.add(idTextField);
        rmFrame.add(nameTextField);
        rmFrame.add(phoneTextField);
        rmFrame.add(emailTextField);
        rmFrame.add(idLabel);
        rmFrame.add(nameLabel);
        rmFrame.add(phoneLabel);
        rmFrame.add(emailLabel);
        rmFrame.add(exitButton);
        rmFrame.add(label1);
        rmFrame.add(backButton);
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
