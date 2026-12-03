package excepciones;

/**
 * Excepcion personalizada para errores de validacion y reglas de negocio del hospital.
 */
public class HospitalException extends Exception {

    /**
     * Crea una excepcion con un mensaje descriptivo del error.
     * @param mensaje descripcion del problema ocurrido
     */
    public HospitalException(String mensaje) {
        super(mensaje);
    }
}
