package modelo;

/**
 * Clase para el personal de enfermeria del hospital.
 */
// HERENCIA: Enfermero extiende de PersonalMedico
public class Enfermero extends PersonalMedico {
    public static final double PAGO_HORA_EXTRA = 180.0;
    public static final double BONO_NOCTURNO = 1500.0;

    protected String areaAsignada;
    protected int horasExtra;
    protected boolean turnoNocturno;

    /**
     * Constructor de la clase Enfermero.
     */
    public Enfermero(String id, String nombre, String telefono, String cedulaProfesional,
                     double salarioBase, String areaAsignada, int horasExtra, boolean turnoNocturno) {
        super(id, nombre, telefono, cedulaProfesional, salarioBase);
        this.areaAsignada = areaAsignada;
        this.horasExtra = Math.max(0, horasExtra);
        this.turnoNocturno = turnoNocturno;
    }

    public String getAreaAsignada() { return areaAsignada; }
    public int getHorasExtra() { return horasExtra; }
    public boolean isTurnoNocturno() { return turnoNocturno; }

    public void setAreaAsignada(String areaAsignada) { this.areaAsignada = areaAsignada; }
    public void setHorasExtra(int horasExtra) { this.horasExtra = Math.max(0, horasExtra); }
    public void setTurnoNocturno(boolean turnoNocturno) { this.turnoNocturno = turnoNocturno; }

    /**
     * Calcula el salario total sumando horas extra y bono nocturno si aplica.
     * @return salario total del enfermero
     */
    // POLIMORFISMO: sobreescritura de calcularSalario() con reglas de enfermeria
    @Override
    public double calcularSalario() {
        double bonoTurno = turnoNocturno ? BONO_NOCTURNO : 0.0;
        return salarioBase + (horasExtra * PAGO_HORA_EXTRA) + bonoTurno;
    }

    /**
     * Devuelve un resumen con los datos del enfermero y su salario.
     * @return texto con el resumen del rol
     */
    @Override
    public String obtenerResumenRol() {
        String turno = turnoNocturno ? "Nocturno" : "Diurno";
        return "Enfermero (" + areaAsignada + " - " + turno + "): " + nombre
                + " | Salario: $" + String.format("%.2f", calcularSalario());
    }
}