import javax.swing.*;
import java.awt.*;

public class SkyTApp extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel mainContainer;
    private final HomeDashboardScreen homeScreen;
    private final FlightResultsScreen resultsScreen;
    private final PassengerInfoScreen passengerScreen;
    private final BookingSummaryScreen summaryScreen;
    private final BoardingPassScreen boardingPassScreen;

    private String currentFrom = "Baghdad";
    private String currentTo = "ISTANBUL";
    private String currentDepDate = "30 Dec 2026";
    private String currentRetDate = "18 Jan 2027";

    public SkyTApp() {
        setTitle("Sky T - نظام حجز تذاكر الطيران");
        setSize(950, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        // إنشاء كائنات من كلاسات الواجهات الثمان وربطها ببعضها
        WelcomeScreen welcomeScreen = new WelcomeScreen(this);
        LoginScreen loginScreen = new LoginScreen(this);
        homeScreen = new HomeDashboardScreen(this);
        RoundTripScreen roundTripScreen = new RoundTripScreen(this);
        resultsScreen = new FlightResultsScreen(this);
        passengerScreen = new PassengerInfoScreen(this);
        summaryScreen = new BookingSummaryScreen(this);
        boardingPassScreen = new BoardingPassScreen(this);

        mainContainer.add(welcomeScreen, "WELCOME");
        mainContainer.add(loginScreen, "LOGIN");
        mainContainer.add(homeScreen, "HOME");
        mainContainer.add(roundTripScreen, "ROUND_TRIP");
        mainContainer.add(resultsScreen, "RESULTS");
        mainContainer.add(passengerScreen, "PASSENGER_INFO");
        mainContainer.add(summaryScreen, "SUMMARY");
        mainContainer.add(boardingPassScreen, "BOARDING_PASS");

        add(mainContainer);
    }

    public void showScreen(String screenName) {
        cardLayout.show(mainContainer, screenName);
    }

    public void loginSuccess(String userName) {
        homeScreen.setUserName(userName);
        showScreen("HOME");
    }

    public void openFlightResults(String fromCity, String toCity, String depDate, String retDate, String passengerInfo, String currency) {
        this.currentFrom = fromCity;
        this.currentTo = toCity;
        this.currentDepDate = depDate;
        this.currentRetDate = retDate;
        resultsScreen.updateFlightData(fromCity, toCity, depDate, passengerInfo, currency);
        showScreen("RESULTS");
    }

    public void openPassengerInfo(String ticketPrice) {
        passengerScreen.setTicketPrice(ticketPrice);
        showScreen("PASSENGER_INFO");
    }

    public void openBookingSummary(String passengerSummary, String totalPrice) {
        summaryScreen.updateSummaryData(currentFrom, currentTo, currentDepDate, currentRetDate, passengerSummary, totalPrice);
        showScreen("SUMMARY");
    }

    // الانتقال إلى التذكرة الإلكترونية النهائية بعد تثبيت الحجز
    public void openBoardingPass(String passengerSummary) {
        boardingPassScreen.setTicketInfo(currentFrom, currentTo, currentDepDate, passengerSummary);
        showScreen("BOARDING_PASS");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SkyTApp app = new SkyTApp();
            app.setVisible(true);
        });
    }
}