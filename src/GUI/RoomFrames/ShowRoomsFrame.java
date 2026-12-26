package GUI.RoomFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import Code.StudyRoom;
import Service.RoomsService;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShowRoomsFrame implements ActionListener {
    JFrame srFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateLabel label1 = new CreateLabel("Study Rooms");
    CreateExitButton exitButton = new CreateExitButton();

    public ShowRoomsFrame(){
        srFrame.setSize(800,600);
        srFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        srFrame.setLayout(null);
        srFrame.setLocationRelativeTo(null);
        srFrame.setTitle("Study Rooms");

        ArrayList<StudyRoom> rooms = new RoomsService().getRooms();
        String[] columns = {"Room", "Status", "Member ID", "Name"};
        String[][] data = new String[rooms.size()][4];
        for (int i = 0; i < rooms.size(); i++){
            StudyRoom room = rooms.get(i);
            data[i][0] = room.getRoomNo();
            data[i][1] = room.isReserved() ? "Reserved" : "Available";
            if (room.isReserved()){
                data[i][2] = room.getReservedByMember().getId();
                data[i][3] = room.getReservedByMember().getName();
            }
        }
        JTable table = new JTable(data, columns);
        table.setDefaultEditor(Object.class, null);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50,150,700,300);
        srFrame.add(scrollPane);

        backButton.addActionListener(this);

        srFrame.add(exitButton);
        srFrame.add(label1);
        srFrame.add(backButton);
        srFrame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==backButton){
            srFrame.dispose();
            new RoomsHomeFrame();
        }
    }
}
