package servicio;

import excepciones.HospitalException;
import interfaz.Facturable;
import modelo.ConsultaMedica;
import modelo.Enfermero;
import modelo.EstudioLaboratorio;
import modelo.MedicoEspecialista;
import modelo.Paciente;
import modelo.Persona;
import modelo.PersonalMedico;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio principal que administra las colecciones, operaciones CRUD
 * y reglas de negocio del hospital.
 */
public class HospitalServicio {
    // AGREGACION: El servicio agrupa personas que existen de forma independiente
    private List<Persona> personas;
    private List<ConsultaMedica> consultas;
    private List<EstudioLaboratorio> estudios;

    /**
     * Inicializa las listas del servicio hospitalario.
     */
    public HospitalServicio() {
        this.personas = new ArrayList<>();
        this.consultas = new ArrayList<>();
        this.estudios = new ArrayList<>();
    }

    /**
     * Precarga registros de ejemplo para probar el sistema desde el inicio.
     */
    public void cargarDatosIniciales() {
        try {
            Paciente p1 = new Paciente("PAC-01", "Ana Lopez", "921-111-2233", "LOAA950101MVZ", "O+");
            Paciente p2 = new Paciente("PAC-02", "Luis Mendez", "921-222-3344", "MELU900512HVZ", "A+");
            MedicoEspecialista m1 = new MedicoEspecialista("MED-01", "Carlos Ruiz", "921-444-5566",
                    "CED-88912", 18000.0, "Cardiologia", 4);
            Enfermero e1 = new Enfermero("ENF-01", "Sofia Torres", "921-777-8899",
                    "CED-55410", 11500.0, "Urgencias", 6, true);

            registrarPersona(p1);
            registrarPersona(p2);
            registrarPersona(m1);
            registrarPersona(e1);

            registrarConsulta("CON-100", "PAC-01", "MED-01", "Revision de presion arterial");
            registrarEstudio("LAB-200", "PAC-01", "Biometria Hematica", 480.0, true);
        } catch (HospitalException e) {
            System.out.println("Aviso al cargar datos iniciales: " + e.getMessage());
        }
    }

