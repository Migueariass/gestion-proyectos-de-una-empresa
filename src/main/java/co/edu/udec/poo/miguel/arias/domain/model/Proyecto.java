package co.edu.udec.poo.miguel.arias.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    private String codigo;
    private String nombreClave;
    private String denominacionComercial;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoProyecto estado;
    private Empleado promotor;
    private List<Tarea> tareas;

    public Proyecto(String codigo, String nombreClave, String denominacionComercial,
                    LocalDate fechaInicio, LocalDate fechaFin, EstadoProyecto estado,
                    Empleado promotor) {
        if (promotor == null) {
            throw new IllegalArgumentException("Todo proyecto debe tener al menos un empleado promotor.");
        }
        this.codigo = codigo;
        this.nombreClave = nombreClave;
        this.denominacionComercial = denominacionComercial;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.promotor = promotor;
        this.tareas = new ArrayList<>();
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null) {
            this.tareas.add(tarea);
        }
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombreClave() { return nombreClave; }
    public void setNombreClave(String nombreClave) { this.nombreClave = nombreClave; }
    public String getDenominacionComercial() { return denominacionComercial; }
    public void setDenominacionComercial(String denominacionComercial) { this.denominacionComercial = denominacionComercial; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public EstadoProyecto getEstado() { return estado; }
    public void setEstado(EstadoProyecto estado) { this.estado = estado; }
    public Empleado getPromotor() { return promotor; }
    public void setPromotor(Empleado promotor) { this.promotor = promotor; }
    public List<Tarea> getTareas() { return tareas; }

    @Override
    public String toString() {
        return String.format("Proyecto[Codigo=%s, Clave=%s, Comercial='%s', Inicio=%s, Fin=%s, Estado=%s, Promotor=%s %s, Tareas=%d]",
                codigo, nombreClave, denominacionComercial, fechaInicio,
                (fechaFin != null ? fechaFin : "Pendiente"), estado,
                promotor.getNombre(), promotor.getApellidos(), tareas.size());
    }
}