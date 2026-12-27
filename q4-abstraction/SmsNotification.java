// Name:FREDERICK KWAKU BOADU | Student ID: 22487326 | Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {

        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {

        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {

        int length = getMessage() == null ? 0 : getMessage().length();
        int segments = (int) Math.ceil(length / 160.0);
        return Math.max(1, segments) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        
        return "[SMS] Scheduled for " + dateTime + " to " + getRecipient();
    }
}