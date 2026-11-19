//Suscriptor concreto encargado únicamente de mostrar las auditorías por consola
public class AuditorConsola implements OyenteAuditoria{
    //Se ejecuta automáticamente cuando GestorEmpleados dispara un evento
    @Override
    public void actualizar(String operacion, String detalle){
        System.out.println("[AUDITORÍA CONSOLA] [" +operacion+ "] " +detalle);
    }
}