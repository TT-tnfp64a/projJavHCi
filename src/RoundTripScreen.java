import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class RoundTripScreen extends JPanel {

    private JTextField fromField;
    private JTextField toField;

    public RoundTripScreen(SkyTApp app) {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(18, 40, 22, 40));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backBtn.setForeground(ThemeComponents.METALLIC_SILVER);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> app.showScreen("HOME"));

        JLabel titleLabel = new JLabel("Book a flight  ✈", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(ThemeComponents.PURE_WHITE);

        JLabel dummyRight = new JLabel("        ");
        headerPanel.add(backBtn, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(dummyRight, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        JPanel tabsPanel = new JPanel(new GridLayout(1, 3, 25, 0));
        tabsPanel.setOpaque(false);
        tabsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));

        HomeDashboardScreen.PillToggleButton oneWayTab = new HomeDashboardScreen.PillToggleButton("One-way", false);
        HomeDashboardScreen.PillToggleButton roundTripTab = new HomeDashboardScreen.PillToggleButton("Round trip", true);
        HomeDashboardScreen.PillToggleButton multiCityTab = new HomeDashboardScreen.PillToggleButton("Multi-City", false);

        HomeDashboardScreen.PillToggleButton[] tabs = {oneWayTab, roundTripTab, multiCityTab};
        for (HomeDashboardScreen.PillToggleButton tab : tabs) {
            tab.addActionListener(e -> {
                for (HomeDashboardScreen.PillToggleButton t : tabs) t.setSelectedState(false);
                tab.setSelectedState(true);
            });
            tabsPanel.add(tab);
        }

        contentPanel.add(tabsPanel);
        contentPanel.add(Box.createVerticalStrut(22));

        JPanel routeRow = new JPanel(new GridBagLayout());
        routeRow.setOpaque(false);
        routeRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        JPanel fromCard = createSilverBox(20);
        fromCard.setLayout(new GridLayout(2, 1, 0, 2));
        fromCard.setBorder(new EmptyBorder(12, 20, 12, 20));
        JLabel fromLbl = new JLabel("From");
        fromLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        fromLbl.setForeground(ThemeComponents.METALLIC_SILVER);
        fromField = createTransparentInput("Baghdad");
        fromCard.add(fromLbl);
        fromCard.add(fromField);

        gbc.gridx = 0;
        gbc.weightx = 0.45;
        routeRow.add(fromCard, gbc);

        JPanel swapWrapper = new JPanel(new GridBagLayout());
        swapWrapper.setOpaque(false);
        SwapCircleButton swapBtn = new SwapCircleButton();
        swapBtn.addActionListener(e -> {
            String temp = fromField.getText();
            fromField.setText(toField.getText());
            toField.setText(temp);
        });
        swapWrapper.add(swapBtn);

        gbc.gridx = 1;
        gbc.weightx = 0.10;
        routeRow.add(swapWrapper, gbc);

        JPanel toCard = createSilverBox(20);
        toCard.setLayout(new GridLayout(2, 1, 0, 2));
        toCard.setBorder(new EmptyBorder(12, 20, 12, 20));
        JLabel toLbl = new JLabel("To");
        toLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        toLbl.setForeground(ThemeComponents.METALLIC_SILVER);
        toField = createTransparentInput("ISTANBUL");
        toCard.add(toLbl);
        toCard.add(toField);

        gbc.gridx = 2;
        gbc.weightx = 0.45;
        routeRow.add(toCard, gbc);

        contentPanel.add(routeRow);
        contentPanel.add(Box.createVerticalStrut(18));

        JPanel datesRow = new JPanel(new GridLayout(1, 2, 35, 0));
        datesRow.setOpaque(false);
        datesRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        JPanel depCard = createSilverBox(20);
        depCard.setLayout(new GridLayout(2, 1, 0, 4));
        depCard.setBorder(new EmptyBorder(12, 20, 12, 20));
        JLabel depTitle = new JLabel("Departure");
        depTitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        depTitle.setForeground(ThemeComponents.METALLIC_SILVER);
        JTextField depInput = createTransparentInput("30 Dec 2026");
        depInput.setFont(new Font("SansSerif", Font.BOLD, 18));
        depCard.add(depTitle);
        depCard.add(depInput);

        JPanel retCard = createSilverBox(20);
        retCard.setLayout(new GridLayout(2, 1, 0, 4));
        retCard.setBorder(new EmptyBorder(12, 20, 12, 20));
        JLabel retTitle = new JLabel("Return");
        retTitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        retTitle.setForeground(ThemeComponents.METALLIC_SILVER);
        JTextField retInput = createTransparentInput("18 Jan 2027");
        retInput.setFont(new Font("SansSerif", Font.BOLD, 18));
        retCard.add(retTitle);
        retCard.add(retInput);

        datesRow.add(depCard);
        datesRow.add(retCard);

        contentPanel.add(datesRow);
        contentPanel.add(Box.createVerticalStrut(18));

        JPanel passengersCard = createSilverBox(18);
        passengersCard.setLayout(new BorderLayout(15, 0));
        passengersCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        passengersCard.setBorder(new EmptyBorder(10, 22, 10, 22));

        JLabel passLabel = new JLabel("Passengers");
        passLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        passLabel.setForeground(ThemeComponents.PURE_WHITE);

        String[] passengerOptions = {"1 Passenger, Economy", "2 Passengers, Economy", "1 Passenger, Business", "Family (4 Passengers)"};
        JComboBox<String> passengerCombo = new JComboBox<>(passengerOptions);
        passengerCombo.setBackground(ThemeComponents.ROYAL_NAVY);
        passengerCombo.setForeground(ThemeComponents.SOFT_GOLD);
        passengerCombo.setFont(new Font("SansSerif", Font.BOLD, 14));

        passengersCard.add(passLabel, BorderLayout.WEST);
        passengersCard.add(passengerCombo, BorderLayout.EAST);

        contentPanel.add(passengersCard);
        contentPanel.add(Box.createVerticalStrut(16));

        JPanel currencyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        currencyRow.setOpaque(false);
        currencyRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        JLabel currencyLabel = new JLabel("Currency :");
        currencyLabel.setFont(new Font("SansSerif", Font.BOLD, 17));
        currencyLabel.setForeground(ThemeComponents.PURE_WHITE);

        String[] currencies = {"DIN", "USD", "EUR", "TRY"};
        JComboBox<String> currencyCombo = new JComboBox<>(currencies);
        currencyCombo.setPreferredSize(new Dimension(110, 34));
        currencyCombo.setBackground(ThemeComponents.CARD_BG);
        currencyCombo.setForeground(ThemeComponents.SOFT_GOLD);
        currencyCombo.setFont(new Font("SansSerif", Font.BOLD, 15));
        currencyCombo.setBorder(BorderFactory.createLineBorder(ThemeComponents.METALLIC_SILVER, 1));

        currencyRow.add(currencyLabel);
        currencyRow.add(currencyCombo);

        contentPanel.add(currencyRow);
        contentPanel.add(Box.createVerticalStrut(22));

        JPanel bottomBtnWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomBtnWrapper.setOpaque(false);

        ThemeComponents.RoundedButton searchFlightsBtn = new ThemeComponents.RoundedButton(
                "Search Flights", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        searchFlightsBtn.setPreferredSize(new Dimension(420, 52));
        searchFlightsBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        searchFlightsBtn.addActionListener(e -> app.openFlightResults(
                fromField.getText().trim(),
                toField.getText().trim(),
                depInput.getText().trim(),
                retInput.getText().trim(),
                (String) passengerCombo.getSelectedItem(),
                (String) currencyCombo.getSelectedItem()
        ));

        bottomBtnWrapper.add(searchFlightsBtn);
        contentPanel.add(bottomBtnWrapper);

        add(contentPanel, BorderLayout.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, ThemeComponents.ROYAL_NAVY, getWidth(), getHeight(), ThemeComponents.DARK_SLATE_BLUE);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }

    private JPanel createSilverBox(int radius) {
        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(18, 36, 58, 225));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.4f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
                g2.dispose();
            }
        };
        box.setOpaque(false);
        return box;
    }

    private JTextField createTransparentInput(String text) {
        JTextField tf = new JTextField(text);
        tf.setOpaque(false);
        tf.setBorder(null);
        tf.setForeground(ThemeComponents.PURE_WHITE);
        tf.setCaretColor(ThemeComponents.SOFT_GOLD);
        tf.setFont(new Font("SansSerif", Font.BOLD, 21));
        return tf;
    }

    static class SwapCircleButton extends JButton {
        public SwapCircleButton() {
            setPreferredSize(new Dimension(48, 48));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setToolTipText("Swap Origin & Destination");
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(ThemeComponents.LOGO_TEAL);
            g2.fill(new Ellipse2D.Float(2, 2, getWidth() - 4, getHeight() - 4));

            g2.setColor(ThemeComponents.LIGHT_SILVER);
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new Ellipse2D.Float(2, 2, getWidth() - 4, getHeight() - 4));

            g2.setColor(ThemeComponents.PURE_WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 20));
            FontMetrics fm = g2.getFontMetrics();
            String symbol = "⇄";
            int x = (getWidth() - fm.stringWidth(symbol)) / 2;
            int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(symbol, x, y);
            g2.dispose();
        }
    }
}