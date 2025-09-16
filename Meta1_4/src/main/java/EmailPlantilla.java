/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class EmailPlantilla implements Plantilla{
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        if("urgente".equalsIgnoreCase(estilo)){
            return "[URGENTE] " + mensaje;
        }
        return "[NORMAL] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
    
    
}
