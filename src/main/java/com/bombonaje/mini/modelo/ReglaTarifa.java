package com.bombonaje.mini.modelo;

import com.bombonaje.mini.modelo.tarifa.CriterioTarifa;
import com.bombonaje.mini.modelo.tarifa.FabricaCriterioTarifa;
import com.bombonaje.mini.modelo.tarifa.TipoRegla;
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
import jakarta.persistence.Transient;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * PATRÓN MVC – Modelo. Recargo o descuento porcentual sobre el precio base, por temporada o por día
 * de la semana (tabla reglas_tarifa). Si varias reglas aplican la misma noche, gana la de mayor prioridad.
 * Cuándo aplica lo decide su criterio (patrón Strategy), que crea FabricaCriterioTarifa (patrón Factory).
 */
@Entity
@Table(name = "reglas_tarifa")
public class ReglaTarifa {

    private static final BigDecimal CIEN = BigDecimal.valueOf(100);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tipo_habitacion_id")
    private TipoHabitacion tipoHabitacion;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    private TipoRegla tipo;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private DayOfWeek diaSemana;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    private TipoAjuste tipoAjuste;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentaje;

    private int prioridad;

    /** Estrategia que decide en qué noches aplica la regla. No se guarda: se deriva del tipo y sus datos. */
    @Transient
    private CriterioTarifa criterio;

    protected ReglaTarifa() {
    }

    public ReglaTarifa(TipoHabitacion tipoHabitacion, String nombre, TipoRegla tipo, LocalDate fechaInicio,
                       LocalDate fechaFin, DayOfWeek diaSemana, TipoAjuste tipoAjuste, BigDecimal porcentaje,
                       int prioridad) {
        if (tipoHabitacion == null) {
            throw new IllegalArgumentException("Seleccione el tipo de habitación");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la regla es obligatorio");
        }
        TipoAjuste ajuste = tipoAjuste == null ? TipoAjuste.INCREMENTO : tipoAjuste;
        if (porcentaje == null || porcentaje.signum() <= 0 || porcentaje.compareTo(CIEN) > 0) {
            throw new IllegalArgumentException("El porcentaje debe ser mayor a 0 y como máximo 100");
        }
        if (ajuste == TipoAjuste.DESCUENTO && porcentaje.compareTo(CIEN) >= 0) {
            throw new IllegalArgumentException("Un descuento debe ser menor al 100 %");
        }
        if (prioridad < 0) {
            throw new IllegalArgumentException("La prioridad no puede ser negativa");
        }
        // PATRÓN FACTORY: la fábrica valida los datos y crea el criterio; la regla guarda solo los datos de ese criterio.
        this.criterio = FabricaCriterioTarifa.crear(tipo, fechaInicio, fechaFin, diaSemana);
        this.tipoHabitacion = tipoHabitacion;
        this.nombre = nombre.trim();
        this.tipo = tipo;
        this.fechaInicio = criterio.fechaInicio();
        this.fechaFin = criterio.fechaFin();
        this.diaSemana = criterio.diaSemana();
        this.tipoAjuste = ajuste;
        this.porcentaje = porcentaje;
        this.prioridad = prioridad;
    }

    /** PATRÓN STRATEGY: delega en su criterio, sin preguntar por el tipo de regla. */
    public boolean aplicaEn(LocalDate fecha) {
        return criterio().aplicaEn(fecha);
    }

    /** Precio de una noche con el ajuste de esta regla, redondeado a céntimos. */
    public BigDecimal aplicarA(BigDecimal precioBase) {
        BigDecimal factor = tipoAjuste == TipoAjuste.DESCUENTO ? CIEN.subtract(porcentaje) : CIEN.add(porcentaje);
        return precioBase.multiply(factor).divide(CIEN, 2, RoundingMode.HALF_UP);
    }

    /** Una regla leída de la base de datos reconstruye su criterio con la fábrica la primera vez que lo usa. */
    private CriterioTarifa criterio() {
        if (criterio == null) {
            criterio = FabricaCriterioTarifa.crear(tipo, fechaInicio, fechaFin, diaSemana);
        }
        return criterio;
    }

    public String getDescripcionCriterio() {
        return criterio().descripcion();
    }

    /** "+10 %" para un recargo, "−15 %" para un descuento. */
    public String getAjusteTexto() {
        String signo = tipoAjuste == TipoAjuste.DESCUENTO ? "−" : "+";
        return signo + porcentaje.stripTrailingZeros().toPlainString() + " %";
    }

    public Long getId() {
        return id;
    }

    public TipoHabitacion getTipoHabitacion() {
        return tipoHabitacion;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoRegla getTipo() {
        return tipo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public TipoAjuste getTipoAjuste() {
        return tipoAjuste;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public int getPrioridad() {
        return prioridad;
    }
}
