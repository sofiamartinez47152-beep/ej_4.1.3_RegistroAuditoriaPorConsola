import java.util.ArrayList;
import java.util.List;

public class GestorEmpleados {
    //Lista privada de oyentes (auditores)
    private final List<OyenteAuditoria> oyentes;
    public GestorEmpleados(){
        this.oyentes = new ArrayList<>();
    }
    //Permite agregar un auditor dinámicamente en tiempo de ejecución
    public void suscribir(OyenteAuditoria oyente){
        if(oyente != null && !oyentes.contains(oyente)){
            oyentes.add(oyente);
        }
    }
    //Permite quitar un auditor dinámicamente en tiempo de ejecución
    public void desuscribir(OyenteAuditoria oyente){
        oyentes.remove(oyente);
    }
    //Recorre la lista y avisa a todos los auditores registrados al mismo tiempo
    private void notificarOyentes(String operacion, String detalle){
        for(OyenteAuditoria oyente : new ArrayList<>(oyentes)){
            oyente.actualizar(operacion, detalle);
        }
    }
    //Operaciones críticas de negocio (sin llamadas directas a consola ni archivos)
    public void altaEmpleado(String nombre, String puesto){
        //Lógica para guardar el empleado en base de datos o memoria
        notificarOyentes("ALTA", "Se registró al empleado " +nombre+ " en el puesto " +puesto);
    }
    public void modificarEmpleado(String nombre, String nuevoPuesto){
        //Lógica para actualizar los datos del empleado
        notificarOyentes("MODIFICACIÓN", "El empleado " +nombre+ " cambió al puesto " +nuevoPuesto);
    }
    public void bajaEmpleado(String nombre){
        //Lógica para dar de baja al empleado
        notificarOyentes("BAJA", "Se dio de baja al empleado " +nombre);
    }
}