public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid SMS (under 160 chars)
        service.add(new SmsNotification("0241234567", "Lecture starts at 8:00 AM in Room 2B."));

        // Long SMS (> 160 chars -> 2 segments -> GHS 0.10)
        String longSms = "Faculty notice: Mid-semester examinations begin next Monday. "
                + "Please bring your student ID card, pens, and calculator, and arrive at least 30 minutes "
                + "before your scheduled paper starts.";
        service.add(new SmsNotification("0209876543", longSms));

        // Valid Email
        service.add(new EmailNotification("ama.mensah@ug.edu.gh",
                "Your timetable for Semester 2 has been published on the student portal."));

        // Valid Push Notification
        service.add(new PushNotification("tok_98a7b6c5d4e3",
                "New assignment uploaded for CS 201."));

        // Invalid recipient (bad SMS number)
        service.add(new SmsNotification("2412345", "This should fail validation."));

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-28 07:30");
    }
}