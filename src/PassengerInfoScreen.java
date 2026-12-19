import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerInfoScreen extends JPanel {

    private final JLabel priceValueLabel;
    private final List<String> savedPassengers = new ArrayList<>();

    public PassengerInfoScreen(SkyTApp app) {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(12, 35, 12, 35));

        // --- 1. الشريط العلوي: < Enter Info   |   ❶ — ② — ③ ---
        JPanel topHeader = new JPanel(new BorderLayout());
        topHeader.setOpaque(false);
        topHeader.setBorder(new EmptyBorder(0, 0, 10, 0));

        JButton backBtn = new JButton("<  Enter Info");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        backBtn.setForeground(ThemeComponents.PURE_WHITE);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> app.showScreen("RESULTS"));

        JLabel stepsLabel = new JLabel("❶ — ② — ③", SwingConstants.RIGHT);
        stepsLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        stepsLabel.setForeground(ThemeComponents.SOFT_GOLD);

        topHeader.add(backBtn, BorderLayout.WEST);
        topHeader.add(stepsLabel, BorderLayout.EAST);
        add(topHeader, BorderLayout.NORTH);

        // --- 2. المحتوى الأوسط (بطاقة بيانات المسافر) ---
        JPanel mainCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(18, 36, 58, 235));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.setStroke(new BasicStroke(1.3f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);
                g2.dispose();
            }
        };
        mainCard.setOpaque(false);
        mainCard.setLayout(new BoxLayout(mainCard, BoxLayout.Y_AXIS));
        mainCard.setBorder(new EmptyBorder(18, 28, 18, 28));

        JPanel passTitleRow = new JPanel(new BorderLayout());
        passTitleRow.setOpaque(false);
        passTitleRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JLabel passengersHeader = new JLabel("Passengers");
        passengersHeader.setFont(new Font("SansSerif", Font.BOLD, 20));
        passengersHeader.setForeground(ThemeComponents.PURE_WHITE);
        passTitleRow.add(passengersHeader, BorderLayout.WEST);
        mainCard.add(passTitleRow);
        mainCard.add(Box.createVerticalStrut(10));

        JPanel scanRow = new JPanel(new BorderLayout());
        scanRow.setOpaque(false);
        scanRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        scanRow.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(192, 200, 208, 70)));

        JLabel autofillLbl = new JLabel("Autofill with passport");
        autofillLbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        autofillLbl.setForeground(ThemeComponents.LIGHT_SILVER);

        JButton scanBtn = new JButton("📷 Scan");
        scanBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        scanBtn.setForeground(ThemeComponents.SOFT_GOLD);
        scanBtn.setContentAreaFilled(false);
        scanBtn.setBorderPainted(false);
        scanBtn.setFocusPainted(false);
        scanBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        scanBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Passport Scanner ready. Please hold your passport to the camera.",
                "Sky T - Passport Scan", JOptionPane.INFORMATION_MESSAGE));

        scanRow.add(autofillLbl, BorderLayout.WEST);
        scanRow.add(scanBtn, BorderLayout.EAST);
        mainCard.add(scanRow);
        mainCard.add(Box.createVerticalStrut(12));

        JPanel guidelinesPanel = new JPanel(new BorderLayout(0, 6));
        guidelinesPanel.setOpaque(false);
        guidelinesPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

        JLabel manualTitle = new JLabel("Fill in manually");
        manualTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        manualTitle.setForeground(ThemeComponents.PURE_WHITE);

        JLabel bulletText = new JLabel("<html><div style='width:680px; color:#C0C8D0; font-size:11px;'>"
                + "• Please enter your name exactly as it appears on your travel documents for check-in. "
                + "If the name is incorrect, you may not be able to board your flight and a cancellation fee will be charged. "
                + "<span style='color:#D4AF37;'>Name Guidelines ⓘ</span><br>"
                + "• To ensure your trip goes smoothly, please make sure that the passenger's travel document is valid for at least 6 months from the date the trip ends."
                + "</div></html>");

        guidelinesPanel.add(manualTitle, BorderLayout.NORTH);
        guidelinesPanel.add(bulletText, BorderLayout.CENTER);
        mainCard.add(guidelinesPanel);
        mainCard.add(Box.createVerticalStrut(12));

        // حقول الاسم
        JPanel namesGrid = new JPanel(new GridLayout(1, 2, 18, 0));
        namesGrid.setOpaque(false);
        namesGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));

        JTextField firstNameField = createLabeledInput("First/Given names");
        JTextField lastNameField = createLabeledInput("Last name (surname)");

        namesGrid.add(firstNameField);
        namesGrid.add(lastNameField);
        mainCard.add(namesGrid);
        mainCard.add(Box.createVerticalStrut(6));

        JPanel noLastNameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        noLastNameRow.setOpaque(false);
        noLastNameRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        JCheckBox noLastNameCheck = new JCheckBox("This passenger has no last name (surname)");
        noLastNameCheck.setOpaque(false);
        noLastNameCheck.setForeground(ThemeComponents.METALLIC_SILVER);
        noLastNameCheck.setFont(new Font("SansSerif", Font.PLAIN, 12));
        noLastNameCheck.addActionListener(e -> {
            lastNameField.setEnabled(!noLastNameCheck.isSelected());
            if (noLastNameCheck.isSelected()) lastNameField.setText("");
        });
        noLastNameRow.add(noLastNameCheck);
        mainCard.add(noLastNameRow);
        mainCard.add(Box.createVerticalStrut(10));

        // الجنس والجنسية وتاريخ الميلاد
        JPanel detailsGrid = new JPanel(new GridLayout(1, 3, 15, 0));
        detailsGrid.setOpaque(false);
        detailsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));

        JPanel genderBox = new JPanel(new GridLayout(1, 2));
        genderBox.setOpaque(false);
        TitledBorder genderBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ThemeComponents.METALLIC_SILVER, 1), "Gender on ID");
        genderBorder.setTitleColor(ThemeComponents.LIGHT_SILVER);
        genderBorder.setTitleFont(new Font("SansSerif", Font.PLAIN, 11));
        genderBox.setBorder(genderBorder);

        JRadioButton maleRadio = new JRadioButton("Male", true);
        maleRadio.setOpaque(false);
        maleRadio.setForeground(ThemeComponents.PURE_WHITE);
        maleRadio.setFont(new Font("SansSerif", Font.BOLD, 13));

        JRadioButton femaleRadio = new JRadioButton("Female");
        femaleRadio.setOpaque(false);
        femaleRadio.setForeground(ThemeComponents.PURE_WHITE);
        femaleRadio.setFont(new Font("SansSerif", Font.BOLD, 13));

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderBox.add(maleRadio);
        genderBox.add(femaleRadio);

        String[] countries = {"Iraq", "Turkey", "United Arab Emirates", "Jordan", "Saudi Arabia", "United States"};
        JComboBox<String> nationalityCombo = new JComboBox<>(countries);
        nationalityCombo.setBackground(ThemeComponents.ROYAL_NAVY);
        nationalityCombo.setForeground(ThemeComponents.PURE_WHITE);
        nationalityCombo.setFont(new Font("SansSerif", Font.BOLD, 13));
        TitledBorder natBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ThemeComponents.METALLIC_SILVER, 1), "Nationality");
        natBorder.setTitleColor(ThemeComponents.LIGHT_SILVER);
        natBorder.setTitleFont(new Font("SansSerif", Font.PLAIN, 11));
        nationalityCombo.setBorder(natBorder);

        JTextField dobField = createLabeledInput("Date of birth (DD/MM/YYYY)");
        dobField.setText("15/05/1998");

        detailsGrid.add(genderBox);
        detailsGrid.add(nationalityCombo);
        detailsGrid.add(dobField);
        mainCard.add(detailsGrid);
        mainCard.add(Box.createVerticalStrut(16));

        // زر Save & add passenger
        JPanel saveBtnWrapper = new JPanel(new BorderLayout());
        saveBtnWrapper.setOpaque(false);
        saveBtnWrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        ThemeComponents.RoundedButton savePassengerBtn = new ThemeComponents.RoundedButton(
                "Save & add passenger", ThemeComponents.LOGO_TEAL, ThemeComponents.PURE_WHITE, ThemeComponents.METALLIC_SILVER);
        savePassengerBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        savePassengerBtn.addActionListener(e -> {
            String fName = firstNameField.getText().trim();
            String lName = lastNameField.getText().trim();
            if (fName.isEmpty() || (!noLastNameCheck.isSelected() && lName.isEmpty())) {
                JOptionPane.showMessageDialog(this,
                        "Please enter the passenger's first and last name.", "Missing Name", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String fullPassenger = "Name: " + fName + (lName.isEmpty() ? "" : " " + lName)
                    + "  |  Gender: " + (maleRadio.isSelected() ? "Male" : "Female")
                    + "  |  Nationality: " + nationalityCombo.getSelectedItem()
                    + "  |  DOB: " + dobField.getText().trim();
            savedPassengers.add(fullPassenger);
            JOptionPane.showMessageDialog(this,
                    "Passenger Saved!\nTotal Passengers: " + savedPassengers.size(),
                    "Sky T - Passenger Saved", JOptionPane.INFORMATION_MESSAGE);
            firstNameField.setText("");
            lastNameField.setText("");
        });

        saveBtnWrapper.add(savePassengerBtn, BorderLayout.CENTER);
        mainCard.add(saveBtnWrapper);

        add(mainCard, BorderLayout.CENTER);

        // --- 3. الشريط السفلي: السعر + زر Continue المرتبط بواجهة المراجعة النهائية ---
        JPanel bottomBar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(18, 36, 58, 240));
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
                g2.setColor(ThemeComponents.METALLIC_SILVER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
                g2.dispose();
            }
        };
        bottomBar.setOpaque(false);
        bottomBar.setBorder(new EmptyBorder(10, 25, 10, 25));

        JPanel priceGroup = new JPanel(new GridLayout(2, 1, 0, 2));
        priceGroup.setOpaque(false);

        JLabel avgLabel = new JLabel("Average price per person");
        avgLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        avgLabel.setForeground(ThemeComponents.METALLIC_SILVER);

        priceValueLabel = new JLabel("329 DIQ");
        priceValueLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        priceValueLabel.setForeground(ThemeComponents.SOFT_GOLD);

        priceGroup.add(avgLabel);
        priceGroup.add(priceValueLabel);

        // زر Continue -> ينقل مباشرة إلى واجهة مراجعة الحجز (BookingSummaryScreen)
        ThemeComponents.RoundedButton continueBtn = new ThemeComponents.RoundedButton(
                "Continue", ThemeComponents.SOFT_GOLD, ThemeComponents.ROYAL_NAVY, ThemeComponents.LIGHT_SILVER);
        continueBtn.setPreferredSize(new Dimension(180, 44));
        continueBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        continueBtn.addActionListener(e -> {
            String fName = firstNameField.getText().trim();
            String lName = lastNameField.getText().trim();

            if (savedPassengers.isEmpty() && fName.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter the passenger's name before pressing Continue.",
                        "Passenger Info Required", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String passengerSummary;
            if (!savedPassengers.isEmpty()) {
                // إذا تم حفظ مسافرين مسبقاً، نضيف المسافر الحالي إن وُجد
                List<String> allList = new ArrayList<>(savedPassengers);
                if (!fName.isEmpty()) {
                    allList.add("Name: " + fName + (lName.isEmpty() ? "" : " " + lName)
                            + "  |  Gender: " + (maleRadio.isSelected() ? "Male" : "Female")
                            + "  |  Nationality: " + nationalityCombo.getSelectedItem()
                            + "  |  DOB: " + dobField.getText().trim());
                }
                passengerSummary = String.join("   •   ", allList);
            } else {
                passengerSummary = "Name: " + fName + (lName.isEmpty() ? "" : " " + lName)
                        + "  |  Gender: " + (maleRadio.isSelected() ? "Male" : "Female")
                        + "  |  Nationality: " + nationalityCombo.getSelectedItem()
                        + "  |  DOB: " + dobField.getText().trim();
            }

            // فتح واجهة مراجعة الحجز وتمرير البيانات إليها
            app.openBookingSummary(passengerSummary, priceValueLabel.getText());
        });

        JPanel bottomWrapper = new JPanel(new BorderLayout());
        bottomWrapper.setOpaque(false);
        bottomWrapper.setBorder(new EmptyBorder(12, 0, 0, 0));

        bottomBar.add(priceGroup, BorderLayout.WEST);
        bottomBar.add(continueBtn, BorderLayout.EAST);
        bottomWrapper.add(bottomBar, BorderLayout.CENTER);

        add(bottomWrapper, BorderLayout.SOUTH);
    }

    public void setTicketPrice(String priceText) {
        priceValueLabel.setText(priceText);
    }

    private JTextField createLabeledInput(String title) {
        JTextField field = new JTextField();
        field.setBackground(ThemeComponents.ROYAL_NAVY);
        field.setForeground(ThemeComponents.PURE_WHITE);
        field.setCaretColor(ThemeComponents.SOFT_GOLD);
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));

        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ThemeComponents.METALLIC_SILVER, 1), title);
        border.setTitleColor(ThemeComponents.LIGHT_SILVER);
        border.setTitleFont(new Font("SansSerif", Font.PLAIN, 11));
        field.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(2, 8, 4, 8)));
        return field;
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