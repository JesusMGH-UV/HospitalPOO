package modelo;

/**
 * Clase abstracta intermedia para los distintos perfiles de personal medico.
 */
// HERENCIA: PersonalMedico extiende de Persona (Nivel 2)
public abstract class PersonalMedico extends Persona {
    protected String cedulaProfesional;
    protected double salarioBase;

    /**
     * Constructor base para el personal medico del hospital.
     */
    public PersonalMedico(String id, String nombre, String telefono, String cedulaProfesional, double salarioBase) {
        super(id, nombre, telefono);
        this.cedulaProfesional = cedulaProfesional;
        this.salarioBase = salarioBase;
    }

    public String getCedulaProfesional() { return cedulaProfesional; }
    public double getSalarioBase() { return salarioBase; }

    /**
     * Calcula el salario total de acuerdo con las reglas de cada puesto.
     * @return salario total calculado
     */
    public abstract double calcularSalario();
}
