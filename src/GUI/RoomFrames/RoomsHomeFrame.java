package GUI.RoomFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateFrameButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.HomeFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RoomsHomeFrame implements ActionListener {
    
    JFrame srhFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Study Room Management");
    CreateFrameButton button1 = new CreateFrameButton("Show Rooms");
    CreateFrameButton button2 = new CreateFrameButton("Reserve Study Room");
    CreateFrameButton button3 = new CreateFrameButton("Cancel Reservation");
    CreateFrameButton button4 = new CreateFrameButton("Check Status");

    public RoomsHomeFrame(){
        backButton.addActionListener(this);
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        button4.addActionListener(this);

        JScrollPane menu = CreateFrameButton.menu(button1, button2, button3, button4);
        label1.install(srhFrame, menu, backButton, exitButton);
        srhFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==backButton){
            srhFrame.dispose();
            new HomeFrame();
        }
        if (e.getSource()==button1){
            srhFrame.dispose();
            new ShowRoomsFrame();
        }
        if (e.getSource()==button2){
            srhFrame.dispose();
            new ReserveRoomFrame();
        }
        if (e.getSource()==button3){
            srhFrame.dispose();
            new CancelReservationFrame();
        }
        if (e.getSource()==button4){
            srhFrame.dispose();
            new CheckRoomStatusFrame();
        }
    }
}
