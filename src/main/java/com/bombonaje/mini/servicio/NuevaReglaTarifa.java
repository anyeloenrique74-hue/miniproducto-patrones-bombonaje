package com.bombonaje.mini.servicio;

import com.bombonaje.mini.modelo.TipoAjuste;
import com.bombonaje.mini.modelo.tarifa.TipoRegla;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * Datos que llegan del formulario para registrar una regla. Spring MVC los llena con los campos
 * del formulario (por eso tiene getters y setters); la validación la hacen ReglaTarifa y la fábrica.
 */
public class NuevaReglaTarifa {

    private Long tipoHabitacionId;
    private String nombre;
    private TipoRegla tipo = TipoRegla.TEMPORADA;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private DayOfWeek diaSemana;
    private TipoAjuste tipoAjuste = TipoAjuste.INCREMENTO;
    private BigDecimal porcentaje;
    private Integer prioridad = 1;

    public Long getTipoHabitacionId() {
        return tipoHabitacionId;
    }

    public void setTipoHabitacionId(Long tipoHabitacionId) {
        this.tipoHabitacionId = tipoHabitacionId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoRegla getTipo() {
        return tipo;
    }

    public void setTipo(TipoRegla tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DayOfWeek diaSemana) {
        this.diaSemana = diaSemana;
    }

    public TipoAjuste getTipoAjuste() {
        return tipoAjuste;
    }

    public void setTipoAjuste(TipoAjuste tipoAjuste) {
        this.tipoAjuste = tipoAjuste;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public Integer getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Integer prioridad) {
        this.prioridad = prioridad;
    }
}
