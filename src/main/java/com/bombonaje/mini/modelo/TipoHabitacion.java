package com.bombonaje.mini.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * PATRÓN MVC – Modelo. Tipo de habitación con su precio base por noche (tabla tipos_habitacion).
 */
@Entity
@Table(name = "tipos_habitacion")
public class TipoHabitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String nombre;

    @Column(length = 200)
    private String descripcion;

    private int capacidadAdultos;

    private int capacidadNinos;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioBase;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeImpuesto;

    protected TipoHabitacion() {
    }

    public TipoHabitacion(String nombre, String descripcion, int capacidadAdultos, int capacidadNinos,
                          BigDecimal precioBase, BigDecimal porcentajeImpuesto) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.capacidadAdultos = capacidadAdultos;
        this.capacidadNinos = capacidadNinos;
        this.precioBase = precioBase;
        this.porcentajeImpuesto = porcentajeImpuesto;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCapacidadAdultos() {
        return capacidadAdultos;
    }

    public int getCapacidadNinos() {
        return capacidadNinos;
    }

    public BigDecimal getPrecioBase() {
        return precioBase;
    }

    public BigDecimal getPorcentajeImpuesto() {
        return porcentajeImpuesto;
    }
}
