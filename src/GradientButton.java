import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;

public class GradientButton extends jButton {
    private Color color1 = new Color(0, 153, 255); // Warna atas
    private Color color2 = new Color(0, 51, 153);  // Warna bawah

    public GradientButton(String text) {
        super(text);
        setContentAreaFilled(false); 
        setFocusPainted(false);      
        setBorderPainted(false);     
        setForeground(Color.WHITE);  
    }
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, width, height, 20, 20);

        super.paintComponent(g);
    }
}
