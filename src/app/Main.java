package app;

import excepciones.HospitalException;
import interfaz.Facturable;
import modelo.*;
import servicio.HospitalServicio;

public class Main {
    public static void main(String[] args) {
        HospitalServicio servicio = new HospitalServicio();

        Paciente p1 = new Paciente("PAC-01", "Ana López", "921-111-2233", "LOAA950101MVZ", "O+");
        MedicoEspecialista m1 = new MedicoEspecialista("MED-01", "Carlos Ruiz", "921-444-5566",
                "CED-88912", 18000.0, "Cardiología", 4);

        servicio.registrarPersona(p1);
        servicio.registrarPersona(m1);

        ConsultaMedica c1 = new ConsultaMedica("CON-100", p1, m1, "Revisión de presión arterial");
        servicio.registrarConsulta(c1);

        System.out.println("=== DIRECTORIO HOSPITALARIO (POLIMORFISMO) ===");
        for (Persona persona : servicio.getPersonas()) {
            System.out.println(persona.obtenerResumenRol());
        }

        System.out.println("\n=== FACTURACIÓN (INTERFAZ FACTURABLE) ===");
        Facturable cobro = c1;
        System.out.println(cobro.generarDetalleCobro());

        try {
            servicio.darDeBajaLogica("PAC-01");
            System.out.println("\n=== BAJA LÓGICA VERIFICADA ===");
            System.out.println(p1.obtenerFichaBasica());
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}