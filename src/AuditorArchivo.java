import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
//Suscriptor concreto encargado únicamente de guardar la bitácora en un archivo de texto
public class AuditorArchivo implements OyenteAuditoria{
    private final String rutaArchivo;
    public AuditorArchivo(String rutaArchivo){
        this.rutaArchivo = rutaArchivo;
    }
    //Se ejecuta automáticamente y agrega una nueva línea al archivo sin borrar lo anterior
    @Override
    public void actualizar(String operacion, String detalle){
        //El parámetro 'true' en FileWriter activa el modo append (agregar al final)
        try(PrintWriter escritor = new PrintWriter(new FileWriter(rutaArchivo, true))){
            escritor.println("[AUDITORÍA ARCHIVO] [" +operacion+ "] " +detalle);
        }catch (IOException e){
            System.err.println("Error al escribir en el archivo de auditoría: " +e.getMessage());
        }
    }
}