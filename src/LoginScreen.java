import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginScreen extends JPanel {

    public LoginScreen(SkyTApp app) {
        setLayout(new GridBagLayout());

        JPanel formCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(18, 36, 58, 235));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                g2d.setColor(ThemeComponents.METALLIC_SILVER);
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
            }
        };
        formCard.setOpaque(false);
        formCard.setPreferredSize(new Dimension(450, 610));
        formCard.setLayout(new GridBagLayout());
        formCard.setBorder(new EmptyBorder(15, 35, 20, 35));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        ThemeComponents.SkyTLogoPanel miniLogo = new ThemeComponents.SkyTLogoPanel(0.55f);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
        formCard.add(miniLogo, gbc);

        JLabel title = new JLabel("Create Account / Access Sky T", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 19));
        title.setForeground(ThemeComponents.PURE_WHITE);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 3, 0);
        formCard.add(title, gbc);

        JLabel sub = new JLabel("Please fill in your details to book your flight", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(ThemeComponents.METALLIC_SILVER);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 15, 0);
        formCard.add(sub, gbc);

        // 1. Full Name
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 4, 0);
        formCard.add(ThemeComponents.createFieldLabel("Full Name"), gbc);
        JTextField fullNameField = ThemeComponents.createStyledTextField();
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 12, 0);
        formCard.add(fullNameField, gbc);

        // 2. Number Phone or Email
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 4, 0);
        formCard.add(ThemeComponents.createFieldLabel("Number Phone or Email"), gbc);
        JTextField contactField = ThemeComponents.createStyledTextField();
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 12, 0);
        formCard.add(contactField, gbc);

        // 3. Password
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 4, 0);
        formCard.add(ThemeComponents.createFieldLabel("Password"), gbc);
        JPasswordField passField = ThemeComponents.createStyledPasswordField();
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 12, 0);
        formCard.add(passField, gbc);

        // 4. Confirm Password
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 4, 0);
        formCard.add(ThemeComponents.createFieldLabel("Confirm Password"), gbc);
        JPasswordField confirmPassField = ThemeComponents.createStyledPasswordField();
        gbc.gridy = 10;
        gbc.insets = new Insets(0, 0, 20, 0);
        formCard.add(confirmPassField, gbc);

        // زر المتابعة -> ينقل إلى الواجهة الرئيسية الثالثة
        ThemeComponents.RoundedButton submitBtn = new ThemeComponents.RoundedButton(
                "Continue", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        submitBtn.setPreferredSize(new Dimension(100, 44));
        submitBtn.setFont(new Font("SansSerif", Font.BOLD, 16));

        submitBtn.addActionListener(e -> {
            String fullName = fullNameField.getText().trim();
            String contact = contactField.getText().trim();
            String pass = new String(passField.getPassword());
            String confirmPass = new String(confirmPassField.getPassword());

            if (fullName.isEmpty() || contact.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields!", "Missing Information", JOptionPane.WARNING_MESSAGE);
            } else if (!pass.equals(confirmPass)) {
                JOptionPane.showMessageDialog(this,
                        "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                app.loginSuccess(fullName);
            }
        });

        gbc.gridy = 11;
        gbc.insets = new Insets(0, 0, 10, 0);
        formCard.add(submitBtn, gbc);

        // زر العودة للواجهة الأولى
        JButton backBtn = new JButton("← Back to Welcome");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        backBtn.setForeground(ThemeComponents.METALLIC_SILVER);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> app.showScreen("WELCOME"));
        gbc.gridy = 12;
        gbc.insets = new Insets(0, 0, 0, 0);
        formCard.add(backBtn, gbc);

        add(formCard);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, ThemeComponents.ROYAL_NAVY, getWidth(), getHeight(), ThemeComponents.DARK_SLATE_BLUE);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}