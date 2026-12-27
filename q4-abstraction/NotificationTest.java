// Name:FREDERICK KWAKU BOADU | Student ID: 22487326 | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 Programming I mid-semester lab assessment starts tomorrow at 8:00 AM sharp in the Computer Science Lab. Please bring your student ID card and arrive 15 minutes early.";

        service.add(new SmsNotification("0241554567", "Your exam timetable is out."));
        service.add(new SmsNotification("0557876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Welcome to First Semester 2026/2027."));
        service.add(new PushNotification("tok_ug_app_998877", "New lecture slides uploaded for Week 4."));
        service.add(new EmailNotification("invalid-email.com", "This notification should fail."));

        System.out.println("=== Sending All Notifications ===");
        
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");

        service.scheduleAll("2026-10-15 08:00");
    }
}