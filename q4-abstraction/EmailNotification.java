// Name:FREDERICK KWAKU BOADU | Student ID: 22487326 | Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        int dotAfterAt = r.indexOf('.', atIndex + 1);
        return atIndex > 0 && dotAfterAt > atIndex + 1 && dotAfterAt < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        
        return "[Email] Scheduled for " + dateTime + " to " + getRecipient();
    }
}