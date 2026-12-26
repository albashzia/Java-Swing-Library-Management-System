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

public class CancelReservationFrame implements ActionListener {
    RoomsService service = new RoomsService();
    JFrame crFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateLabel label1 = new CreateLabel("Cancel Reservation");
    CreateExitButton exitButton = new CreateExitButton();
    JTextField roomNumberTextField = new JTextField();
    CreateSubmitButton submitButton = new CreateSubmitButton("Cancel");

    public CancelReservationFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(crFrame,
                CreateSubmitButton.field("Room number", roomNumberTextField));
        label1.install(crFrame, form, backButton, exitButton);
        crFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            crFrame.dispose();
            new RoomsHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                service.cancelReservation(roomNumberTextField.getText());
                new CreateDialogBox("Success", "Reservation cancelled.");
                roomNumberTextField.setText("");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
