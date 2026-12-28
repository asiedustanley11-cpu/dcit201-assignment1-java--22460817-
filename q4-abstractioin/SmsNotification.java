public class SmsNotification extends Notification implements Schedulable {
    private static final double COST_PER_SEGMENT = 0.05;
    private static final int SEGMENT_LENGTH = 160;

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
        int length = getMessage().length();
        if (length == 0) {
            return 0.0;
        }
        int segments = (int) Math.ceil((double) length / SEGMENT_LENGTH);
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("SMS to %s scheduled for %s", getRecipient(), dateTime);
    }
}