import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.util.Random;

public class BoardingPassScreen extends JPanel {

    private final JLabel bookingRefLabel;
    private final JLabel issueDateLabel;
    private final JLabel passengerNameLabel;
    private final JLabel depCityDateLabel;
    private final JLabel arrCityDateLabel;
    private final JLabel seatsValueLabel;

    public BoardingPassScreen(SkyTApp app) {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(14, 42, 16, 42));

        // --- 1. الشريط العلوي: زر رجوع + عنوان Boarding Pass + زر مشاركة/طباعة ---
        JPanel topHeader = new JPanel(new BorderLayout());
        topHeader.setOpaque(false);
        topHeader.setBorder(new EmptyBorder(0, 0, 10, 0));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backBtn.setForeground(ThemeComponents.METALLIC_SILVER);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> app.showScreen("SUMMARY"));

        JLabel titleLbl = new JLabel("Boarding Pass", SwingConstants.CENTER);
        titleLbl.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLbl.setForeground(ThemeComponents.PURE_WHITE);

        JButton shareBtn = new JButton("📤 Print / Save");
        shareBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        shareBtn.setForeground(ThemeComponents.SOFT_GOLD);
        shareBtn.setContentAreaFilled(false);
        shareBtn.setBorderPainted(false);
        shareBtn.setFocusPainted(false);
        shareBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        shareBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "تم حفظ نسخة PDF من التذكرة الإلكترونية بنجاح!",
                "Sky T - Boarding Pass Saved", JOptionPane.INFORMATION_MESSAGE));

        topHeader.add(backBtn, BorderLayout.WEST);
        topHeader.add(titleLbl, BorderLayout.CENTER);
        topHeader.add(shareBtn, BorderLayout.EAST);
        add(topHeader, BorderLayout.NORTH);

        // --- 2. المحتوى الأوسط (رقم الحجز + بطاقة التذكرة + بطاقة QR Code) ---
        JPanel centerContainer = new JPanel();
        centerContainer.setOpaque(false);
        centerContainer.setLayout(new BoxLayout(centerContainer, BoxLayout.Y_AXIS));

        // صف رقم الحجز وتاريخ الإصدار: № SKYT-7901-32   |   16 Dec, 2026
        JPanel refRow = new JPanel(new BorderLayout());
        refRow.setOpaque(false);
        refRow.setMaximumSize(new Dimension(760, 32));
        refRow.setBorder(new EmptyBorder(0, 8, 6, 8));

        bookingRefLabel = new JLabel("№ SKYT-7901-32");
        bookingRefLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        bookingRefLabel.setForeground(ThemeComponents.PURE_WHITE);

        issueDateLabel = new JLabel("16 Dec, 2026", SwingConstants.RIGHT);
        issueDateLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        issueDateLabel.setForeground(ThemeComponents.METALLIC_SILVER);

        refRow.add(bookingRefLabel, BorderLayout.WEST);
        refRow.add(issueDateLabel, BorderLayout.EAST);
        centerContainer.add(refRow);

        // بطاقة التذكرة الرئيسية (شبيهة بالتصميم الداكن مع ثقوب جانبية وخط متقطع)
        JPanel passCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();
                int notchY = 66;
                int r = 12;

                Area cardShape = new Area(new RoundRectangle2D.Float(1, 1, w - 2, h - 2, 24, 24));
                cardShape.subtract(new Area(new Ellipse2D.Float(-r, notchY - r, r * 2, r * 2)));
                cardShape.subtract(new Area(new Ellipse2D.Float(w - r, notchY - r, r * 2, r * 2)));

                g2.setColor(new Color(14, 28, 48, 245));
                g2.fill(cardShape);

                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.3f));
                g2.draw(cardShape);

                // خط متقطع علوي
                Stroke dashed = new BasicStroke(1.3f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{6}, 0);
                g2.setStroke(dashed);
                g2.setColor(new Color(192, 200, 208, 120));
                g2.drawLine(r + 10, notchY, w - r - 10, notchY);

                g2.dispose();
            }
        };
        passCard.setOpaque(false);
        passCard.setMaximumSize(new Dimension(760, 275));
        passCard.setPreferredSize(new Dimension(760, 275));
        passCard.setLayout(new BoxLayout(passCard, BoxLayout.Y_AXIS));
        passCard.setBorder(new EmptyBorder(14, 28, 14, 28));

        // صف شركة الطيران + اسم المسافر
        JPanel airlineHeader = new JPanel(new BorderLayout(12, 0));
        airlineHeader.setOpaque(false);
        airlineHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JLabel airlineBadge = new JLabel("  ✈  الخطوط الجوية العراقية  ");
        airlineBadge.setOpaque(true);
        airlineBadge.setBackground(ThemeComponents.LOGO_TEAL);
        airlineBadge.setForeground(ThemeComponents.PURE_WHITE);
        airlineBadge.setFont(new Font("Tahoma", Font.BOLD, 14));

        passengerNameLabel = new JLabel("Passenger: Ahmed Ali", SwingConstants.RIGHT);
        passengerNameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        passengerNameLabel.setForeground(ThemeComponents.SOFT_GOLD);

        airlineHeader.add(airlineBadge, BorderLayout.WEST);
        airlineHeader.add(passengerNameLabel, BorderLayout.EAST);

        passCard.add(airlineHeader);
        passCard.add(Box.createVerticalStrut(22));

        // صف مربعي Departure و Arrival
        JPanel depArrGrid = new JPanel(new GridLayout(1, 2, 16, 0));
        depArrGrid.setOpaque(false);
        depArrGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

        JPanel depBox = createDarkInnerBox();
        depBox.setLayout(new GridLayout(3, 1, 0, 1));
        JLabel depLbl = new JLabel("Departure");
        depLbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        depLbl.setForeground(ThemeComponents.METALLIC_SILVER);
        depCityDateLabel = new JLabel("Baghdad • 30 Dec 2026");
        depCityDateLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        depCityDateLabel.setForeground(ThemeComponents.PURE_WHITE);
        JLabel depTimeLbl = new JLabel("06:00 AM");
        depTimeLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        depTimeLbl.setForeground(ThemeComponents.SOFT_GOLD);
        depBox.add(depLbl);
        depBox.add(depCityDateLabel);
        depBox.add(depTimeLbl);

        JPanel arrBox = createDarkInnerBox();
        arrBox.setLayout(new GridLayout(3, 1, 0, 1));
        JLabel arrLbl = new JLabel("Arrival");
        arrLbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        arrLbl.setForeground(ThemeComponents.METALLIC_SILVER);
        arrCityDateLabel = new JLabel("ISTANBUL • 30 Dec 2026");
        arrCityDateLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        arrCityDateLabel.setForeground(ThemeComponents.PURE_WHITE);
        JLabel arrTimeLbl = new JLabel("02:45 PM");
        arrTimeLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        arrTimeLbl.setForeground(ThemeComponents.SOFT_GOLD);
        arrBox.add(arrLbl);
        arrBox.add(arrCityDateLabel);
        arrBox.add(arrTimeLbl);

        depArrGrid.add(depBox);
        depArrGrid.add(arrBox);
        passCard.add(depArrGrid);
        passCard.add(Box.createVerticalStrut(10));

        // صف مربعات: Seats | Terminal | Gate (مطابق للصورة)
        JPanel gateGrid = new JPanel(new GridLayout(1, 3, 14, 0));
        gateGrid.setOpaque(false);
        gateGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));

        JPanel seatBox = createDarkInnerBox();
        seatBox.setLayout(new GridLayout(2, 1));
        JLabel sTitle = new JLabel("Seats");
        sTitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        sTitle.setForeground(ThemeComponents.METALLIC_SILVER);
        seatsValueLabel = new JLabel("3A, 1C");
        seatsValueLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        seatsValueLabel.setForeground(ThemeComponents.PURE_WHITE);
        seatBox.add(sTitle);
        seatBox.add(seatsValueLabel);

        JPanel termBox = createDarkInnerBox();
        termBox.setLayout(new GridLayout(2, 1));
        JLabel tTitle = new JLabel("Terminal");
        tTitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        tTitle.setForeground(ThemeComponents.METALLIC_SILVER);
        JLabel tVal = new JLabel("05");
        tVal.setFont(new Font("SansSerif", Font.BOLD, 16));
        tVal.setForeground(ThemeComponents.PURE_WHITE);
        termBox.add(tTitle);
        termBox.add(tVal);

        JPanel gateBox = createDarkInnerBox();
        gateBox.setLayout(new GridLayout(2, 1));
        JLabel gTitle = new JLabel("Gate");
        gTitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        gTitle.setForeground(ThemeComponents.METALLIC_SILVER);
        JLabel gVal = new JLabel("L2");
        gVal.setFont(new Font("SansSerif", Font.BOLD, 16));
        gVal.setForeground(ThemeComponents.SOFT_GOLD);
        gateBox.add(gTitle);
        gateBox.add(gVal);

        gateGrid.add(seatBox);
        gateGrid.add(termBox);
        gateGrid.add(gateBox);
        passCard.add(gateGrid);

        centerContainer.add(passCard);
        centerContainer.add(Box.createVerticalStrut(12));

        // بطاقة QR Code السفلية: Show the QR code at the boarding gate
        JPanel qrCard = new JPanel(new BorderLayout(15, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(14, 28, 48, 245));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.dispose();
            }
        };
        qrCard.setOpaque(false);
        qrCard.setMaximumSize(new Dimension(760, 145));
        qrCard.setPreferredSize(new Dimension(760, 145));
        qrCard.setBorder(new EmptyBorder(12, 30, 12, 30));

        // رسم QR Code عالي الدقة
        QRCodePanel qrGraphic = new QRCodePanel();

        JPanel qrInstructions = new JPanel(new GridLayout(3, 1, 0, 4));
        qrInstructions.setOpaque(false);
        JLabel qrMainText = new JLabel("Show the QR code at the boarding gate");
        qrMainText.setFont(new Font("SansSerif", Font.BOLD, 16));
        qrMainText.setForeground(ThemeComponents.PURE_WHITE);

        JLabel qrSubText = new JLabel("يرجى إبراز رمز الاستجابة السريعة عند بوابة الصعود للطائرة");
        qrSubText.setFont(new Font("Tahoma", Font.PLAIN, 13));
        qrSubText.setForeground(ThemeComponents.METALLIC_SILVER);

        JLabel walletTag = new JLabel("💳  Verified E-Ticket • Sky T Pass");
        walletTag.setFont(new Font("SansSerif", Font.BOLD, 13));
        walletTag.setForeground(ThemeComponents.SOFT_GOLD);

        qrInstructions.add(qrMainText);
        qrInstructions.add(qrSubText);
        qrInstructions.add(walletTag);

        qrCard.add(qrGraphic, BorderLayout.WEST);
        qrCard.add(qrInstructions, BorderLayout.CENTER);

        centerContainer.add(qrCard);
        add(centerContainer, BorderLayout.CENTER);

        // --- 3. الشريط السفلي: زر العودة إلى الواجهة الرئيسية (Back to Home) ---
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomBar.setOpaque(false);
        bottomBar.setBorder(new EmptyBorder(10, 0, 0, 0));

        ThemeComponents.RoundedButton homeBtn = new ThemeComponents.RoundedButton(
                "⌂  Back to Home (العودة للواجهة الرئيسية)", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        homeBtn.setPreferredSize(new Dimension(450, 46));
        homeBtn.setFont(new Font("Tahoma", Font.BOLD, 16));
        homeBtn.addActionListener(e -> app.showScreen("HOME"));

        bottomBar.add(homeBtn);
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * تحديث بيانات التذكرة الإلكترونية عند تأكيد الحجز
     */
    public void setTicketInfo(String fromCity, String toCity, String depDate, String passengerSummary) {
        String from = (fromCity == null || fromCity.isEmpty()) ? "Baghdad" : fromCity;
        String to = (toCity == null || toCity.isEmpty()) ? "ISTANBUL" : toCity;
        String date = (depDate == null || depDate.isEmpty()) ? "30 Dec 2026" : depDate;

        depCityDateLabel.setText(from + " • " + date);
        arrCityDateLabel.setText(to + " • " + date);

        if (passengerSummary != null && !passengerSummary.isEmpty()) {
            String cleanName = passengerSummary.split("\\|")[0].trim();
            passengerNameLabel.setText(cleanName);
        }
    }

    private JPanel createDarkInnerBox() {
        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ThemeComponents.ROYAL_NAVY);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.setColor(new Color(192, 200, 208, 90));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        box.setOpaque(false);
        box.setBorder(new EmptyBorder(6, 12, 6, 12));
        return box;
    }

    /**
     * مكون مخصص لرسم رمز QR Code أبيض على خلفية داكنة مطابق للتصميم المرفق
     */
    private static class QRCodePanel extends JPanel {
        private final boolean[][] matrix = new boolean[21][21];

        public QRCodePanel() {
            setPreferredSize(new Dimension(118, 118));
            setOpaque(false);
            generatePattern();
        }

        private void generatePattern() {
            Random rand = new Random(790132);
            for (int r = 0; r < 21; r++) {
                for (int c = 0; c < 21; c++) {
                    matrix[r][c] = rand.nextBoolean();
                }
            }
            // زوايا التحديد الثلاث القياسية لـ QR Code
            drawFinderPattern(0, 0);
            drawFinderPattern(0, 14);
            drawFinderPattern(14, 0);
        }

        private void drawFinderPattern(int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean isBorder = (r == 0 || r == 6 || c == 0 || c == 6);
                    boolean isCenter = (r >= 2 && r <= 4 && c >= 2 && c <= 4);
                    matrix[row + r][col + c] = isBorder || isCenter;
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cellSize = 5;
            int offsetX = (getWidth() - (21 * cellSize)) / 2;
            int offsetY = (getHeight() - (21 * cellSize)) / 2;

            g2.setColor(ThemeComponents.PURE_WHITE);
            for (int r = 0; r < 21; r++) {
                for (int c = 0; c < 21; c++) {
                    if (matrix[r][c]) {
                        g2.fillRoundRect(offsetX + c * cellSize, offsetY + r * cellSize, cellSize - 1, cellSize - 1, 2, 2);
                    }
                }
            }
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