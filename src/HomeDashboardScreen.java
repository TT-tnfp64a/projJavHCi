import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HomeDashboardScreen extends JPanel {

    private final JLabel homeWelcomeLabel;

    public HomeDashboardScreen(SkyTApp app) {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(15, 35, 15, 35));

        // --- أولاً: الشريط العلوي (Welcome + شعار SKY T) ---
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(new EmptyBorder(0, 5, 10, 5));

        homeWelcomeLabel = new JLabel("Welcome");
        homeWelcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        homeWelcomeLabel.setForeground(ThemeComponents.PURE_WHITE);

        JLabel subWelcome = new JLabel("Ready for your next destination?");
        subWelcome.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subWelcome.setForeground(ThemeComponents.METALLIC_SILVER);

        JPanel welcomeTextGroup = new JPanel(new GridLayout(2, 1, 0, 2));
        welcomeTextGroup.setOpaque(false);
        welcomeTextGroup.add(homeWelcomeLabel);
        welcomeTextGroup.add(subWelcome);

        ThemeComponents.SkyTLogoPanel headerLogo = new ThemeComponents.SkyTLogoPanel(0.45f);

        topBar.add(welcomeTextGroup, BorderLayout.WEST);
        topBar.add(headerLogo, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // --- ثانياً: المحتوى الأوسط (حسب الرسم اليدوي) ---
        JPanel centerContent = new JPanel();
        centerContent.setOpaque(false);
        centerContent.setLayout(new BoxLayout(centerContent, BoxLayout.Y_AXIS));

        // 1. بطاقة البحث الكبيرة: Search your perfect flight
        JPanel searchBannerCard = createSilverBorderedCard(175, 25);
        searchBannerCard.setLayout(new BorderLayout(15, 10));
        searchBannerCard.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel searchTitle = new JLabel("Search your perfect flight");
        searchTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        searchTitle.setForeground(ThemeComponents.PURE_WHITE);

        JLabel searchSub = new JLabel("Find best deals across hundreds of airlines worldwide");
        searchSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchSub.setForeground(ThemeComponents.METALLIC_SILVER);

        JPanel bannerHeader = new JPanel(new GridLayout(2, 1, 0, 4));
        bannerHeader.setOpaque(false);
        bannerHeader.add(searchTitle);
        bannerHeader.add(searchSub);

        JPanel searchBarRow = new JPanel(new GridLayout(1, 3, 12, 0));
        searchBarRow.setOpaque(false);
        searchBarRow.add(createQuickInputBox("From: Baghdad (BGW)"));
        searchBarRow.add(createQuickInputBox("To: Istanbul (IST)"));

        ThemeComponents.RoundedButton searchNowBtn = new ThemeComponents.RoundedButton(
                "Search Flights  ✈", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        searchNowBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        searchNowBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Searching available flights...", "Sky T Search", JOptionPane.INFORMATION_MESSAGE));
        searchBarRow.add(searchNowBtn);

        searchBannerCard.add(bannerHeader, BorderLayout.NORTH);
        searchBannerCard.add(searchBarRow, BorderLayout.SOUTH);

        centerContent.add(searchBannerCard);
        centerContent.add(Box.createVerticalStrut(18));

        // 2. أزرار نوع الرحلة البيضاوية: One way | Round Trip | Multi City
        JPanel tripTypePanel = new JPanel(new GridLayout(1, 3, 25, 0));
        tripTypePanel.setOpaque(false);
        tripTypePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));

        PillToggleButton oneWayBtn = new PillToggleButton("One way", true);
        PillToggleButton roundTripBtn = new PillToggleButton("Round Trip", false);
        PillToggleButton multiCityBtn = new PillToggleButton("Multi City", false);

        PillToggleButton[] tripButtons = {oneWayBtn, roundTripBtn, multiCityBtn};

        // حدث زر One way
        oneWayBtn.addActionListener(e -> {
            for (PillToggleButton b : tripButtons) b.setSelectedState(false);
            oneWayBtn.setSelectedState(true);
        });

        // حدث زر Round Trip -> تم ربطه هنا ليفتح واجهة ROUND_TRIP
        roundTripBtn.addActionListener(e -> {
            for (PillToggleButton b : tripButtons) b.setSelectedState(false);
            roundTripBtn.setSelectedState(true);
            app.showScreen("ROUND_TRIP");
        });

        // حدث زر Multi City
        multiCityBtn.addActionListener(e -> {
            for (PillToggleButton b : tripButtons) b.setSelectedState(false);
            multiCityBtn.setSelectedState(true);
        });

        tripTypePanel.add(oneWayBtn);
        tripTypePanel.add(roundTripBtn);
        tripTypePanel.add(multiCityBtn);

        centerContent.add(tripTypePanel);
        centerContent.add(Box.createVerticalStrut(20));

        // 3. شريط Recommend for you -> See All >
        centerContent.add(createSectionBarCard("Recommend for you", "Special offers & curated routes for your next trip"));
        centerContent.add(Box.createVerticalStrut(16));

        // 4. شريط Countries or Cities -> See All >
        centerContent.add(createSectionBarCard("Countries or Cities", "Explore top trending destinations around the globe"));

        add(centerContent, BorderLayout.CENTER);

        // --- ثالثاً: شريط التنقل السفلي (Home | Flights | شركات الطيران | More) ---
        JPanel bottomNavWrapper = new JPanel(new BorderLayout());
        bottomNavWrapper.setOpaque(false);
        bottomNavWrapper.setBorder(new EmptyBorder(15, 0, 0, 0));

        JPanel bottomNavBar = createSilverBorderedCard(68, 22);
        bottomNavBar.setLayout(new GridLayout(1, 4, 10, 0));
        bottomNavBar.setBorder(new EmptyBorder(6, 15, 6, 15));

        NavItemButton navHome = new NavItemButton("⌂", "Home", true);
        NavItemButton navFlights = new NavItemButton("✈", "Flights", false);
        NavItemButton navAirlines = new NavItemButton("▤", "شركات الطيران", false);
        NavItemButton navMore = new NavItemButton("☰", "More (Setting / Profile)", false);

        NavItemButton[] navItems = {navHome, navFlights, navAirlines, navMore};

        navHome.addActionListener(e -> setActiveNav(navItems, navHome));
        navFlights.addActionListener(e -> {
            setActiveNav(navItems, navFlights);
            JOptionPane.showMessageDialog(this, "قسم الرحلات (Flights)", "Sky T", JOptionPane.INFORMATION_MESSAGE);
        });
        navAirlines.addActionListener(e -> {
            setActiveNav(navItems, navAirlines);
            JOptionPane.showMessageDialog(this, "قسم شركات الطيران (Airlines Directory)", "Sky T", JOptionPane.INFORMATION_MESSAGE);
        });

        // قائمة More (Profile & Setting)
        JPopupMenu moreMenu = new JPopupMenu();
        moreMenu.setBackground(ThemeComponents.CARD_BG);
        moreMenu.setBorder(BorderFactory.createLineBorder(ThemeComponents.METALLIC_SILVER, 1));

        JMenuItem profileItem = new JMenuItem("👤  Profile (الملف الشخصي)");
        profileItem.setBackground(ThemeComponents.CARD_BG);
        profileItem.setForeground(ThemeComponents.PURE_WHITE);
        profileItem.setFont(new Font("Tahoma", Font.PLAIN, 13));
        profileItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "صفحة الملف الشخصي (Profile)", "Profile", JOptionPane.INFORMATION_MESSAGE));

        JMenuItem settingItem = new JMenuItem("⚙  Setting (الإعدادات)");
        settingItem.setBackground(ThemeComponents.CARD_BG);
        settingItem.setForeground(ThemeComponents.PURE_WHITE);
        settingItem.setFont(new Font("Tahoma", Font.PLAIN, 13));
        settingItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "إعدادات التطبيق (Settings)", "Settings", JOptionPane.INFORMATION_MESSAGE));

        JMenuItem logoutItem = new JMenuItem("↩  Logout (تسجيل الخروج)");
        logoutItem.setBackground(ThemeComponents.CARD_BG);
        logoutItem.setForeground(ThemeComponents.SOFT_GOLD);
        logoutItem.setFont(new Font("Tahoma", Font.BOLD, 13));
        logoutItem.addActionListener(e -> app.showScreen("WELCOME"));

        moreMenu.add(profileItem);
        moreMenu.add(settingItem);
        moreMenu.addSeparator();
        moreMenu.add(logoutItem);

        navMore.addActionListener(e -> {
            setActiveNav(navItems, navMore);
            moreMenu.show(navMore, 20, -95);
        });

        bottomNavBar.add(navHome);
        bottomNavBar.add(navFlights);
        bottomNavBar.add(navAirlines);
        bottomNavBar.add(navMore);

        bottomNavWrapper.add(bottomNavBar, BorderLayout.CENTER);
        add(bottomNavWrapper, BorderLayout.SOUTH);
    }

    public void setUserName(String name) {
        homeWelcomeLabel.setText("Welcome " + name);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, ThemeComponents.ROYAL_NAVY, getWidth(), getHeight(), ThemeComponents.DARK_SLATE_BLUE);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }

    private void setActiveNav(NavItemButton[] all, NavItemButton active) {
        for (NavItemButton btn : all) btn.setActive(false);
        active.setActive(true);
    }

    private JPanel createSilverBorderedCard(int height, int radius) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(18, 36, 58, 225));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(800, height));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        return card;
    }

    private JPanel createSectionBarCard(String titleText, String subtitleText) {
        JPanel bar = createSilverBorderedCard(78, 18);
        bar.setLayout(new BorderLayout(10, 0));
        bar.setBorder(new EmptyBorder(12, 22, 12, 22));

        JPanel leftText = new JPanel(new GridLayout(2, 1, 0, 3));
        leftText.setOpaque(false);

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(ThemeComponents.PURE_WHITE);

        JLabel sub = new JLabel(subtitleText);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(ThemeComponents.METALLIC_SILVER);

        leftText.add(title);
        leftText.add(sub);

        JButton seeAllBtn = new JButton("See All  >");
        seeAllBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        seeAllBtn.setForeground(ThemeComponents.SOFT_GOLD);
        seeAllBtn.setContentAreaFilled(false);
        seeAllBtn.setBorderPainted(false);
        seeAllBtn.setFocusPainted(false);
        seeAllBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        seeAllBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Showing all items for: " + titleText, titleText, JOptionPane.INFORMATION_MESSAGE));

        bar.add(leftText, BorderLayout.WEST);
        bar.add(seeAllBtn, BorderLayout.EAST);
        return bar;
    }

    private JTextField createQuickInputBox(String placeholder) {
        JTextField field = new JTextField(placeholder);
        field.setBackground(ThemeComponents.ROYAL_NAVY);
        field.setForeground(ThemeComponents.LIGHT_SILVER);
        field.setCaretColor(ThemeComponents.SOFT_GOLD);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeComponents.METALLIC_SILVER, 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
        return field;
    }

    static class PillToggleButton extends JButton {
        private boolean selected;

        public PillToggleButton(String text, boolean selected) {
            super(text);
            this.selected = selected;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        public void setSelectedState(boolean selected) {
            this.selected = selected;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (selected) {
                g2.setColor(ThemeComponents.SOFT_GOLD);
                g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 40, 40);
                g2.setColor(ThemeComponents.LIGHT_SILVER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 40, 40);
                g2.setColor(ThemeComponents.ROYAL_NAVY);
            } else {
                g2.setColor(ThemeComponents.CARD_BG);
                g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 40, 40);
                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 40, 40);
                g2.setColor(ThemeComponents.PURE_WHITE);
            }

            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    static class NavItemButton extends JButton {
        private boolean active;
        private final String iconSymbol;
        private final String labelText;

        public NavItemButton(String iconSymbol, String labelText, boolean active) {
            this.iconSymbol = iconSymbol;
            this.labelText = labelText;
            this.active = active;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        public void setActive(boolean active) {
            this.active = active;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (active) {
                g2.setColor(new Color(33, 121, 137, 90));
                g2.fillRoundRect(4, 2, getWidth() - 8, getHeight() - 4, 15, 15);
            }

            Color contentColor = active ? ThemeComponents.SOFT_GOLD : ThemeComponents.LIGHT_SILVER;
            g2.setColor(contentColor);

            g2.setFont(new Font("SansSerif", Font.BOLD, 18));
            FontMetrics fmIcon = g2.getFontMetrics();
            int iconX = (getWidth() - fmIcon.stringWidth(iconSymbol)) / 2;
            g2.drawString(iconSymbol, iconX, 24);

            g2.setFont(new Font("Tahoma", active ? Font.BOLD : Font.PLAIN, 12));
            FontMetrics fmText = g2.getFontMetrics();
            int textX = (getWidth() - fmText.stringWidth(labelText)) / 2;
            g2.drawString(labelText, textX, 44);

            g2.dispose();
        }
    }
}