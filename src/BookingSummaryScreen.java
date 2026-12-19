import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BookingSummaryScreen extends JPanel {

    private final JLabel outboundDateLabel;
    private final JLabel outboundRouteLabel;
    private final JLabel returnDateLabel;
    private final JLabel returnRouteLabel;
    private final JLabel passengerDetailsLabel;
    private final JLabel totalPriceLabel;
    private final JLabel outboundFareLabel;
    private final JLabel returnFareLabel;

    public BookingSummaryScreen(SkyTApp app) {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(14, 38, 16, 38));

        // --- 1. الشريط العلوي: زر رجوع + عنوان Summary + شريط الخطوات (Flight | Passengers | Seat | Payment) ---
        JPanel topSection = new JPanel(new BorderLayout(0, 10));
        topSection.setOpaque(false);
        topSection.setBorder(new EmptyBorder(0, 0, 12, 0));

        JPanel titleRow = new JPanel(new BorderLayout());
        titleRow.setOpaque(false);

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backBtn.setForeground(ThemeComponents.METALLIC_SILVER);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> app.showScreen("PASSENGER_INFO"));

        JLabel titleLbl = new JLabel("Summary", SwingConstants.CENTER);
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLbl.setForeground(ThemeComponents.PURE_WHITE);

        ThemeComponents.SkyTLogoPanel miniLogo = new ThemeComponents.SkyTLogoPanel(0.36f);

        titleRow.add(backBtn, BorderLayout.WEST);
        titleRow.add(titleLbl, BorderLayout.CENTER);
        titleRow.add(miniLogo, BorderLayout.EAST);

        // شريط التبويبات العلوي: Flight | Passengers | Seat | Payment
        JPanel stepperBar = new JPanel(new GridLayout(1, 4, 15, 0));
        stepperBar.setOpaque(false);
        stepperBar.add(createStepTab("Flight", false));
        stepperBar.add(createStepTab("Passengers", false));
        stepperBar.add(createStepTab("Seat", false));
        stepperBar.add(createStepTab("Payment", true));

        topSection.add(titleRow, BorderLayout.NORTH);
        topSection.add(stepperBar, BorderLayout.SOUTH);
        add(topSection, BorderLayout.NORTH);

        // --- 2. المحتوى الأوسط: تفاصيل الرحلة + بيانات المسافر + السعر الإجمالي ---
        JPanel mainCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(18, 36, 58, 235));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.4f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                g2.dispose();
            }
        };
        mainCard.setOpaque(false);
        mainCard.setLayout(new BoxLayout(mainCard, BoxLayout.Y_AXIS));
        mainCard.setBorder(new EmptyBorder(16, 28, 16, 28));

        // أ) قسم تفاصيل الرحلة (Outbound & Return Flight)
        JPanel flightsGrid = new JPanel(new GridLayout(1, 2, 24, 0));
        flightsGrid.setOpaque(false);
        flightsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        // بطاقة رحلة الذهاب (Outbound flight)
        JPanel outboundBox = createInnerSectionBox();
        outboundBox.setLayout(new GridLayout(4, 1, 0, 3));
        JLabel outHeader = new JLabel("Outbound flight  •  الخطوط الجوية العراقية");
        outHeader.setFont(new Font("Tahoma", Font.BOLD, 12));
        outHeader.setForeground(ThemeComponents.SOFT_GOLD);

        outboundDateLabel = new JLabel("30 Dec 2026");
        outboundDateLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        outboundDateLabel.setForeground(ThemeComponents.PURE_WHITE);

        outboundRouteLabel = new JLabel("🛫 Baghdad (BGW) 06:00  ➔  🛬 Istanbul (IST) 14:45");
        outboundRouteLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        outboundRouteLabel.setForeground(ThemeComponents.LIGHT_SILVER);

        JLabel outSeatLabel = new JLabel("💺 Seat: 3A  •  Economy Class");
        outSeatLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        outSeatLabel.setForeground(ThemeComponents.METALLIC_SILVER);

        outboundBox.add(outHeader);
        outboundBox.add(outboundDateLabel);
        outboundBox.add(outboundRouteLabel);
        outboundBox.add(outSeatLabel);

        // بطاقة رحلة العودة (Return flight)
        JPanel returnBox = createInnerSectionBox();
        returnBox.setLayout(new GridLayout(4, 1, 0, 3));
        JLabel retHeader = new JLabel("Return flight  •  الخطوط الجوية العراقية");
        retHeader.setFont(new Font("Tahoma", Font.BOLD, 12));
        retHeader.setForeground(ThemeComponents.SOFT_GOLD);

        returnDateLabel = new JLabel("18 Jan 2027");
        returnDateLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        returnDateLabel.setForeground(ThemeComponents.PURE_WHITE);

        returnRouteLabel = new JLabel("🛫 Istanbul (IST) 16:30  ➔  🛬 Baghdad (BGW) 19:15");
        returnRouteLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        returnRouteLabel.setForeground(ThemeComponents.LIGHT_SILVER);

        JLabel retSeatLabel = new JLabel("💺 Seat: 1C  •  Economy Class");
        retSeatLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        retSeatLabel.setForeground(ThemeComponents.METALLIC_SILVER);

        returnBox.add(retHeader);
        returnBox.add(returnDateLabel);
        returnBox.add(returnRouteLabel);
        returnBox.add(retSeatLabel);

        flightsGrid.add(outboundBox);
        flightsGrid.add(returnBox);
        mainCard.add(flightsGrid);
        mainCard.add(Box.createVerticalStrut(12));

        // ب) قسم بيانات المسافر (Passenger Details)
        JPanel passengerBox = createInnerSectionBox();
        passengerBox.setLayout(new BorderLayout(10, 4));
        passengerBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));

        JLabel passSectionTitle = new JLabel("👤  Passenger Details (بيانات المسافر)");
        passSectionTitle.setFont(new Font("Tahoma", Font.BOLD, 13));
        passSectionTitle.setForeground(ThemeComponents.SOFT_GOLD);

        passengerDetailsLabel = new JLabel("Full Name: Ahmed Ali  |  Gender: Male  |  Nationality: Iraq  |  DOB: 15/05/1998");
        passengerDetailsLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        passengerDetailsLabel.setForeground(ThemeComponents.PURE_WHITE);

        passengerBox.add(passSectionTitle, BorderLayout.NORTH);
        passengerBox.add(passengerDetailsLabel, BorderLayout.CENTER);
        mainCard.add(passengerBox);
        mainCard.add(Box.createVerticalStrut(12));

        // ج) قسم السعر الإجمالي وتفاصيله (Price Total Breakdown)
        JPanel priceBox = createInnerSectionBox();
        priceBox.setLayout(new GridLayout(5, 2, 10, 4));
        priceBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 145));

        JLabel priceTotalTitle = new JLabel("Price total");
        priceTotalTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        priceTotalTitle.setForeground(ThemeComponents.PURE_WHITE);

        totalPriceLabel = new JLabel("329 DIQ", SwingConstants.RIGHT);
        totalPriceLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        totalPriceLabel.setForeground(ThemeComponents.SOFT_GOLD);

        outboundFareLabel = new JLabel("165 DIQ", SwingConstants.RIGHT);
        outboundFareLabel.setForeground(ThemeComponents.LIGHT_SILVER);
        outboundFareLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));

        returnFareLabel = new JLabel("140 DIQ", SwingConstants.RIGHT);
        returnFareLabel.setForeground(ThemeComponents.LIGHT_SILVER);
        returnFareLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JLabel seatOutPrice = new JLabel("12 DIQ", SwingConstants.RIGHT);
        seatOutPrice.setForeground(ThemeComponents.LIGHT_SILVER);
        seatOutPrice.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JLabel seatRetPrice = new JLabel("12 DIQ", SwingConstants.RIGHT);
        seatRetPrice.setForeground(ThemeComponents.LIGHT_SILVER);
        seatRetPrice.setFont(new Font("SansSerif", Font.PLAIN, 13));

        priceBox.add(priceTotalTitle);
        priceBox.add(totalPriceLabel);
        priceBox.add(createMutedRowLabel("Outbound flight"));
        priceBox.add(outboundFareLabel);
        priceBox.add(createMutedRowLabel("Return flight"));
        priceBox.add(returnFareLabel);
        priceBox.add(createMutedRowLabel("Seat reservation outbound"));
        priceBox.add(seatOutPrice);
        priceBox.add(createMutedRowLabel("Seat reservation return"));
        priceBox.add(seatRetPrice);

        mainCard.add(priceBox);
        add(mainCard, BorderLayout.CENTER);

        // --- 3. زر التأكيد السفلي: Confirm Booking -> يفتح التذكرة الإلكترونية (BoardingPassScreen) ---
        JPanel bottomWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomWrapper.setOpaque(false);
        bottomWrapper.setBorder(new EmptyBorder(12, 0, 0, 0));

        ThemeComponents.RoundedButton confirmBookingBtn = new ThemeComponents.RoundedButton(
                "Confirm Booking  ➔", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        confirmBookingBtn.setPreferredSize(new Dimension(460, 48));
        confirmBookingBtn.setFont(new Font("SansSerif", Font.BOLD, 17));
        confirmBookingBtn.addActionListener(e -> {
            app.openBoardingPass(passengerDetailsLabel.getText());
        });

        bottomWrapper.add(confirmBookingBtn);
        add(bottomWrapper, BorderLayout.SOUTH);
    }

    /**
     * تحديث بيانات المراجعة تلقائياً من الشاشات السابقة
     */
    public void updateSummaryData(String fromCity, String toCity, String depDate, String retDate,
                                  String passengerSummary, String totalPrice) {
        if (depDate != null && !depDate.isEmpty()) outboundDateLabel.setText(depDate);
        if (retDate != null && !retDate.isEmpty()) returnDateLabel.setText(retDate);

        String from = (fromCity == null || fromCity.isEmpty()) ? "Baghdad" : fromCity;
        String to = (toCity == null || toCity.isEmpty()) ? "ISTANBUL" : toCity;

        outboundRouteLabel.setText("🛫 " + from + " 06:00  ➔  🛬 " + to + " 14:45");
        returnRouteLabel.setText("🛫 " + to + " 16:30  ➔  🛬 " + from + " 19:15");

        if (passengerSummary != null && !passengerSummary.isEmpty()) {
            passengerDetailsLabel.setText(passengerSummary);
        }
        if (totalPrice != null && !totalPrice.isEmpty()) {
            totalPriceLabel.setText(totalPrice);
        }
    }

    private JPanel createStepTab(String text, boolean active) {
        JPanel tab = new JPanel(new BorderLayout());
        tab.setOpaque(false);
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", active ? Font.BOLD : Font.PLAIN, 13));
        lbl.setForeground(active ? ThemeComponents.SOFT_GOLD : ThemeComponents.METALLIC_SILVER);
        lbl.setBorder(new EmptyBorder(0, 0, 5, 0));

        tab.setBorder(BorderFactory.createMatteBorder(0, 0, active ? 3 : 1, 0,
                active ? ThemeComponents.SOFT_GOLD : new Color(192, 200, 208, 70)));
        tab.add(lbl, BorderLayout.CENTER);
        return tab;
    }

    private JPanel createInnerSectionBox() {
        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ThemeComponents.ROYAL_NAVY);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(new Color(192, 200, 208, 120));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        box.setOpaque(false);
        box.setBorder(new EmptyBorder(10, 16, 10, 16));
        return box;
    }

    private JLabel createMutedRowLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lbl.setForeground(ThemeComponents.METALLIC_SILVER);
        return lbl;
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