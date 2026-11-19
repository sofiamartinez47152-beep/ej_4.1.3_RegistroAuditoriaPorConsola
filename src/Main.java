public class Main {
    public static void main(String[] args){
        //Creamos el sistema central de empleados (Notificador)
        GestorEmpleados gestor = new GestorEmpleados();
        //Creamos los módulos de auditoría (Suscriptores)
        OyenteAuditoria auditorConsola = new AuditorConsola();
        OyenteAuditoria auditorArchivo = new AuditorArchivo("bitacora_auditoria.txt");
        //Suscribimos ambos auditores al gestor
        gestor.suscribir(auditorConsola);
        gestor.suscribir(auditorArchivo);
        //Ejecutamos operaciones: se registran en consola Y en el archivo simultáneamente
        gestor.altaEmpleado("Lucía Gómez", "Desarrolladora Junior");
        gestor.modificarEmpleado("Lucía Gómez", "Desarrolladora Semi-Senior");
        //Desuscribimos el auditor de consola dinámicamente durante la ejecución
        System.out.println("\nDesuscribiendo Auditor de Consola...");
        gestor.desuscribir(auditorConsola);
        //Nueva operación: ya no sale en consola, pero SÍ se guarda en bitacora_auditoria.txt
        gestor.bajaEmpleado("Lucía Gómez");
        System.out.println("\nEjecución finalizada. Revisá el archivo 'bitacora_auditoria.txt' en la raíz de tu proyecto.");
    }
}