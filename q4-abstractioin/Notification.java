public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient must not be blank.");
        }
        if (message == null) {
            throw new IllegalArgumentException("Message must not be null.");
        }
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("[%s] FAILED: Invalid recipient '%s'", getChannel(), recipient);
        }

        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;

        return String.format("[%s] Sent to %s | \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}