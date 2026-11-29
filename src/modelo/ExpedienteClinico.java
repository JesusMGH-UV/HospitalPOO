package modelo;

import java.util.ArrayList;
import java.util.List;

public class ExpedienteClinico {
    protected String folio;
    protected String tipoSangre;
    protected List<String> notasMedicas;

    public ExpedienteClinico(String folio, String tipoSangre) {
        this.folio = folio;
        this.tipoSangre = tipoSangre;
        this.notasMedicas = new ArrayList<>();
    }

    public void agregarNota(String nota) {
        notasMedicas.add(nota);
    }

    public String getFolio() { return folio; }
    public String getTipoSangre() { return tipoSangre; }
    public List<String> getNotasMedicas() { return notasMedicas; }
}