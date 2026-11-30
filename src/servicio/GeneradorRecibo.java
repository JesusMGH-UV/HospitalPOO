package servicio;

import interfaz.Facturable;
import java.util.List;

/**
 * Clase auxiliar para imprimir recibos y estados de cuenta de servicios facturables.
 */
// DEPENDENCIA: GeneradorRecibo usa objetos Facturable solo como parametro en sus metodos
public class GeneradorRecibo {

    /**
     * Genera un recibo en texto para un servicio individual.
     * @param servicio servicio que implementa Facturable
     * @return recibo formateado
     */
    public String generarReciboTexto(Facturable servicio) {
        return "--------------------------------------------------\n"
                + "RECIBO HOSPITALPOO\n"
                + servicio.generarDetalleCobro() + "\n"
                + "--------------------------------------------------";
    }

    /**
     * Imprime en consola el estado de cuenta de varios servicios y devuelve el total.
     * @param servicios lista de servicios facturables
     * @return total acumulado
     */
    public double imprimirEstadoDeCuenta(List<Facturable> servicios) {
        double total = 0.0;
        System.out.println("========== ESTADO DE CUENTA CONSOLIDADO ==========");
        for (Facturable servicio : servicios) {
            System.out.println("- " + servicio.generarDetalleCobro());
            total += servicio.calcularCosto();
        }
        System.out.println("TOTAL A PAGAR: $" + String.format("%.2f", total));
        System.out.println("==================================================");
        return total;
    }
}