package modelo;

public abstract class PersonalMedico extends Persona {
    protected String cedulaProfesional;
    protected double salarioBase;

    public PersonalMedico(String id, String nombre, String telefono, String cedulaProfesional, double salarioBase) {
        super(id, nombre, telefono);
        this.cedulaProfesional = cedulaProfesional;
        this.salarioBase = salarioBase;
    }

    public String getCedulaProfesional() { return cedulaProfesional; }
    public double getSalarioBase() { return salarioBase; }

    public abstract double calcularSalario();
}