public record PushNotification(String deviceToken, String message) implements Notification {
    public PushNotification {
        if (deviceToken == null || deviceToken.isBlank()) {
            throw new IllegalArgumentException("El token del dispositivo no puede ser nulo ni estar vacío.");
        }
        if (message == null) {
            throw new IllegalArgumentException("El mensaje no puede ser nulo.");
        }
    }
}