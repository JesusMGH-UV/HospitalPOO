package modelo;

import interfaz.Facturable;

/**
 * Representa una consulta medica entre un paciente y un medico especialista.
 */
// ASOCIACION: Vincula a un Paciente con un MedicoEspecialista
public class ConsultaMedica implements Facturable {
    public static final double TARIFA_BASE = 650.0;
    public static final double IVA = 0.16;

    protected String folioConsulta;
    protected Paciente paciente;
    protected MedicoEspecialista medico;
    protected String diagnostico;

    /**
     * Crea una consulta medica y registra la nota en el expediente del paciente.
     */
    public ConsultaMedica(String folioConsulta, Paciente paciente, MedicoEspecialista medico, String diagnostico) {
        this.folioConsulta = folioConsulta;
        this.paciente = paciente;
        this.medico = medico;
        this.diagnostico = diagnostico;
        this.paciente.getExpediente().agregarNota("Consulta " + folioConsulta + ": " + diagnostico);
    }

    public String getFolioConsulta() { return folioConsulta; }
    public Paciente getPaciente() { return paciente; }
    public MedicoEspecialista getMedico() { return medico; }
    public String getDiagnostico() { return diagnostico; }

    /**
     * Calcula el costo total de la consulta aplicando IVA.
     * @return monto total a pagar
     */
    @Override
    public double calcularCosto() {
        return TARIFA_BASE * (1 + IVA);
    }

    /**
     * Genera el detalle de cobro de la consulta.
     * @return texto con folio, paciente, medico y total
     */
    @Override
    public String generarDetalleCobro() {
        return "Consulta " + folioConsulta + " | Paciente: " + paciente.getNombre()
                + " | Medico: " + medico.getNombre()
                + " | Total: $" + String.format("%.2f", calcularCosto());
    }
}
