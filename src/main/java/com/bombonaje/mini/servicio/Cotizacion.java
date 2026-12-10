package com.bombonaje.mini.servicio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

/** Valor calculado (no se guarda): precio de cada noche, subtotal, impuesto (IGV) y total de una estadía. */
public record Cotizacion(List<PrecioNoche> noches, BigDecimal subtotal, BigDecimal impuesto, BigDecimal total) {

    /** Precio de una noche y el nombre de la regla que lo definió (null si se cobró el precio base). */
    public record PrecioNoche(LocalDate fecha, BigDecimal precio, String reglaAplicada) {
    }

    public static Cotizacion de(List<PrecioNoche> noches, BigDecimal porcentajeImpuesto) {
        BigDecimal subtotal = noches.stream().map(PrecioNoche::precio).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal impuesto = subtotal.multiply(porcentajeImpuesto).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return new Cotizacion(List.copyOf(noches), subtotal, impuesto, subtotal.add(impuesto));
    }
}
