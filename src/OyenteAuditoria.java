//Contrato común: cualquier módulo de auditoría que quiera escuchar eventos del sistema de empleados debe implementar este metodo.
public interface OyenteAuditoria {
    void actualizar(String operacion, String detalle);
}