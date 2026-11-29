package modelo;

public class MedicoEspecialista extends PersonalMedico {
    public static final double BONO_POR_GUARDIA = 1200.0;
    protected String especialidad;
    protected int guardiasRealizadas;

    public MedicoEspecialista(String id, String nombre, String telefono, String cedula,
                              double salarioBase, String especialidad, int guardiasRealizadas) {
        super(id, nombre, telefono, cedula, salarioBase);
        this.especialidad = especialidad;
        this.guardiasRealizadas = guardiasRealizadas;
    }

    public String getEspecialidad() { return especialidad; }

    @Override
    public double calcularSalario() {
        return salarioBase + (guardiasRealizadas * BONO_POR_GUARDIA);
    }

    @Override
    public String obtenerResumenRol() {
        return "Médico Especialista (" + especialidad + "): Dr. " + nombre + " | Salario: $" + calcularSalario();
    }
}