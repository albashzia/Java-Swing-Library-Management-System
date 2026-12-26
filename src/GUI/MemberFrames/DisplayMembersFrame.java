package GUI.MemberFrames;

import Service.MembersService;
import Code.Member;
import GUI.AdditionalClasses.CreateBackButton;
import GUI.AdditionalClasses.CreateExitButton;
import GUI.AdditionalClasses.CreateLabel;

import GUI.AdditionalClasses.CreateDialogBox;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DisplayMembersFrame implements ActionListener {
    JFrame dmFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateLabel label1 = new CreateLabel("Display Members");

    MembersService service = new MembersService();

    DisplayMembersFrame(){

        JTable table = createTable(service.getMembers());
        JScrollPane scrollPane = new JScrollPane(table);

        backButton.addActionListener(this);

        JPanel body = CreateDialogBox.tablePanel(scrollPane, null);
        label1.install(dmFrame, body, backButton, exitButton);
        dmFrame.setVisible(true);
    }
    public static JTable createTable(java.util.List<Member> memberArrayList){
        String[] columns = {"Member ID", "Name", "Phone number", "Email"};

        String[][] data = new String[memberArrayList.size()][4];

        for (int i = 0; i < memberArrayList.size(); i++){
            data[i][0] = memberArrayList.get(i).getId();
            data[i][1] = memberArrayList.get(i).getName();
            data[i][2] = memberArrayList.get(i).getPhoneNumber();
            data[i][3] = memberArrayList.get(i).getEmail();
        }

        return CreateDialogBox.table(data, columns);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==backButton){
            dmFrame.dispose();
            new MembersHomeFrame();
        }
    }
}
