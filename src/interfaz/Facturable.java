package interfaz;

/**
 * Interfaz que define el contrato para los servicios hospitalarios que generan cobro.
 */
// INTERFAZ: Contrato para servicios hospitalarios que generan un cobro
public interface Facturable {

    /**
     * Calcula el costo total del servicio incluyendo impuestos o cargos aplicables.
     * @return monto total a pagar
     */
    double calcularCosto();

    /**
     * Genera una descripcion legible del cobro para mostrar en recibos.
     * @return texto con el detalle del servicio y su total
     */
    String generarDetalleCobro();
}
