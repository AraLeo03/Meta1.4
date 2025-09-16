/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class TwilioFactory implements NotificacionFactory{

    @Override
    public Notificador crearNotificacion() {
        return new TwilioNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new TwilioConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new SmsPlantilla();
    }
    
}
