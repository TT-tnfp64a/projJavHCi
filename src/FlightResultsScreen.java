import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;

public class FlightResultsScreen extends JPanel {

    private JLabel summaryDateLabel;
    private JLabel summaryPassengerLabel;
    private JLabel summaryClassLabel;
    private JLabel ticketFromCityLabel;
    private JLabel ticketToCityLabel;
    private JLabel ticketArrivalDateLabel;

    public FlightResultsScreen(SkyTApp app) {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(18, 45, 25, 45));

        // --- 1. الشريط العلوي (زر رجوع + عنوان + شعار مصغر) ---
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(new EmptyBorder(0, 0, 15, 0));

        JButton backBtn = new JButton("← Back to Search");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backBtn.setForeground(ThemeComponents.METALLIC_SILVER);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> app.showScreen("ROUND_TRIP"));

        JLabel pageTitle = new JLabel("Available Flights", SwingConstants.CENTER);
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        pageTitle.setForeground(ThemeComponents.PURE_WHITE);

        ThemeComponents.SkyTLogoPanel miniLogo = new ThemeComponents.SkyTLogoPanel(0.40f);

        topBar.add(backBtn, BorderLayout.WEST);
        topBar.add(pageTitle, BorderLayout.CENTER);
        topBar.add(miniLogo, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // --- 2. المحتوى الأوسط (بطاقة الملخص العلوية + بطاقة التذكرة السفلية) ---
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        // أ) البطاقة العلوية: DXB --- ✈ --- JFK | 30 Dec 2026 | 1 Passenger | Economy
        JPanel summaryCard = createSummaryCard();
        centerPanel.add(summaryCard);
        centerPanel.add(Box.createVerticalStrut(28));

        // ب) بطاقة التذكرة (Ticket Card) -> عند الضغط عليها تفتح واجهة إدخال بيانات المسافر
        TicketPanel ticketCard = new TicketPanel();
        ticketCard.setCursor(new Cursor(Cursor.HAND_CURSOR));
        ticketCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                app.openPassengerInfo("329 DIQ");
            }
        });
        centerPanel.add(ticketCard);

        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * تحديث بيانات الملخص والتذكرة بناءً على مدخلات شاشة البحث
     */
    public void updateFlightData(String fromCity, String toCity, String depDate, String passengerInfo, String currency) {
        if (depDate != null && !depDate.isEmpty()) {
            summaryDateLabel.setText(depDate);
            ticketArrivalDateLabel.setText(depDate);
        }
        if (passengerInfo != null && !passengerInfo.isEmpty()) {
            String[] parts = passengerInfo.split(",");
            summaryPassengerLabel.setText(parts[0].trim());
            if (parts.length > 1) {
                summaryClassLabel.setText(parts[1].trim());
            }
        }
        if (fromCity != null && !fromCity.isEmpty()) {
            ticketFromCityLabel.setText(fromCity);
        }
        if (toCity != null && !toCity.isEmpty()) {
            ticketToCityLabel.setText(toCity);
        }
    }

    /**
     * بناء بطاقة ملخص المسار العلوية
     */
    private JPanel createSummaryCard() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(18, 36, 58, 230));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);

                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setMaximumSize(new Dimension(780, 145));
        card.setPreferredSize(new Dimension(780, 145));
        card.setLayout(new GridLayout(2, 1, 0, 5));
        card.setBorder(new EmptyBorder(15, 35, 15, 35));

        // الصف العلوي: DXB -------- ✈ -------- JFK
        JPanel routeLinePanel = new JPanel(new BorderLayout(15, 0));
        routeLinePanel.setOpaque(false);

        JLabel dxbLabel = new JLabel("DXB");
        dxbLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        dxbLabel.setForeground(ThemeComponents.PURE_WHITE);

        JLabel jfkLabel = new JLabel("JFK");
        jfkLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        jfkLabel.setForeground(ThemeComponents.PURE_WHITE);

        // خط متصل يتوسطه رمز الطائرة
        JPanel planeLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int midY = getHeight() / 2;
                int midX = getWidth() / 2;

                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(15, midY, midX - 28, midY);
                g2.drawLine(midX + 28, midY, getWidth() - 15, midY);

                g2.setColor(ThemeComponents.SOFT_GOLD);
                g2.setFont(new Font("SansSerif", Font.BOLD, 26));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("✈", midX - (fm.stringWidth("✈") / 2), midY + 9);
                g2.dispose();
            }
        };
        planeLine.setOpaque(false);

        routeLinePanel.add(dxbLabel, BorderLayout.WEST);
        routeLinePanel.add(planeLine, BorderLayout.CENTER);
        routeLinePanel.add(jfkLabel, BorderLayout.EAST);

        // الصف السفلي: 30 Dec 2026 | 1 Passenger | Economy
        JPanel infoLinePanel = new JPanel(new GridLayout(1, 3));
        infoLinePanel.setOpaque(false);

        summaryDateLabel = new JLabel("30 Dec 2026", SwingConstants.LEFT);
        summaryDateLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        summaryDateLabel.setForeground(ThemeComponents.LIGHT_SILVER);

        summaryPassengerLabel = new JLabel("1 Passenger", SwingConstants.CENTER);
        summaryPassengerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        summaryPassengerLabel.setForeground(ThemeComponents.SOFT_GOLD);

        summaryClassLabel = new JLabel("Economy", SwingConstants.RIGHT);
        summaryClassLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        summaryClassLabel.setForeground(ThemeComponents.LIGHT_SILVER);

        infoLinePanel.add(summaryDateLabel);
        infoLinePanel.add(summaryPassengerLabel);
        infoLinePanel.add(summaryClassLabel);

        card.add(routeLinePanel);
        card.add(infoLinePanel);

        return card;
    }

    /**
     * بطاقة التذكرة المصممة بثقوب جانبية وخط متقطع مطابق للرسم اليدوي
     */
    private class TicketPanel extends JPanel {

        public TicketPanel() {
            setOpaque(false);
            setMaximumSize(new Dimension(780, 295));
            setPreferredSize(new Dimension(780, 295));
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(15, 35, 20, 35));

            // --- الجزء العلوي من التذكرة (فوق الخط المتقطع) ---
            JPanel topTicketSection = new JPanel(new BorderLayout(15, 0));
            topTicketSection.setOpaque(false);
            topTicketSection.setPreferredSize(new Dimension(700, 72));
            topTicketSection.setBorder(new EmptyBorder(0, 0, 12, 0));

            // شعار الخطوط الجوية العراقية الدائري على اليسار
            JPanel airlineLogoCircle = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(ThemeComponents.LOGO_TEAL);
                    g2.fillOval(4, 4, 52, 52);
                    g2.setColor(ThemeComponents.METALLIC_SILVER);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawOval(4, 4, 52, 52);

                    g2.setColor(ThemeComponents.PURE_WHITE);
                    g2.setFont(new Font("SansSerif", Font.BOLD, 22));
                    g2.drawString("✈", 19, 38);
                    g2.dispose();
                }
            };
            airlineLogoCircle.setOpaque(false);
            airlineLogoCircle.setPreferredSize(new Dimension(62, 60));

            // اسم شركة الطيران في المنتصف
            JLabel airlineNameLabel = new JLabel("الخطوط الجوية العراقية", SwingConstants.CENTER);
            airlineNameLabel.setFont(new Font("Tahoma", Font.BOLD, 21));
            airlineNameLabel.setForeground(ThemeComponents.PURE_WHITE);

            // السعر باللون الذهبي على اليمين (329 DIQ)
            JLabel priceLabel = new JLabel("329 DIQ", SwingConstants.RIGHT);
            priceLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
            priceLabel.setForeground(ThemeComponents.SOFT_GOLD);

            topTicketSection.add(airlineLogoCircle, BorderLayout.WEST);
            topTicketSection.add(airlineNameLabel, BorderLayout.CENTER);
            topTicketSection.add(priceLabel, BorderLayout.EAST);

            add(topTicketSection, BorderLayout.NORTH);

            // --- الجزء السفلي من التذكرة (تحت الخط المتقطع) ---
            JPanel bottomTicketSection = new JPanel(new BorderLayout(10, 10));
            bottomTicketSection.setOpaque(false);
            bottomTicketSection.setBorder(new EmptyBorder(18, 0, 5, 0));

            // العمود الأيسر: DXB | Baghdad | 6:00 AM
            JPanel leftCol = new JPanel(new GridLayout(3, 1, 0, 4));
            leftCol.setOpaque(false);

            JLabel leftCode = new JLabel("DXB", SwingConstants.LEFT);
            leftCode.setFont(new Font("SansSerif", Font.BOLD, 28));
            leftCode.setForeground(ThemeComponents.PURE_WHITE);

            ticketFromCityLabel = new JLabel("Baghdad", SwingConstants.LEFT);
            ticketFromCityLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
            ticketFromCityLabel.setForeground(ThemeComponents.METALLIC_SILVER);

            JLabel depTimeLabel = new JLabel("6:00 AM", SwingConstants.LEFT);
            depTimeLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
            depTimeLabel.setForeground(ThemeComponents.LIGHT_SILVER);

            leftCol.add(leftCode);
            leftCol.add(ticketFromCityLabel);
            leftCol.add(depTimeLabel);

            // المنتصف: خط منقط ---- ✈ ---- خط متصل ◯
            JPanel centerFlightGraphics = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    int y = 32;
                    int midX = getWidth() / 2;

                    // خط متقطع من اليسار إلى الطائرة
                    g2.setColor(ThemeComponents.METALLIC_SILVER);
                    Stroke dashed = new BasicStroke(2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{7}, 0);
                    g2.setStroke(dashed);
                    g2.drawLine(15, y, midX - 25, y);

                    // الطائرة في المنتصف
                    g2.setColor(ThemeComponents.SOFT_GOLD);
                    g2.setFont(new Font("SansSerif", Font.BOLD, 26));
                    g2.drawString("✈", midX - 12, y + 9);

                    // خط متصل من الطائرة إلى الدائرة الصغيرة جهة اليمين
                    g2.setColor(ThemeComponents.METALLIC_SILVER);
                    g2.setStroke(new BasicStroke(2f));
                    g2.drawLine(midX + 25, y, getWidth() - 25, y);

                    // الدائرة الصغيرة قبل JFK
                    g2.setColor(ThemeComponents.LOGO_TEAL);
                    g2.fillOval(getWidth() - 25, y - 5, 10, 10);
                    g2.setColor(ThemeComponents.LIGHT_SILVER);
                    g2.drawOval(getWidth() - 25, y - 5, 10, 10);

                    g2.dispose();
                }
            };
            centerFlightGraphics.setOpaque(false);

            // العمود الأيمن: JFK | ISTANBUL | 2:45 PM | 30 Dec 2026
            JPanel rightCol = new JPanel(new GridLayout(4, 1, 0, 2));
            rightCol.setOpaque(false);

            JLabel rightCode = new JLabel("JFK", SwingConstants.RIGHT);
            rightCode.setFont(new Font("SansSerif", Font.BOLD, 28));
            rightCode.setForeground(ThemeComponents.PURE_WHITE);

            ticketToCityLabel = new JLabel("ISTANBUL", SwingConstants.RIGHT);
            ticketToCityLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));
            ticketToCityLabel.setForeground(ThemeComponents.METALLIC_SILVER);

            JLabel arrTimeLabel = new JLabel("2:45 PM", SwingConstants.RIGHT);
            arrTimeLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
            arrTimeLabel.setForeground(ThemeComponents.LIGHT_SILVER);

            ticketArrivalDateLabel = new JLabel("30 Dec 2026", SwingConstants.RIGHT);
            ticketArrivalDateLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
            ticketArrivalDateLabel.setForeground(ThemeComponents.SOFT_GOLD);

            rightCol.add(rightCode);
            rightCol.add(ticketToCityLabel);
            rightCol.add(arrTimeLabel);
            rightCol.add(ticketArrivalDateLabel);

            bottomTicketSection.add(leftCol, BorderLayout.WEST);
            bottomTicketSection.add(centerFlightGraphics, BorderLayout.CENTER);
            bottomTicketSection.add(rightCol, BorderLayout.EAST);

            add(bottomTicketSection, BorderLayout.CENTER);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int notchY = 88;
            int notchRadius = 14;

            // إنشاء شكل التذكرة مع قص نصف دائرة من اليمين واليسار
            Area ticketShape = new Area(new RoundRectangle2D.Float(1, 1, w - 2, h - 2, 26, 26));
            Area leftNotch = new Area(new Ellipse2D.Float(-notchRadius, notchY - notchRadius, notchRadius * 2, notchRadius * 2));
            Area rightNotch = new Area(new Ellipse2D.Float(w - notchRadius, notchY - notchRadius, notchRadius * 2, notchRadius * 2));
            ticketShape.subtract(leftNotch);
            ticketShape.subtract(rightNotch);

            // تعبئة التذكرة
            g2.setColor(new Color(18, 36, 58, 240));
            g2.fill(ticketShape);

            // إطار التذكرة باللون الفضي المعدني
            g2.setColor(ThemeComponents.METALLIC_SILVER);
            g2.setStroke(new BasicStroke(1.6f));
            g2.draw(ticketShape);

            // رسم الخط المتقطع الفاصل
            Stroke dashed = new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{8}, 0);
            g2.setStroke(dashed);
            g2.setColor(new Color(192, 200, 208, 160));
            g2.drawLine(notchRadius + 8, notchY, w - notchRadius - 8, notchY);

            g2.dispose();
        }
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