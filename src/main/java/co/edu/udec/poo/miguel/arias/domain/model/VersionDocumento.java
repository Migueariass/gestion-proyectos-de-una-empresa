package co.edu.udec.poo.miguel.arias.domain.model;

import java.time.LocalDateTime;

public class VersionDocumento {
    private String numeroVersion;
    private String descripcion;
    private LocalDateTime fecha;
    private String contenidoDigital;
    private Empleado responsable;

    public VersionDocumento(String numeroVersion, String descripcion, LocalDateTime fecha,
                            String contenidoDigital, Empleado responsable) {
        this.numeroVersion = numeroVersion;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.contenidoDigital = contenidoDigital;
        this.responsable = responsable;
    }

    public String getNumeroVersion() { return numeroVersion; }
    public void setNumeroVersion(String numeroVersion) { this.numeroVersion = numeroVersion; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getContenidoDigital() { return contenidoDigital; }
    public void setContenidoDigital(String contenidoDigital) { this.contenidoDigital = contenidoDigital; }
    public Empleado getResponsable() { return responsable; }
    public void setResponsable(Empleado responsable) { this.responsable = responsable; }

    @Override
    public String toString() {
        return String.format("Version[v%s, Desc='%s', Fecha=%s, Responsable=%s %s, Archivo='%s']",
                numeroVersion, descripcion, fecha.toLocalDate(),
                responsable.getNombre(), responsable.getApellidos(), contenidoDigital);
    }
}