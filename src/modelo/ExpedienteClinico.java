package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Almacena el historial medico y datos clinicos basicos de un paciente.
 */
public class ExpedienteClinico {
    protected String folio;
    protected String tipoSangre;
    protected List<String> notasMedicas;

    /**
     * Crea un expediente clinico vacio con folio y tipo de sangre.
     */
    public ExpedienteClinico(String folio, String tipoSangre) {
        this.folio = folio;
        this.tipoSangre = tipoSangre;
        this.notasMedicas = new ArrayList<>();
    }

    /**
     * Agrega una nueva nota medica al historial del expediente.
     * @param nota texto de la consulta o estudio realizado
     */
    public void agregarNota(String nota) {
        notasMedicas.add(nota);
    }

    public String getFolio() { return folio; }
    public String getTipoSangre() { return tipoSangre; }
    public List<String> getNotasMedicas() { return notasMedicas; }
}
