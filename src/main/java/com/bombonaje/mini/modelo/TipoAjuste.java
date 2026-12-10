package com.bombonaje.mini.modelo;

/** Una regla de tarifa sube el precio base (recargo) o lo baja (descuento). */
public enum TipoAjuste {
    INCREMENTO("Recargo"),
    DESCUENTO("Descuento");

    private final String etiqueta;

    TipoAjuste(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
