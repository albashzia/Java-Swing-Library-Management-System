package GUI.RoomFrames;

import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import Code.StudyRoom;
import Service.RoomsService;
import java.util.ArrayList;
import GUI.AdditionalClasses.CreateDialogBox;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShowRoomsFrame implements ActionListener {
    JFrame srFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateLabel label1 = new CreateLabel("Study Rooms");
    CreateExitButton exitButton = new CreateExitButton();

    public ShowRoomsFrame(){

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
        JTable table = CreateDialogBox.table(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);

        backButton.addActionListener(this);

        JPanel body = CreateDialogBox.tablePanel(scrollPane, null);
        label1.install(srFrame, body, backButton, exitButton);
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
