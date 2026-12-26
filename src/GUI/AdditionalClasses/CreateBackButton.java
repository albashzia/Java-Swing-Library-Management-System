package GUI.AdditionalClasses;

import javax.swing.*;
import java.awt.*;

public class CreateBackButton extends JButton {
    public CreateBackButton(){
        super("Back");
        CreateFrameButton.style(this, Color.WHITE, CreateLabel.INK);
        setBounds(50,470,100,50);
    }
}
