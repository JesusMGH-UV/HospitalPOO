package modelo;

/**
 * Clase abstracta base que agrupa los atributos y metodos comunes
 * de pacientes y personal medico del hospital.
 */
// CLASE ABSTRACTA: Superclase base para todas las personas del hospital
public abstract class Persona {
    // ENCAPSULAMIENTO: Atributos protected accesibles por subclases y getters/setters
    protected String id;
    protected String nombre;
    protected String telefono;
    protected boolean activo;

    /**
     * Constructor base para inicializar una persona activa en el sistema.
     */
    public Persona(String id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.activo = true;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public boolean isActivo() { return activo; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setActivo(boolean activo) { this.activo = activo; }

    /**
     * Devuelve la ficha general de identificacion y estado de la persona.
     * @return texto con ID, nombre, telefono y estado activo
     */
    public String obtenerFichaBasica() {
        return "[" + id + "] " + nombre + " | Tel: " + telefono + " | Activo: " + activo;
    }

    /**
     * Devuelve el resumen especifico del rol segun cada subclase concreta.
     * @return resumen formateado del rol
     */
    public abstract String obtenerResumenRol();
}
