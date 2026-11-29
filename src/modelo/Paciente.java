package modelo;

// HERENCIA: Paciente extiende de Persona
public class Paciente extends Persona {
    protected String curp;
    // COMPOSICIÓN: El Paciente crea y controla el ciclo de vida de su ExpedienteClinico
    protected ExpedienteClinico expediente;

    public Paciente(String id, String nombre, String telefono, String curp, String tipoSangre) {
        super(id, nombre, telefono);
        this.curp = curp;
        this.expediente = new ExpedienteClinico("EXP-" + id, tipoSangre);
    }

    public String getCurp() { return curp; }
    public ExpedienteClinico getExpediente() { return expediente; }

    // POLIMORFISMO: Sobreescritura de obtenerResumenRol()
    @Override
    public String obtenerResumenRol() {
        return "Paciente: " + nombre + " | CURP: " + curp + " | Expediente: " + expediente.getFolio();
    }
}