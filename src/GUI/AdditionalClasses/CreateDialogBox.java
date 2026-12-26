package GUI.AdditionalClasses;

import javax.swing.*;
import java.awt.*;

public class CreateDialogBox extends JDialog {
    public CreateDialogBox(String title, String text){
        setTitle(title);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JLabel message = new JLabel(text);
        message.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        add(message);
        JButton ok = new JButton("OK");
        ok.addActionListener(e -> dispose());
        add(ok, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(ok);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void showResults(JTable table){
        if (table.getRowCount() == 0){
            new CreateDialogBox("Results", "No matching records.");
            return;
        }
        table.setPreferredScrollableViewportSize(new Dimension(700, 200));
        JOptionPane.showMessageDialog(null, new JScrollPane(table), "Results", JOptionPane.PLAIN_MESSAGE);
    }
}
