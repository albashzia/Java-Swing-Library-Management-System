package GUI.AdditionalClasses;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class CreateDialogBox extends JDialog {
    private static Window visibleOwner(){
        Window active = KeyboardFocusManager.getCurrentKeyboardFocusManager().getActiveWindow();
        if (active != null && active.isShowing()){
            return active;
        }
        for (Frame frame : Frame.getFrames()){
            if (frame.isShowing()){
                return frame;
            }
        }
        return null;
    }

    public CreateDialogBox(String title, String text){
        this(title, new JLabel(text));
    }

    private CreateDialogBox(String title, JComponent content){
        super(visibleOwner(),
                title, ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel body = new JPanel(new BorderLayout(0, 16));
        body.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        body.setBackground(CreateLabel.PAPER);
        content.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        content.setForeground(CreateLabel.INK);
        body.add(content, BorderLayout.CENTER);
        JButton ok = new CreateSubmitButton("OK");
        ok.addActionListener(e -> dispose());
        body.add(ok, BorderLayout.SOUTH);
        setContentPane(body);
        getRootPane().setDefaultButton(ok);
        pack();
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    public static void showResults(JTable table){
        if (table.getRowCount() == 0){
            new CreateDialogBox("Results", "No matching records.");
            return;
        }
        Window owner = visibleOwner();
        int width = owner == null ? 700 : Math.min(760, owner.getWidth() - 70);
        table.setPreferredScrollableViewportSize(new Dimension(width, Math.min(230, table.getRowCount() * 36)));
        new CreateDialogBox("Results", new JScrollPane(table));
    }

    public static JPanel tablePanel(JScrollPane scroll, JCheckBox filter){
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(CreateLabel.PAPER);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 22, 4, 22));
        if (filter != null){
            filter.setOpaque(false);
            filter.setForeground(CreateLabel.TEAL);
            filter.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            panel.add(filter, BorderLayout.NORTH);
        }
        scroll.setBorder(BorderFactory.createLineBorder(CreateLabel.LINE));
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    public static JTable table(String[][] data, String[] columns){
        JTable table = new JTable(data, columns){
            @Override
            public boolean getScrollableTracksViewportWidth(){
                return getParent() != null && getParent().getWidth() >= getMinimumSize().width;
            }
        };
        table.setDefaultEditor(Object.class, null);
        table.setRowHeight(36);
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        table.setForeground(CreateLabel.INK);
        table.setSelectionBackground(new Color(210, 237, 231));
        table.setSelectionForeground(CreateLabel.INK);
        table.setGridColor(CreateLabel.LINE);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(12, 1));
        table.setFillsViewportHeight(true);
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        header.setPreferredSize(new Dimension(0, 40));
        header.setBackground(CreateLabel.TEAL);
        header.setForeground(Color.WHITE);
        for (int i = 0; i < columns.length; i++){
            int width = Math.max(120, header.getFontMetrics(header.getFont()).stringWidth(columns[i]) + 30);
            table.getColumnModel().getColumn(i).setMinWidth(width);
        }
        return table;
    }
}