    /**
     * Busca una persona por su ID sin distinguir mayusculas o minusculas.
     * @param id identificador a buscar
     * @return objeto Persona o null si no existe
     */
    public Persona buscarPersonaPorId(String id) {
        for (Persona p : personas) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Busca un paciente activo por ID o lanza excepcion si no es valido.
     * @param id identificador del paciente
     * @return objeto Paciente activo
     */
    public Paciente buscarPacienteActivo(String id) throws HospitalException {
        Persona p = buscarPersonaPorId(id);
        if (p == null || !(p instanceof Paciente)) {
            throw new HospitalException("No existe un paciente registrado con el ID: " + id);
        }
        if (!p.isActivo()) {
            throw new HospitalException("El paciente " + id + " se encuentra dado de baja.");
        }
        return (Paciente) p;
    }

    /**
     * Busca un medico especialista activo por ID o lanza excepcion si no es valido.
     * @param id identificador del medico
     * @return objeto MedicoEspecialista activo
     */
    public MedicoEspecialista buscarMedicoActivo(String id) throws HospitalException {
        Persona p = buscarPersonaPorId(id);
        if (p == null || !(p instanceof MedicoEspecialista)) {
            throw new HospitalException("No existe un medico especialista con el ID: " + id);
        }
        if (!p.isActivo()) {
            throw new HospitalException("El medico " + id + " se encuentra inactivo.");
        }
        return (MedicoEspecialista) p;
    }

    /**
     * Registra una nueva persona validando que el ID no este repetido.
     * @param persona paciente o personal medico a registrar
     */
    public void registrarPersona(Persona persona) throws HospitalException {
        if (buscarPersonaPorId(persona.getId()) != null) {
            throw new HospitalException("Ya existe un registro con el ID: " + persona.getId());
        }
        personas.add(persona);
    }

    /**
     * Registra una nueva consulta medica validando folio, paciente y medico activos.
     * @return consulta medica creada
     */
    public ConsultaMedica registrarConsulta(String folio, String idPaciente, String idMedico,
                                            String diagnostico) throws HospitalException {
        for (ConsultaMedica c : consultas) {
            if (c.getFolioConsulta().equalsIgnoreCase(folio)) {
                throw new HospitalException("Ya existe una consulta con el folio: " + folio);
            }
        }
        Paciente paciente = buscarPacienteActivo(idPaciente);
        MedicoEspecialista medico = buscarMedicoActivo(idMedico);
        ConsultaMedica consulta = new ConsultaMedica(folio, paciente, medico, diagnostico);
        consultas.add(consulta);
        return consulta;
    }

    /**
     * Registra un estudio de laboratorio asociado a un paciente activo.
     * @return estudio de laboratorio creado
     */
    public EstudioLaboratorio registrarEstudio(String folio, String idPaciente, String tipoEstudio,
                                               double costoBase, boolean urgente) throws HospitalException {
        for (EstudioLaboratorio e : estudios) {
            if (e.getFolioEstudio().equalsIgnoreCase(folio)) {
                throw new HospitalException("Ya existe un estudio con el folio: " + folio);
            }
        }
        Paciente paciente = buscarPacienteActivo(idPaciente);
        EstudioLaboratorio estudio = new EstudioLaboratorio(folio, paciente, tipoEstudio, costoBase, urgente);
        estudios.add(estudio);
        return estudio;
    }

    /**
     * Devuelve la lista de todas las personas activas (para consulta polimorfica).
     * @return lista de Persona activa
     */
    public List<Persona> obtenerPersonasActivas() {
        List<Persona> activas = new ArrayList<>();
        for (Persona p : personas) {
            if (p.isActivo()) {
                activas.add(p);
            }
        }
        return activas;
    }

    /**
     * Devuelve la lista del personal medico activo (para calculo polimorfico de nomina).
     * @return lista de PersonalMedico activo
     */
    public List<PersonalMedico> obtenerPersonalMedicoActivo() {
        List<PersonalMedico> personal = new ArrayList<>();
        for (Persona p : personas) {
            if (p.isActivo() && p instanceof PersonalMedico) {
                personal.add((PersonalMedico) p);
            }
        }
        return personal;
    }

    /**
     * Reune consultas y estudios en una sola lista polimorfica de tipo Facturable.
     * @return lista combinada de servicios facturables
     */
    public List<Facturable> obtenerServiciosFacturables() {
        List<Facturable> servicios = new ArrayList<>();
        servicios.addAll(consultas);
        servicios.addAll(estudios);
        return servicios;
    }

    /**
     * Actualiza el telefono de una persona activa.
     * @param id identificador de la persona
     * @param nuevoTelefono telefono actualizado
     */
    public void actualizarTelefono(String id, String nuevoTelefono) throws HospitalException {
        Persona p = buscarPersonaPorId(id);
        if (p == null) {
            throw new HospitalException("No se encontro registro con ID: " + id);
        }
        if (!p.isActivo()) {
            throw new HospitalException("No se puede modificar un registro dado de baja.");
        }
        p.setTelefono(nuevoTelefono);
    }

    /**
     * Actualiza guardias (en MedicoEspecialista) u horas extra (en Enfermero).
     * @param id identificador del personal medico
     * @param cantidad nueva cantidad de guardias u horas extra
     */
    public void actualizarOperativoPersonal(String id, int cantidad) throws HospitalException {
        Persona p = buscarPersonaPorId(id);
        if (p == null || !(p instanceof PersonalMedico)) {
            throw new HospitalException("No existe personal medico con el ID: " + id);
        }
        if (!p.isActivo()) {
            throw new HospitalException("El personal medico esta inactivo.");
        }
        if (p instanceof MedicoEspecialista) {
            ((MedicoEspecialista) p).setGuardiasRealizadas(cantidad);
        } else if (p instanceof Enfermero) {
            ((Enfermero) p).setHorasExtra(cantidad);
        }
    }

    /**
     * Aplica baja logica a una persona respetando la regla de negocio de citas pendientes.
     * @param id identificador del registro a inactivar
     */
    // BAJA LOGICA: Conserva el expediente clinico sin eliminar fisicamente al paciente
    public void darDeBajaLogica(String id) throws HospitalException {
        Persona p = buscarPersonaPorId(id);
        if (p == null) {
            throw new HospitalException("No se encontro registro con ID: " + id);
        }
        if (!p.isActivo()) {
            throw new HospitalException("El registro " + id + " ya estaba dado de baja.");
        }
        if (p instanceof MedicoEspecialista) {
            for (ConsultaMedica c : consultas) {
                if (c.getMedico().getId().equalsIgnoreCase(id)) {
                    throw new HospitalException(
                            "Regla de negocio: no se puede dar de baja al medico " + id
                                    + " porque tiene la consulta pendiente " + c.getFolioConsulta() + "."
                    );
                }
            }
        }
        p.setActivo(false);
    }

    /**
     * Elimina fisicamente una consulta pendiente de la coleccion usando su folio.
     * @param folio folio de la consulta a cancelar
     */
    public void cancelarConsulta(String folio) throws HospitalException {
        for (int i = 0; i < consultas.size(); i++) {
            if (consultas.get(i).getFolioConsulta().equalsIgnoreCase(folio)) {
                consultas.remove(i);
                return;
            }
        }
        throw new HospitalException("No se encontro una consulta con el folio: " + folio);
    }

    public List<Persona> getPersonas() { return personas; }
    public List<ConsultaMedica> getConsultas() { return consultas; }
    public List<EstudioLaboratorio> getEstudios() { return estudios; }
}
