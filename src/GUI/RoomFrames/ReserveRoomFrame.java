package GUI.RoomFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.RoomsService;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReserveRoomFrame implements ActionListener {

    RoomsService service = new RoomsService();
    JFrame rrFrame = new JFrame();

    CreateLabel label1 = new CreateLabel("Reserve a Room");

    JTextField memberIdTextField = new JTextField();
    JTextField roomNumberTextField = new JTextField();

    CreateSubmitButton submitButton = new CreateSubmitButton("Reserve");
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();

    public ReserveRoomFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(rrFrame,
                CreateSubmitButton.field("Member ID", memberIdTextField),
                CreateSubmitButton.field("Room number", roomNumberTextField));
        label1.install(rrFrame, form, backButton, exitButton);
        rrFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            rrFrame.dispose();
            new RoomsHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                service.reserveRoom(roomNumberTextField.getText(), memberIdTextField.getText());
                new CreateDialogBox("Success", "Room reserved.");
                roomNumberTextField.setText("");
                memberIdTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
