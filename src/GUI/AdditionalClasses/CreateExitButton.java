package GUI.AdditionalClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateExitButton extends JButton implements ActionListener {
    public CreateExitButton(){
        super("Exit");
        CreateFrameButton.style(this, Color.WHITE, new Color(151, 57, 46));
        setBounds(650,470,100,50);
        this.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==this){
            System.exit(0);
        }
    }
}
