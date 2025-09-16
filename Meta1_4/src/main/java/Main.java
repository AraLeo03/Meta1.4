/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class Main {

    public static void main(String[] args) {
        String plataforma = "email";
        String proveedor = "sendgrid";
        
        NotificacionFactory factory = obtenerFactory(plataforma, proveedor);
        
        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);
        sistema.inicializar();
        
        String[] configEmail = {"SG-123456","miempresa.com"};
        sistema.configurarSistema(configEmail);
        
        System.out.println("\n=== Probando Plantilla ===");
        sistema.probarPlantilla("Su pedido ha sido enviado");
        
        System.out.println("\n=== Enviando Notificacion ===");
        sistema.enviarNotificacion("cliente@email.com", "Su orden #1234 esta lista");
        
    }
    
    private static NotificacionFactory obtenerFactory(String plataforma, String proveedor){
        switch (plataforma + "-" + proveedor) {
            case "email-sendgrid":
                return new SendGridFactory();
            case "email-mailchimp":
                return new MailChimpFactory();
            case "sms-twilio":
                return new TwilioFactory();
            case "sms-nexmo":
                return new NexmoFactory();
            case "push-firebase":
                return new FirebaseFactory();
            case "push-OneSignal":
                return new OneSignalFactory();
            default:
                throw new IllegalArgumentException("Combinacion no soportada");
        }
    }
    
}
