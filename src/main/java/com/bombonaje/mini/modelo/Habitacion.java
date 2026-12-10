package com.bombonaje.mini.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/**
 * PATRÓN MVC – Modelo. Habitación del hospedaje con su estado (tabla habitaciones).
 * Los cambios de estado del check-out y de la limpieza se validan aquí, no en la vista ni en el controlador.
 */
@Entity
@Table(name = "habitaciones")
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 10)
    private String numero;

    private int piso;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tipo_habitacion_id")
    private TipoHabitacion tipo;

    @Column(length = 200)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoHabitacion estado = EstadoHabitacion.DISPONIBLE;

    private LocalDateTime limpiezaSolicitadaEn;

    protected Habitacion() {
    }

    public Habitacion(String numero, int piso, TipoHabitacion tipo, String descripcion) {
        this.numero = numero;
        this.piso = piso;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    /** Check-out: una habitación ocupada queda en limpieza desde este momento. */
    public void liberarParaLimpieza(LocalDateTime ahora) {
        if (estado != EstadoHabitacion.OCUPADA) {
            throw new IllegalStateException("La habitación " + numero + " no está ocupada");
        }
        estado = EstadoHabitacion.EN_LIMPIEZA;
        limpiezaSolicitadaEn = ahora;
    }

    /** Fin de la limpieza: la habitación vuelve a estar disponible. */
    public void marcarLimpia() {
        if (estado != EstadoHabitacion.EN_LIMPIEZA) {
            throw new IllegalStateException("La habitación " + numero + " no está en limpieza");
        }
        estado = EstadoHabitacion.DISPONIBLE;
        limpiezaSolicitadaEn = null;
    }

    public Long getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public int getPiso() {
        return piso;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public EstadoHabitacion getEstado() {
        return estado;
    }

    public LocalDateTime getLimpiezaSolicitadaEn() {
        return limpiezaSolicitadaEn;
    }
}
