package GUI.AdditionalClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class CreateSubmitButton extends JButton {
    public CreateSubmitButton(String text){
        super(text);
        CreateFrameButton.style(this, CreateLabel.TEAL, Color.WHITE);
    }

    public CreateSubmitButton(int x, int y, String text){
        this(x, y, 100, 50, text);
    }

    public CreateSubmitButton(int x, int y, int width, int height, String text){
        this(text);
        setBounds(x, y, width, height);
    }

    public static JPanel field(String text, JTextField input){
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        label.setForeground(CreateLabel.INK);
        label.setLabelFor(input);
        input.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        input.setForeground(CreateLabel.INK);
        input.setCaretColor(CreateLabel.TEAL);
        input.setSelectionColor(new Color(181, 230, 219));
        input.setSelectedTextColor(CreateLabel.INK);
        input.setPreferredSize(new Dimension(180, 40));
        input.setBorder(fieldBorder(CreateLabel.LINE));
        input.addFocusListener(new FocusAdapter(){
            public void focusGained(FocusEvent e){
                input.setBorder(fieldBorder(CreateLabel.TEAL));
                input.scrollRectToVisible(new Rectangle(input.getSize()));
            }
            public void focusLost(FocusEvent e){
                input.setBorder(fieldBorder(CreateLabel.LINE));
            }
        });
        JPanel row = new JPanel(new BorderLayout(0, 5));
        row.setOpaque(false);
        row.add(label, BorderLayout.NORTH);
        row.add(input, BorderLayout.CENTER);
        return row;
    }

    private static javax.swing.border.Border fieldBorder(Color color){
        return BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(6, 10, 6, 10));
    }

    public JScrollPane form(JFrame frame, JPanel... fields){
        frame.getRootPane().setDefaultButton(this);
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CreateLabel.LINE),
                BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        GridBagConstraints cell = new GridBagConstraints();
        cell.gridx = 0;
        cell.weightx = 1;
        cell.fill = GridBagConstraints.HORIZONTAL;
        cell.insets = new Insets(0, 0, 14, 0);
        for (JPanel field : fields){
            card.add(field, cell);
        }
        cell.insets = new Insets(4, 0, 0, 0);
        card.add(this, cell);
        card.setPreferredSize(new Dimension(580, card.getPreferredSize().height));
        card.setMaximumSize(new Dimension(580, card.getPreferredSize().height));

        JPanel body = new JPanel(){
            @Override
            public Dimension getPreferredSize(){
                // Let the card shrink to the viewport while retaining its full height.
                return new Dimension(0, card.getPreferredSize().height + 32);
            }
        };
        body.setLayout(new BoxLayout(body, BoxLayout.X_AXIS));
        body.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        body.setBackground(CreateLabel.PAPER);
        body.add(Box.createHorizontalGlue());
        body.add(card);
        body.add(Box.createHorizontalGlue());
        return CreateLabel.scroll(body);
    }
}
