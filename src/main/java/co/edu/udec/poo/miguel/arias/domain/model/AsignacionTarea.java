package co.edu.udec.poo.miguel.arias.domain.model;

import java.time.LocalDate;

public class AsignacionTarea {
    private Empleado empleado;
    private Tarea tarea;
    private RolProyecto rol;
    private int horasDedicadas;
    private LocalDate fechaAsignacion;

    public AsignacionTarea(Empleado empleado, Tarea tarea, RolProyecto rol,
                           int horasDedicadas, LocalDate fechaAsignacion) {
        this.empleado = empleado;
        this.tarea = tarea;
        this.rol = rol;
        this.horasDedicadas = horasDedicadas;
        this.fechaAsignacion = fechaAsignacion;
    }

    public void registrarHoras(int horas) {
        if (horas > 0) {
            this.horasDedicadas += horas;
        }
    }

    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
    public Tarea getTarea() { return tarea; }
    public void setTarea(Tarea tarea) { this.tarea = tarea; }
    public RolProyecto getRol() { return rol; }
    public void setRol(RolProyecto rol) { this.rol = rol; }
    public int getHorasDedicadas() { return horasDedicadas; }
    public void setHorasDedicadas(int horasDedicadas) { this.horasDedicadas = horasDedicadas; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate fechaAsignacion) { this.fechaAsignacion = fechaAsignacion; }

    @Override
    public String toString() {
        return String.format("Asignacion[Empleado=%s %s (DNI:%s), Tarea=%s, Rol=%s, HorasDedicadas=%dh, Fecha=%s]",
                empleado.getNombre(), empleado.getApellidos(), empleado.getDni(),
                tarea.getCodigo(), rol, horasDedicadas, fechaAsignacion);
    }
}