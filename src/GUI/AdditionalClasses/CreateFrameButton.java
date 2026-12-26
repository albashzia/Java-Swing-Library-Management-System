package GUI.AdditionalClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class CreateFrameButton extends JButton {
    public CreateFrameButton(String text,int x, int y){
        this(text);
        setBounds(x, y, 200, 80);
    }

    public CreateFrameButton(String text){
        super(text);
        style(this, Color.WHITE, CreateLabel.INK);
        setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        setPreferredSize(new Dimension(222, 82));
    }

    static void style(JButton button, Color background, Color foreground){
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        button.setForeground(foreground);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBackground(background);
        button.setRolloverEnabled(true);
        button.setFocusPainted(false);
        button.addFocusListener(new FocusAdapter(){
            public void focusGained(FocusEvent event){
                button.setBackground(background.equals(Color.WHITE) ? new Color(221, 242, 237) : background.darker());
                button.scrollRectToVisible(new Rectangle(button.getSize()));
            }
            public void focusLost(FocusEvent event){
                button.setBackground(background);
            }
        });
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(background.equals(Color.WHITE) ? CreateLabel.LINE : background),
                BorderFactory.createEmptyBorder(10, 18, 10, 18)));
        button.getModel().addChangeListener(e -> {
            ButtonModel model = button.getModel();
            if (model.isPressed() || model.isRollover() || button.hasFocus()){
                button.setBackground(background.equals(Color.WHITE) ? new Color(221, 242, 237) : background.darker());
            } else {
                button.setBackground(background);
            }
        });
    }

    public static JScrollPane menu(CreateFrameButton... buttons){
        JPanel grid = new JPanel(new GridLayout(0, 1, 14, 14));
        grid.setOpaque(false);
        Color[] accents = {CreateLabel.TEAL, new Color(210, 104, 75), CreateLabel.GOLD};
        for (int i = 0; i < buttons.length; i++){
            CreateFrameButton button = buttons[i];
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(4, 0, 0, 0, accents[i % accents.length]),
                    button.getBorder()));
            grid.add(button);
        }
        JPanel body = new JPanel(new GridBagLayout());
        body.setBackground(CreateLabel.PAPER);
        body.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        GridBagConstraints position = new GridBagConstraints();
        position.fill = GridBagConstraints.HORIZONTAL;
        position.weightx = 1;
        body.add(grid, position);
        JScrollPane scroll = CreateLabel.scroll(body);
        JViewport viewport = scroll.getViewport();
        viewport.addComponentListener(new ComponentAdapter(){
            @Override
            public void componentResized(ComponentEvent e){
                int maxColumns = buttons.length == 4 ? 2 : Math.min(3, buttons.length);
                int columns = Math.max(1, Math.min(maxColumns, (viewport.getWidth() - 30) / 236));
                GridLayout layout = (GridLayout) grid.getLayout();
                if (columns != layout.getColumns()){
                    layout.setColumns(columns);
                    grid.revalidate();
                    grid.repaint();
                }
            }
        });
        return scroll;
    }
}
