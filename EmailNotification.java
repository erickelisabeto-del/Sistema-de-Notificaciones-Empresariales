import java.util.regex.Pattern;

public record EmailNotification(String email, String subject, String message) implements Notification {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");

    public EmailNotification {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Formato de correo electrónico inválido: " + email);
        }
        if (subject == null || message == null) {
            throw new IllegalArgumentException("El asunto y el mensaje no pueden ser nulos.");
        }
    }
}