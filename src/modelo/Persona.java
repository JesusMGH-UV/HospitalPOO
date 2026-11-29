package modelo;

public abstract class Persona {

    protected String id;
    protected String nombre;
    protected String telefono;
    protected boolean activo;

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

    public String obtenerFichaBasica() {
        return "[" + id + "] " + nombre + " | Tel: " + telefono + " | Activo: " + activo;
    }

    public abstract String obtenerResumenRol();
}