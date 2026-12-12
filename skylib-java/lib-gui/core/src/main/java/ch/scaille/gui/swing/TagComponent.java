package ch.scaille.gui.swing;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JComponent;
 
/**
 * Widget Swing : rectangle aux angles arrondis avec un texte centré.
 */
public class TagComponent extends JComponent {
 
    private int cornerRadius;
    private Color borderColor;
    private float borderWidth;
    private String text;
    
    public TagComponent() {
        this.cornerRadius = 5;
        // TODO: theme
        this.borderColor = Color.BLACK;
        this.borderWidth = 1;
        this.text = "";
        setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        setPreferredSize(new Dimension(10, 10));
        setOpaque(false);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        final var g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
 
        // On laisse la place à la bordure pour qu'elle ne soit pas coupée
        final var  half = borderWidth / 2f;
        RoundRectangle2D shape = new RoundRectangle2D.Float(
                half, half,
                getWidth() - borderWidth, getHeight() - borderWidth,
                cornerRadius * 2f, cornerRadius * 2f);
 
        g2.setColor(getBackground());
        g2.fill(shape);
 
        if (borderWidth > 0) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderWidth));
            g2.draw(shape);
        }
 
        // Texte centré horizontalement et verticalement
        if (text != null && !text.isEmpty()) {
            g2.setFont(getFont());
            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(text)) / 2;
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(text, x, y);
        }
        g2.dispose();
    }
 
    public int getCornerRadius() { return cornerRadius; }
 
    public void setCornerRadius(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        repaint();
    }
 
    public Color getBorderColor() { return borderColor; }
 
    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }
 
    public float getBorderWidth() { return borderWidth; }
 
    public void setBorderWidth(float borderWidth) {
        this.borderWidth = borderWidth;
        repaint();
    }
 
    public String getText() { return text; }
 
    public void setText(String text) {
        this.text = text;
        repaint();
    }

}
 