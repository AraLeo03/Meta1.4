/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class OneSignalConfigurador implements Configurador{
    private String apiKey;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
    }

    @Override
    public String obtenerConfiguracion() {
        return "OneSignal - API Key: " + apiKey;
    }
    
}