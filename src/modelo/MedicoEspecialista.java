package modelo;

/**
 * Representa a un medico especialista con pago adicional por guardias.
 */
// HERENCIA: Jerarquia de 3 niveles (Persona -> PersonalMedico -> MedicoEspecialista)
public class MedicoEspecialista extends PersonalMedico {
    public static final double BONO_POR_GUARDIA = 1200.0;
    protected String especialidad;
    protected int guardiasRealizadas;

    /**
     * Constructor de la clase MedicoEspecialista.
     */
    public MedicoEspecialista(String id, String nombre, String telefono, String cedula,
                              double salarioBase, String especialidad, int guardiasRealizadas) {
        super(id, nombre, telefono, cedula, salarioBase);
        this.especialidad = especialidad;
        this.guardiasRealizadas = Math.max(0, guardiasRealizadas);
    }

    public String getEspecialidad() { return especialidad; }
    public int getGuardiasRealizadas() { return guardiasRealizadas; }

    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public void setGuardiasRealizadas(int guardiasRealizadas) {
        this.guardiasRealizadas = Math.max(0, guardiasRealizadas);
    }

    /**
     * Calcula el salario sumando el bono por guardias realizadas.
     * @return salario total del medico
     */
    // POLIMORFISMO: Calculo salarial propio segun guardias
    @Override
    public double calcularSalario() {
        return salarioBase + (guardiasRealizadas * BONO_POR_GUARDIA);
    }

    /**
     * Devuelve el resumen del medico con su especialidad y salario.
     * @return texto con los datos del rol
     */
    @Override
    public String obtenerResumenRol() {
        return "Medico Especialista (" + especialidad + "): Dr. " + nombre
                + " | Guardias: " + guardiasRealizadas
                + " | Salario: $" + String.format("%.2f", calcularSalario());
    }
}
