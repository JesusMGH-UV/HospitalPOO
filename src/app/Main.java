package app;

import excepciones.HospitalException;
import interfaz.Facturable;
import modelo.ConsultaMedica;
import modelo.Enfermero;
import modelo.EstudioLaboratorio;
import modelo.MedicoEspecialista;
import modelo.Paciente;
import modelo.Persona;
import modelo.PersonalMedico;
import servicio.GeneradorRecibo;
import servicio.HospitalServicio;

import java.util.List;
import java.util.Scanner;

/**
 * Clase principal con el menu interactivo en consola para gestionar el hospital.
 */
public class Main {

    /**
     * Punto de entrada de la aplicacion HospitalPOO.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HospitalServicio servicio = new HospitalServicio();
        GeneradorRecibo generadorRecibo = new GeneradorRecibo();

        servicio.cargarDatosIniciales();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opcion: ");
            System.out.println();

            switch (opcion) {
                case 1 -> registrarPaciente(scanner, servicio);
                case 2 -> registrarPersonalMedico(scanner, servicio);
                case 3 -> mostrarDirectorioActivo(servicio);
                case 4 -> mostrarNominaPolimorfica(servicio);
                case 5 -> registrarServicioMedico(scanner, servicio, generadorRecibo);
                case 6 -> mostrarEstadoDeCuenta(servicio, generadorRecibo);
                case 7 -> consultarExpediente(scanner, servicio);
                case 8 -> actualizarRegistro(scanner, servicio);
                case 9 -> darDeBajaPersona(scanner, servicio);
                case 10 -> cancelarConsulta(scanner, servicio);
                case 0 -> System.out.println("Saliendo del sistema HospitalPOO...");
                default -> System.out.println("Opcion no valida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n================ SISTEMA HOSPITALPOO ================");
        System.out.println("1. Registrar paciente (RF-01)");
        System.out.println("2. Registrar personal medico (RF-02)");
        System.out.println("3. Consultar directorio activo - Polimorfismo (RF-03)");
        System.out.println("4. Calcular nomina de personal - Polimorfismo (RF-04)");
        System.out.println("5. Registrar consulta o estudio de laboratorio (RF-05)");
        System.out.println("6. Emitir estado de cuenta consolidado (RF-06)");
        System.out.println("7. Consultar expediente clinico de paciente (RF-07)");
        System.out.println("8. Actualizar telefono o datos operativos (RF-08)");
        System.out.println("9. Dar de baja logica a una persona (RF-09)");
        System.out.println("10. Cancelar consulta medica por folio (RF-10)");
        System.out.println("0. Salir");
        System.out.println("=====================================================");
    }

    private static void registrarPaciente(Scanner scanner, HospitalServicio servicio) {
        System.out.println("--- ALTA DE PACIENTE ---");
        String id = leerTexto(scanner, "ID (ej. PAC-03): ");
        String nombre = leerTexto(scanner, "Nombre completo: ");
        String telefono = leerTexto(scanner, "Telefono: ");
        String curp = leerTexto(scanner, "CURP: ");
        String tipoSangre = leerTexto(scanner, "Tipo de sangre (ej. O+): ");

        try {
            Paciente nuevo = new Paciente(id, nombre, telefono, curp, tipoSangre);
            servicio.registrarPersona(nuevo);
            System.out.println("Paciente registrado con exito. Expediente creado: " + nuevo.getExpediente().getFolio());
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registrarPersonalMedico(Scanner scanner, HospitalServicio servicio) {
        System.out.println("--- ALTA DE PERSONAL MEDICO ---");
        System.out.println("1. Medico Especialista");
        System.out.println("2. Enfermero");
        int tipo = leerEntero(scanner, "Tipo de personal: ");

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo de personal no valido.");
            return;
        }

        String id = leerTexto(scanner, "ID (ej. MED-02 o ENF-02): ");
        String nombre = leerTexto(scanner, "Nombre completo: ");
        String telefono = leerTexto(scanner, "Telefono: ");
        String cedula = leerTexto(scanner, "Cedula profesional: ");
        double salarioBase = leerDecimal(scanner, "Salario base: ");

        try {
            if (tipo == 1) {
                String especialidad = leerTexto(scanner, "Especialidad: ");
                int guardias = leerEntero(scanner, "Guardias realizadas: ");
                MedicoEspecialista medico = new MedicoEspecialista(
                        id, nombre, telefono, cedula, salarioBase, especialidad, guardias);
                servicio.registrarPersona(medico);
                System.out.println("Medico especialista registrado correctamente.");
            } else {
                String area = leerTexto(scanner, "Area asignada: ");
                int horasExtra = leerEntero(scanner, "Horas extra: ");
                String respNocturno = leerTexto(scanner, "Turno nocturno? (s/n): ");
                boolean nocturno = respNocturno.equalsIgnoreCase("s");
                Enfermero enfermero = new Enfermero(
                        id, nombre, telefono, cedula, salarioBase, area, horasExtra, nocturno);
                servicio.registrarPersona(enfermero);
                System.out.println("Enfermero registrado correctamente.");
            }
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void mostrarDirectorioActivo(HospitalServicio servicio) {
        System.out.println("--- DIRECTORIO ACTIVO (POLIMORFISMO EN PERSONA) ---");
        List<Persona> activas = servicio.obtenerPersonasActivas();
        if (activas.isEmpty()) {
            System.out.println("No hay registros activos.");
            return;
        }
        for (Persona p : activas) {
            System.out.println("[" + p.getId() + "] " + p.obtenerResumenRol());
        }
    }

    private static void mostrarNominaPolimorfica(HospitalServicio servicio) {
        System.out.println("--- NOMINA DE PERSONAL MEDICO (POLIMORFISMO) ---");
        List<PersonalMedico> personal = servicio.obtenerPersonalMedicoActivo();
        if (personal.isEmpty()) {
            System.out.println("No hay personal medico activo.");
            return;
        }
        double totalNomina = 0.0;
        for (PersonalMedico pm : personal) {
            double salario = pm.calcularSalario();
            System.out.println("- [" + pm.getId() + "] " + pm.getNombre()
                    + " | Cedula: " + pm.getCedulaProfesional()
                    + " | Salario calculado: $" + String.format("%.2f", salario));
            totalNomina += salario;
        }
        System.out.println("TOTAL NOMINA HOSPITALARIA: $" + String.format("%.2f", totalNomina));
    }

    private static void registrarServicioMedico(Scanner scanner, HospitalServicio servicio,
                                                GeneradorRecibo generadorRecibo) {
        System.out.println("--- REGISTRO DE SERVICIO MEDICO ---");
        System.out.println("1. Consulta Medica");
        System.out.println("2. Estudio de Laboratorio");
        int tipo = leerEntero(scanner, "Tipo de servicio: ");

        try {
            if (tipo == 1) {
                String folio = leerTexto(scanner, "Folio de consulta (ej. CON-101): ");
                String idPaciente = leerTexto(scanner, "ID del paciente: ");
                String idMedico = leerTexto(scanner, "ID del medico especialista: ");
                String diagnostico = leerTexto(scanner, "Diagnostico o motivo: ");

                ConsultaMedica consulta = servicio.registrarConsulta(folio, idPaciente, idMedico, diagnostico);
                System.out.println("Consulta registrada exitosamente.");
                System.out.println(generadorRecibo.generarReciboTexto(consulta));
            } else if (tipo == 2) {
                String folio = leerTexto(scanner, "Folio del estudio (ej. LAB-201): ");
                String idPaciente = leerTexto(scanner, "ID del paciente: ");
                String tipoEstudio = leerTexto(scanner, "Nombre del estudio: ");
                double costoBase = leerDecimal(scanner, "Costo base: ");
                boolean urgente = leerTexto(scanner, "Es urgente? (s/n): ").equalsIgnoreCase("s");

                EstudioLaboratorio estudio = servicio.registrarEstudio(
                        folio, idPaciente, tipoEstudio, costoBase, urgente);
                System.out.println("Estudio registrado exitosamente.");
                System.out.println(generadorRecibo.generarReciboTexto(estudio));
            } else {
                System.out.println("Tipo de servicio no valido.");
            }
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void mostrarEstadoDeCuenta(HospitalServicio servicio, GeneradorRecibo generadorRecibo) {
        List<Facturable> servicios = servicio.obtenerServiciosFacturables();
        if (servicios.isEmpty()) {
            System.out.println("No hay servicios facturables registrados.");
            return;
        }
        generadorRecibo.imprimirEstadoDeCuenta(servicios);
    }

    private static void consultarExpediente(Scanner scanner, HospitalServicio servicio) {
        System.out.println("--- CONSULTA DE EXPEDIENTE CLINICO ---");
        String idPaciente = leerTexto(scanner, "ID del paciente: ");
        Persona p = servicio.buscarPersonaPorId(idPaciente);

        if (p == null || !(p instanceof Paciente)) {
            System.out.println("No se encontro un paciente con ese ID.");
            return;
        }

        Paciente paciente = (Paciente) p;
        System.out.println("Paciente: " + paciente.getNombre() + " | Estado activo: " + paciente.isActivo());
        System.out.println("Folio expediente: " + paciente.getExpediente().getFolio()
                + " | Tipo de sangre: " + paciente.getExpediente().getTipoSangre());
        List<String> notas = paciente.getExpediente().getNotasMedicas();

        if (notas.isEmpty()) {
            System.out.println("Sin notas medicas registradas.");
        } else {
            System.out.println("Historial de notas:");
            for (String nota : notas) {
                System.out.println("  * " + nota);
            }
        }
    }

    private static void actualizarRegistro(Scanner scanner, HospitalServicio servicio) {
        System.out.println("--- ACTUALIZAR DATOS ---");
        System.out.println("1. Actualizar telefono de una persona");
        System.out.println("2. Actualizar guardias (Medico) u horas extra (Enfermero)");
        int subOpcion = leerEntero(scanner, "Seleccione que desea actualizar: ");

        try {
            if (subOpcion == 1) {
                String id = leerTexto(scanner, "ID de la persona: ");
                String telefono = leerTexto(scanner, "Nuevo telefono: ");
                servicio.actualizarTelefono(id, telefono);
                System.out.println("Telefono actualizado correctamente.");
            } else if (subOpcion == 2) {
                String id = leerTexto(scanner, "ID del personal medico: ");
                int cantidad = leerEntero(scanner, "Nueva cantidad (guardias u horas extra): ");
                servicio.actualizarOperativoPersonal(id, cantidad);
                System.out.println("Datos operativos actualizados correctamente.");
            } else {
                System.out.println("Opcion no valida.");
            }
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void darDeBajaPersona(Scanner scanner, HospitalServicio servicio) {
        System.out.println("--- BAJA LOGICA DE PERSONA ---");
        String id = leerTexto(scanner, "ID del registro a dar de baja: ");
        try {
            servicio.darDeBajaLogica(id);
            System.out.println("Baja logica aplicada correctamente al registro " + id + ".");
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelarConsulta(Scanner scanner, HospitalServicio servicio) {
        System.out.println("--- CANCELAR CONSULTA MEDICA ---");
        String folio = leerTexto(scanner, "Folio de la consulta a cancelar (ej. CON-100): ");
        try {
            servicio.cancelarConsulta(folio);
            System.out.println("Consulta " + folio + " cancelada y eliminada del registro.");
        } catch (HospitalException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String leerTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDecimal(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero valido.");
            }
        }
    }
}
