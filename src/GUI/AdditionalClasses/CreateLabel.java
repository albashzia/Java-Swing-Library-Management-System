package GUI.AdditionalClasses;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class CreateLabel extends JLabel {
    static final Color INK = new Color(23, 48, 65);
    static final Color TEAL = new Color(9, 107, 103);
    static final Color PAPER = new Color(245, 246, 241);
    static final Color LINE = new Color(204, 216, 214);
    static final Color GOLD = new Color(245, 188, 92);
    private static Rectangle lastBounds;
    private static boolean maximized;

    public CreateLabel(String title){
        super(title);
        setOpaque(true);
        setBackground(INK);
        setForeground(Color.WHITE);
        setFont(new Font(Font.SERIF, Font.BOLD, 30));
        setBorder(BorderFactory.createEmptyBorder(0, 26, 0, 12));
        setPreferredSize(new Dimension(360, 92));
    }

    @Override
    public void setBounds(int x, int y, int width, int height){
        super.setBounds(x, y, width, height);
        int available = width - 38;
        Font font = getFont().deriveFont(30f);
        while (font.getSize() > 15 && getFontMetrics(font).stringWidth(getText()) > available){
            font = font.deriveFont(font.getSize2D() - 1);
        }
        if (!font.equals(getFont())){
            setFont(font);
        }
    }

    @Override
    protected void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        int available = getWidth() - 38;
        Font font = getFont();
        if (available < graphics.getFontMetrics(font).stringWidth(getText()) + 110){
            return;
        }

        // A small shelf of book spines beside the page title.
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.translate(getWidth() - 108, getHeight() / 2 + 24);
        g.setColor(Color.WHITE);
        g.fillRoundRect(-4, 2, 86, 3, 3, 3);
        spine(g, 1, 42, GOLD);
        spine(g, 17, 53, new Color(102, 196, 182));
        spine(g, 33, 36, Color.WHITE);
        g.rotate(-0.32, 66, 0);
        spine(g, 62, 50, new Color(240, 139, 108));
        g.dispose();
    }

    private void spine(Graphics2D g, int x, int height, Color color){
        g.setColor(color);
        g.fillRoundRect(x, -height, 13, height, 3, 3);
        g.setColor(INK);
        g.fillRect(x + 2, -height + 6, 9, 2);
        g.fillRect(x + 2, -8, 9, 2);
    }

    public void install(JFrame frame, JComponent body, JButton back, JButton exit){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle(getText());
        frame.setMinimumSize(new Dimension(360, 340));
        if (lastBounds == null){
            Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
            frame.setSize(Math.min(920, screen.width), Math.min(680, screen.height));
            frame.setLocationRelativeTo(null);
        } else {
            frame.setBounds(lastBounds);
        }
        // Set the normal bounds first so Restore returns to the user's previous size.
        if (maximized){
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
        frame.addWindowStateListener(e -> {
            if (frame.isShowing() && (e.getNewState() & JFrame.ICONIFIED) == 0){
                maximized = (e.getNewState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH;
            }
        });
        frame.addComponentListener(new ComponentAdapter(){
            public void componentMoved(ComponentEvent e){
                rememberSize();
            }
            public void componentResized(ComponentEvent e){
                rememberSize();
            }
            private void rememberSize(){
                if (frame.isShowing() && frame.getExtendedState() == JFrame.NORMAL){
                    lastBounds = frame.getBounds();
                }
            }
        });

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(PAPER);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 22, 16, 22));
        if (back != null){
            footer.add(back, BorderLayout.WEST);
        }
        footer.add(exit, BorderLayout.EAST);
        frame.add(this, BorderLayout.NORTH);
        frame.add(body, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);
    }

    static JScrollPane scroll(JPanel panel){
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(PAPER);
        scroll.getVerticalScrollBar().setUnitIncrement(18);
        return scroll;
    }
}
