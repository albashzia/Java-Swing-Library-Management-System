package GUI.RoomFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.RoomsService;
import Code.StudyRoom;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CheckRoomStatusFrame implements ActionListener {
    RoomsService service = new RoomsService();
    JFrame crsFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateLabel label1 = new CreateLabel("Check Room Status");
    JTextField roomNumberTextField = new JTextField();
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton("Check");

    public CheckRoomStatusFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(crsFrame,
                CreateSubmitButton.field("Room number", roomNumberTextField));
        label1.install(crsFrame, form, backButton, exitButton);
        crsFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            crsFrame.dispose();
            new RoomsHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                StudyRoom room = service.checkRoomStatus(roomNumberTextField.getText());
                String status = room.isReserved() ? "Reserved by " + room.getReservedByMember().getId() : "Available";
                new CreateDialogBox("Room " + room.getRoomNo(), status);
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
