public class Main {
    public static void main(String[] args) {
        try {
            Notification[] notifications = new Notification[]{
                new EmailNotification("usuario1@empresa.com", "Bienvenida", "Hola usuario 1"),
                new SmsNotification("5512345678", "Tu código de verificación es 1234"),
                new PushNotification("abc123xyz987", "Nueva actualización disponible"),
                new EmailNotification("soporte@empresa.com", "Fallo de sistema", "Se detectó un error"),
                new EmailNotification("ventas@empresa.com", "Oferta", "Descuentos de verano"),
                new SmsNotification("5598765432", "Su pedido va en camino"),
                new PushNotification("xyz789abc111", "Alguien dio me gusta a tu foto"),
                new EmailNotification("info@empresa.com", "Newsletter", "Contenido mensual")
            };

            int emailCount = 0;
            int smsCount = 0;
            int pushCount = 0;

            for (Notification n : notifications) {
                switch (n) {
                    case EmailNotification email -> emailCount++;
                    case SmsNotification sms -> smsCount++;
                    case PushNotification push -> pushCount++;
                }
            }

            int total = emailCount + smsCount + pushCount;
            System.out.println("========= RESUMEN =========");
            System.out.println("Correos enviados:  " + emailCount);
            System.out.println("SMS enviados:      " + smsCount);
            System.out.println("Push enviados:     " + pushCount);
            System.out.println("---------------------------");
            System.out.println("Total:             " + total);

        } catch (IllegalArgumentException e) {
            System.err.println("Error de validación: " + e.getMessage());
        }
    }
}