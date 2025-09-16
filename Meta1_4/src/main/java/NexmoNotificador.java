/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class NexmoNotificador implements Notificador{

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Nexmo] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Nexmo");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Nexmo] Verificando conexion con API...");
        return true;
    }
    
}
