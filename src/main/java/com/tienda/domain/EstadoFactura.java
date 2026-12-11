package com.tienda.domain;

//Semana 12: estados posibles de una factura (iguales al ENUM de la tabla factura)
/**
 *
 * @author jjtijerino
 */
public enum EstadoFactura {
    Activa("Activa"),
    Pagada("Pagada"),
    Anulada("Anulada");

    private final String valorBD;

    EstadoFactura(String valorBD) {
        this.valorBD = valorBD;
    }

    public String getValorBD() {
        return valorBD;
    }
}
