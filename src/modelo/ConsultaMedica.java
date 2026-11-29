package modelo;

import interfaz.Facturable;

public class ConsultaMedica implements Facturable {
    public static final double TARIFA_BASE = 650.0;
    public static final double IVA = 0.16;

    protected String folioConsulta;
    protected Paciente paciente;
    protected MedicoEspecialista medico;
    protected String diagnostico;

    public ConsultaMedica(String folioConsulta, Paciente paciente, MedicoEspecialista medico, String diagnostico) {
        this.folioConsulta = folioConsulta;
        this.paciente = paciente;
        this.medico = medico;
        this.diagnostico = diagnostico;
        this.paciente.getExpediente().agregarNota("Consulta " + folioConsulta + ": " + diagnostico);
    }

    @Override
    public double calcularCosto() {
        return TARIFA_BASE * (1 + IVA);
    }

    @Override
    public String generarDetalleCobro() {
        return "Consulta " + folioConsulta + " | Paciente: " + paciente.getNombre()
                + " | Médico: " + medico.getNombre() + " | Total: $" + String.format("%.2f", calcularCosto());
    }
}