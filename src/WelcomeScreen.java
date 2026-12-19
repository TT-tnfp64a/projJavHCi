import javax.swing.*;
import java.awt.*;

public class WelcomeScreen extends JPanel {

    public WelcomeScreen(SkyTApp app) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;

        // 1. الشعار المخصص
        ThemeComponents.SkyTLogoPanel logoPanel = new ThemeComponents.SkyTLogoPanel(1.0f);
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 20, 10, 20);
        add(logoPanel, gbc);

        // 2. خط فاصل فضي وذهبي
        JPanel divider = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint silverGold = new GradientPaint(0, 0, ThemeComponents.METALLIC_SILVER, getWidth(), 0, ThemeComponents.SOFT_GOLD);
                g2.setPaint(silverGold);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
            }
        };
        divider.setOpaque(false);
        divider.setPreferredSize(new Dimension(180, 3));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 20, 20, 20);
        add(divider, gbc);

        // 3. النصوص التعريفية
        JLabel subtitleLabel = new JLabel("بوابتك الذكية نحو السماء • احجز رحلتك القادمة بكل سهولة");
        subtitleLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        subtitleLabel.setForeground(ThemeComponents.PURE_WHITE);
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 20, 8, 20);
        add(subtitleLabel, gbc);

        JLabel descLabel = new JLabel("Your smart gateway to the skies. Book your next flight with ease & luxury.");
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        descLabel.setForeground(ThemeComponents.METALLIC_SILVER);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 20, 35, 20);
        add(descLabel, gbc);

        // 4. زر Get Start للانتقال إلى واجهة تسجيل الدخول
        ThemeComponents.RoundedButton getStartBtn = new ThemeComponents.RoundedButton(
                "Get Start  ➔", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        getStartBtn.setPreferredSize(new Dimension(230, 52));
        getStartBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        getStartBtn.addActionListener(e -> app.showScreen("LOGIN"));

        gbc.gridy = 4;
        gbc.insets = new Insets(10, 20, 20, 20);
        add(getStartBtn, gbc);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint gp = new GradientPaint(0, 0, ThemeComponents.ROYAL_NAVY, getWidth(), getHeight(), ThemeComponents.DARK_SLATE_BLUE);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // إطار فضي خارجي
        g2d.setColor(new Color(192, 200, 208, 80));
        g2d.setStroke(new BasicStroke(2f));
        g2d.drawRoundRect(20, 20, getWidth() - 40, getHeight() - 40, 30, 30);

        // مسارات طيران فضية متقطعة
        g2d.setColor(new Color(192, 200, 208, 35));
        g2d.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, new float[]{6}, 0));
        g2d.drawArc(-150, 100, 600, 400, 0, 180);
        g2d.drawArc(getWidth() - 450, 150, 600, 400, 0, 180);
    }
}