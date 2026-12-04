package co.edu.udec.poo.miguel.arias.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tarea {
    private String codigo;
    private String descripcion;
    private String tipo;
    private String fase;
    private LocalDate fechaInicioEstimada;
    private LocalDate fechaInicioReal;
    private int duracionEstimadaHoras;
    private int duracionRealHoras;
    private int prioridad;
    private List<AsignacionTarea> asignaciones;
    private List<Documento> documentos;

    public Tarea(String codigo, String descripcion, String tipo, String fase,
                 LocalDate fechaInicioEstimada, LocalDate fechaInicioReal,
                 int duracionEstimadaHoras, int duracionRealHoras, int prioridad) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.fase = fase;
        this.fechaInicioEstimada = fechaInicioEstimada;
        this.fechaInicioReal = fechaInicioReal;
        this.duracionEstimadaHoras = duracionEstimadaHoras;
        this.duracionRealHoras = duracionRealHoras;
        this.prioridad = prioridad;
        this.asignaciones = new ArrayList<>();
        this.documentos = new ArrayList<>();
    }

    public void agregarAsignacion(AsignacionTarea asignacion) {
        if (!asignacion.getEmpleado().isActivo()) {
            throw new IllegalStateException("Solo se pueden asignar empleados activos de la empresa.");
        }
        this.asignaciones.add(asignacion);
    }

    public void agregarDocumento(Documento documento) {
        if (documento != null) {
            this.documentos.add(documento);
        }
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getFase() { return fase; }
    public void setFase(String fase) { this.fase = fase; }
    public LocalDate getFechaInicioEstimada() { return fechaInicioEstimada; }
    public void setFechaInicioEstimada(LocalDate fechaInicioEstimada) { this.fechaInicioEstimada = fechaInicioEstimada; }
    public LocalDate getFechaInicioReal() { return fechaInicioReal; }
    public void setFechaInicioReal(LocalDate fechaInicioReal) { this.fechaInicioReal = fechaInicioReal; }
    public int getDuracionEstimadaHoras() { return duracionEstimadaHoras; }
    public void setDuracionEstimadaHoras(int duracionEstimadaHoras) { this.duracionEstimadaHoras = duracionEstimadaHoras; }
    public int getDuracionRealHoras() { return duracionRealHoras; }
    public void setDuracionRealHoras(int duracionRealHoras) { this.duracionRealHoras = duracionRealHoras; }
    public int getPrioridad() { return prioridad; }
    public void setPrioridad(int prioridad) { this.prioridad = prioridad; }
    public List<AsignacionTarea> getAsignaciones() { return asignaciones; }
    public List<Documento> getDocumentos() { return documentos; }

    @Override
    public String toString() {
        return String.format("Tarea[Codigo=%s, Desc='%s', Tipo=%s, Fase=%s, InicioEst=%s, DurEst=%dh, Prioridad=%d, Asignados=%d, Docs=%d]",
                codigo, descripcion, tipo, fase, fechaInicioEstimada, duracionEstimadaHoras,
                prioridad, asignaciones.size(), documentos.size());
    }
}