/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class TwilioConfigurador implements Configurador{
    private String accountSid;
    private String authToken;

    @Override
    public void configurar(String[] parametros) {
        this.accountSid = parametros[0];
        this.authToken = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Twilio - Account SID: " + accountSid + ", Auth Token: " + authToken;
    }
    
}
