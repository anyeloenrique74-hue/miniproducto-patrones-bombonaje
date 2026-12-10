package com.bombonaje.mini.modelo;

/** Estados de una habitación, según el glosario del sistema. */
public enum EstadoHabitacion {
    DISPONIBLE("Disponible", "verde"),
    OCUPADA("Ocupada", "azul"),
    EN_LIMPIEZA("En limpieza", "ambar"),
    FUERA_DE_SERVICIO("Fuera de servicio", "gris");

    private final String etiqueta;
    private final String color;

    EstadoHabitacion(String etiqueta, String color) {
        this.etiqueta = etiqueta;
        this.color = color;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    /** Color de la insignia en la vista (verde, azul, ambar o gris). */
    public String getColor() {
        return color;
    }
}
