package com.tienda.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Semana 12: un elemento del carrito. No es una entidad: vive en la sesión del usuario
/**
 *
 * @author jjtijerino
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private Producto producto;
    private int cantidad;
    private BigDecimal precioHistorico;

    public BigDecimal getSubTotal() {
        return precioHistorico.multiply(BigDecimal.valueOf(cantidad));
    }
}
