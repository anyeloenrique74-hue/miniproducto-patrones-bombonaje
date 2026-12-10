package com.bombonaje.mini.modelo.tarifa;

/** Tipos de regla de tarifa: cada uno tiene su criterio (estrategia), que crea FabricaCriterioTarifa. */
public enum TipoRegla {
    TEMPORADA("Temporada"),
    DIA_SEMANA("Día de la semana");

    private final String etiqueta;

    TipoRegla(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
