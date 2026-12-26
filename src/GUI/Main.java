package GUI;

import Code.ArrayListsManager;
import javax.swing.*;

class Main{
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            try {
                ArrayListsManager manager = ArrayListsManager.instance;
                new HomeFrame();
            } catch (ExceptionInInitializerError e){
                JOptionPane.showMessageDialog(null, e.getCause().getMessage(),
                        "Library data error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
