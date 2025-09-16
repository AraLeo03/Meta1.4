/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *  Clase de cliente principal
 * @author Dell
 */
public class SistemaNotificaciones {
    private NotificacionFactory factory;
    private Notificador notificador;
    private Configurador configurador;
    private Plantilla plantilla;
    
    public SistemaNotificaciones(NotificacionFactory factory){
        this.factory = factory;
    }
    
    public void inicializar(){
        this.notificador = factory.crearNotificacion();
        this.configurador = factory.crearConfigurador();
        this.plantilla = factory.crearPlantilla();
    }
    
    public void configurarSistema(String[] parametros){
        configurador.configurar(parametros);
        System.out.println("Configuracion: " + configurador.obtenerConfiguracion());
    }
    
    public void enviarNotificacion(String destinatario, String mensaje){
        if(notificador.verificarConexion()){
            String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
            notificador.enviar(destinatario, mensajeFormateado);
        }else{
            System.out.println("Error: No hay conexion con el proveedor");
        }
    }
    
    public void probarPlantilla(String mensaje){
        plantilla.setEstilo("urgente");
        String resultado = plantilla.aplicarPlantilla(mensaje);
        System.out.println("Plantilla aplicada: " + resultado);
    }
    
}
