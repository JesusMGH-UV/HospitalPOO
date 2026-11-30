package modelo;

import interfaz.Facturable;

/**
 * Representa un estudio clinico de laboratorio para un paciente.
 */
// INTERFAZ: EstudioLaboratorio implementa Facturable
public class EstudioLaboratorio implements Facturable {
    public static final double CARGO_URGENCIA = 350.0;
    public static final double IVA = 0.16;

    protected String folioEstudio;
    protected Paciente paciente;
    protected String tipoEstudio;
    protected double costoBase;
    protected boolean urgente;

    /**
     * Crea un estudio de laboratorio y lo registra en el expediente del paciente.
     */
    public EstudioLaboratorio(String folioEstudio, Paciente paciente, String tipoEstudio,
                              double costoBase, boolean urgente) {
        this.folioEstudio = folioEstudio;
        this.paciente = paciente;
        this.tipoEstudio = tipoEstudio;
        this.costoBase = Math.max(0.0, costoBase);
        this.urgente = urgente;
        this.paciente.getExpediente().agregarNota(
                "Estudio Lab " + folioEstudio + " (" + tipoEstudio + ")" + (urgente ? " [URGENTE]" : "")
        );
    }

    public String getFolioEstudio() { return folioEstudio; }
    public Paciente getPaciente() { return paciente; }
    public String getTipoEstudio() { return tipoEstudio; }
    public double getCostoBase() { return costoBase; }
    public boolean isUrgente() { return urgente; }

    /**
     * Calcula el costo total del estudio con cargo de urgencia (si aplica) e IVA.
     * @return costo final a pagar
     */
    // POLIMORFISMO: calculo de costo distinto al de ConsultaMedica
    @Override
    public double calcularCosto() {
        double subtotal = costoBase + (urgente ? CARGO_URGENCIA : 0.0);
        return subtotal * (1 + IVA);
    }

    /**
     * Genera el detalle del cobro del estudio.
     * @return texto con la informacion del cobro
     */
    @Override
    public String generarDetalleCobro() {
        String prioridad = urgente ? "Urgente" : "Estándar";
        return "Estudio " + folioEstudio + " (" + tipoEstudio + " - " + prioridad + ") | Paciente: "
                + paciente.getNombre() + " | Total: $" + String.format("%.2f", calcularCosto());
    }
}