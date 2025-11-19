package latihan1_srp.bad;

public class NotificationService {

    public void sendNotification(String message, String type, String recipient) {
        // 1. Validasi message
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        // 2. Format message
        String formattedMessage = message.toUpperCase() + " [SENT AT: " +
                System.currentTimeMillis() + "]";

        // 3. Kirim berdasarkan type
        if (type.equals("EMAIL")) {
            System.out.println("Sending EMAIL to: " + recipient);
            System.out.println("Content: " + formattedMessage);
        } else if (type.equals("SMS")) {
            System.out.println("Sending SMS to: " + recipient);
            System.out.println("Content: " + formattedMessage);
        }

        // 4. Logging
        System.out.println("LOG: Notification sent - Type: " + type);

        // 5. Save to database
        System.out.println("DB: Saving notification record...");
    }
}