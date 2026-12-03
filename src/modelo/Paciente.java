package modelo;

/**
 * Representa a un paciente registrado en el hospital junto con su expediente clinico.
 */
// HERENCIA: Paciente extiende de Persona (Nivel 2)
public class Paciente extends Persona {
    protected String curp;
    // COMPOSICION: El Paciente crea y controla el ciclo de vida de su ExpedienteClinico
    protected ExpedienteClinico expediente;

    /**
     * Crea un paciente y genera automaticamente su expediente clinico.
     */
    public Paciente(String id, String nombre, String telefono, String curp, String tipoSangre) {
        super(id, nombre, telefono);
        this.curp = curp;
        this.expediente = new ExpedienteClinico("EXP-" + id, tipoSangre);
    }

    public String getCurp() { return curp; }
    public ExpedienteClinico getExpediente() { return expediente; }

    /**
     * Devuelve el resumen del paciente con su CURP y folio de expediente.
     * @return texto con los datos del paciente
     */
    // POLIMORFISMO: Sobreescritura de obtenerResumenRol()
    @Override
    public String obtenerResumenRol() {
        return "Paciente: " + nombre + " | CURP: " + curp + " | Expediente: " + expediente.getFolio();
    }
}
