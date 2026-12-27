public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination results are now available."
        );

        Notification email = new EmailNotification(
                "student@gmail.com",
                "Dear student, your registration has been confirmed."
        );

        Notification push = new PushNotification(
                "tok_1234567890",
                "You have a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "1234567890",
                "This is an invalid phone number."
        );

        Notification longSms = new SmsNotification(
                "0559876543",
                "This is a very long SMS message designed "
                + "to demonstrate how the notification "
                + "system calculates the cost when the "
                + "message exceeds one hundred and sixty "
                + "characters. The system should charge "
                + "for every 160 characters or part thereof."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("===== NOTIFICATION SERVICE =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        System.out.println("\n===== SCHEDULED NOTIFICATIONS =====");

        service.scheduleAll("2027-01-05 10:00 AM");
    }
}
