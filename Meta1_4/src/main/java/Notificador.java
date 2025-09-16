/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author Dell
 */
public interface Notificador {
    void enviar(String destinatario, String mensaje);
    boolean verificarConexion();
    
}
