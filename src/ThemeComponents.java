import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class ThemeComponents {

    // لوحة الألوان المعتمدة للتصميم
    public static final Color ROYAL_NAVY = new Color(11, 25, 44);         // كحلي ملكي
    public static final Color DARK_SLATE_BLUE = new Color(24, 46, 72);    // أزرق داكن
    public static final Color CARD_BG = new Color(18, 36, 58);            // خلفية البطاقات
    public static final Color LOGO_TEAL = new Color(33, 121, 137);        // أزرق بترولي للشعار
    public static final Color METALLIC_SILVER = new Color(192, 200, 208); // فضي معدني
    public static final Color LIGHT_SILVER = new Color(228, 232, 236);    // فضي فاتح
    public static final Color PURE_WHITE = new Color(255, 255, 255);      // أبيض نقي
    public static final Color SOFT_GOLD = new Color(212, 175, 55);        // ذهبي
    public static final Color HOVER_GOLD = new Color(235, 198, 78);       // ذهبي عند التمرير

    /**
     * فئة رسم شعار (SKY T) المتداخل
     */
    public static class SkyTLogoPanel extends JPanel {
        private final float scale;

        public SkyTLogoPanel(float scale) {
            this.scale = scale;
            setOpaque(false);
            setPreferredSize(new Dimension((int) (260 * scale), (int) (145 * scale)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.scale(scale, scale);

            Font skyFont = new Font("Georgia", Font.BOLD, 76);
            g2.setFont(skyFont);
            drawTextWithShadow(g2, "S", 60, 118, LOGO_TEAL);
            drawTextWithShadow(g2, "KY", 122, 118, LOGO_TEAL);

            Font tFont = new Font("Georgia", Font.BOLD, 138);
            g2.setFont(tFont);
            drawTextWithShadow(g2, "T", 90, 125, PURE_WHITE);

            g2.setFont(new Font("SansSerif", Font.BOLD, 22));
            g2.setColor(SOFT_GOLD);
            g2.drawString("✈", 185, 38);

            g2.dispose();
        }

        private void drawTextWithShadow(Graphics2D g2, String text, int x, int y, Color fill) {
            g2.setColor(new Color(0, 0, 0, 90));
            g2.drawString(text, x + 2, y + 3);
            g2.setColor(fill);
            g2.drawString(text, x, y);
        }
    }

    /**
     * زر دائري الحواف باللون الذهبي وإطار فضي
     */
    public static class RoundedButton extends JButton {
        private Color bgColor;
        private final Color fgColor;
        private final Color borderColor;

        public RoundedButton(String text, Color bgColor, Color fgColor, Color borderColor) {
            super(text);
            this.bgColor = bgColor;
            this.fgColor = fgColor;
            this.borderColor = borderColor;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    RoundedButton.this.bgColor = HOVER_GOLD;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    RoundedButton.this.bgColor = bgColor;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(bgColor);
            g2.fill(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, 30, 30));

            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 3, getHeight() - 3, 30, 30));

            g2.setColor(fgColor);
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    public static JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.LEFT);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(LIGHT_SILVER);
        return label;
    }

    public static JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(250, 36));
        field.setBackground(ROYAL_NAVY);
        field.setForeground(PURE_WHITE);
        field.setCaretColor(SOFT_GOLD);
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(METALLIC_SILVER, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        return field;
    }

    public static JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setPreferredSize(new Dimension(250, 36));
        field.setBackground(ROYAL_NAVY);
        field.setForeground(PURE_WHITE);
        field.setCaretColor(SOFT_GOLD);
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(METALLIC_SILVER, 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        return field;
    }
}