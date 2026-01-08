package aplikasisekolahan.view;
import java.awt.*;
import javax.swing.*;



public class RoundedPanel extends JPanel {
    private int cornerRadius;

    public RoundedPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);
    
   }
    @Override
    protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Dimension arcs = new Dimension(cornerRadius, cornerRadius);
    int width = getWidth();
    int height = getHeight();
    Graphics2D g2 = (Graphics2D) g;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    
    Color bgColor = getBackground(); 
    Color transparentColor = new Color(bgColor.getRed(), bgColor.getGreen(), bgColor.getBlue(), 100); // alpha 150 dari 255

    g2.setColor(transparentColor);
    g2.fillRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
    }
}
