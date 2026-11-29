package servicio;

import excepciones.HospitalException;
import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class HospitalServicio {

    private List<Persona> personas;
    private List<ConsultaMedica> consultas;

    public HospitalServicio() {
        this.personas = new ArrayList<>();
        this.consultas = new ArrayList<>();
    }

    public void registrarPersona(Persona persona) {
        personas.add(persona);
    }

    public void registrarConsulta(ConsultaMedica consulta) {
        consultas.add(consulta);
    }

    public void darDeBajaLogica(String id) throws HospitalException {
        for (Persona p : personas) {
            if (p.getId().equals(id)) {
                p.setActivo(false);
                return;
            }
        }
        throw new HospitalException("No se encontró registro con ID: " + id);
    }

    public List<Persona> getPersonas() { return personas; }
    public List<ConsultaMedica> getConsultas() { return consultas; }
}