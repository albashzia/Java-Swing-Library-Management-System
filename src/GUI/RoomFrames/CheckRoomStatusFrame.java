package GUI.RoomFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;

import GUI.AdditionalClasses.CreateDialogBox;
import Service.RoomsService;
import Code.StudyRoom;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CheckRoomStatusFrame implements ActionListener {
    RoomsService service = new RoomsService();
    JFrame crsFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateLabel label1 = new CreateLabel("Check Room Status");
    JLabel roomNumberLabel = new JLabel();
    JTextField roomNumberTextField = new JTextField();
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton(350,280,"Check");

    public CheckRoomStatusFrame(){
        crsFrame.setSize(800,600);
        crsFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        crsFrame.setLayout(null);
        crsFrame.setLocationRelativeTo(null);
        crsFrame.setTitle("Check Reservation Status");

        roomNumberLabel.setText("Enter room number to check status : ");
        roomNumberLabel.setBounds(10,150,500,100);
        roomNumberLabel.setFont(new Font("Cosmic Sans",Font.PLAIN,25));

        roomNumberTextField.setBounds(10,220,760,30);
        roomNumberTextField.setFont(new Font("Comic",Font.BOLD,20));
        roomNumberTextField.setForeground(Color.WHITE);
        roomNumberTextField.setBackground(Color.BLACK);
        roomNumberTextField.setCaretColor(Color.WHITE);

        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        crsFrame.add(submitButton);
        crsFrame.add(exitButton);
        crsFrame.add(roomNumberTextField);
        crsFrame.add(roomNumberLabel);
        crsFrame.add(label1);
        crsFrame.add(backButton);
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
