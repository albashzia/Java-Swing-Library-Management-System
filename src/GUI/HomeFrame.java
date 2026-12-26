package GUI;

import GUI.AdditionalClasses.CreateFrameButton;
import GUI.AdditionalClasses.CreateLabel;
import GUI.AdditionalClasses.CreateSubmitButton;
import GUI.BookFrames.BooksHomeFrame;
import GUI.MemberFrames.MembersHomeFrame;
import GUI.RoomFrames.RoomsHomeFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomeFrame implements ActionListener {

    JFrame homeFrame = new JFrame();
    CreateFrameButton button1 = new CreateFrameButton("Books Management");
    CreateFrameButton button2 = new CreateFrameButton("Member Management");
    CreateFrameButton button3 = new CreateFrameButton("Room Management");

    CreateLabel label = new CreateLabel("Library Management System");

    JButton exitButton = new CreateSubmitButton("Exit");

    public HomeFrame(){
        button1.addActionListener(this);
        button2.addActionListener(this);
        button3.addActionListener(this);
        exitButton.addActionListener(this);

        decorate(button1, new Color(9, 107, 103));
        decorate(button2, new Color(178, 74, 51));
        decorate(button3, new Color(156, 98, 14));

        JScrollPane menu = CreateFrameButton.menu(button1, button2, button3);
        label.install(homeFrame, menu, null, exitButton);
        homeFrame.setVisible(true);
    }

    private void decorate(CreateFrameButton button, Color color){
        BufferedImage icon = new BufferedImage(60, 60, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = icon.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 26));
        g.fillOval(0, 0, 60, 60);
        g.setColor(color);
        g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        if (button == button1){
            // Open book
            g.drawPolygon(new int[]{13, 30, 47, 47, 30, 13}, new int[]{18, 22, 18, 39, 43, 39}, 6);
            g.drawLine(30, 22, 30, 43);
        } else if (button == button2){
            // Member portrait
            g.drawOval(23, 14, 14, 14);
            g.drawArc(16, 33, 28, 22, 0, 180);
        } else {
            // Study desk and lamp
            g.drawLine(13, 33, 47, 33);
            g.drawLine(17, 33, 17, 44);
            g.drawLine(43, 33, 43, 44);
            g.drawLine(21, 32, 21, 25);
            g.drawPolygon(new int[]{14, 18, 24, 28}, new int[]{25, 16, 16, 25}, 4);
            g.drawRect(33, 27, 11, 5);
        }
        g.dispose();
        button.setIcon(new ImageIcon(icon));
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setIconTextGap(16);
        button.setPreferredSize(new Dimension(222, 166));
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==button1){
            homeFrame.dispose();
            new BooksHomeFrame();
        }
        if(e.getSource()==button2){
            homeFrame.dispose();
            new MembersHomeFrame();
        }
        if (e.getSource()==button3){
            homeFrame.dispose();
            new RoomsHomeFrame();
        }
        if (e.getSource()==exitButton){
            homeFrame.dispose();
        }
    }
}
