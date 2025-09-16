/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class OneSignalNotificador implements Notificador{

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando Push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Notificacion Push enviada via OneSignal");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexion con servidor...");
        return true;
    }
    
}