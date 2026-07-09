public record SmsNotification(String phoneNumber, String message) implements Notification {
    public SmsNotification {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("El número telefónico debe contener exactamente 10 dígitos numéricos.");
        }
        if (message == null) {
            throw new IllegalArgumentException("El mensaje no puede ser nulo.");
        }
    }
}