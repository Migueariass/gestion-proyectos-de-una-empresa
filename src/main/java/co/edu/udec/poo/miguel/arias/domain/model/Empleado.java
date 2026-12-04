package co.edu.udec.poo.miguel.arias.domain.model;

import java.time.LocalDate;
import java.time.Period;

public class Empleado {
    private String dni;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String correo;
    private LocalDate fechaNacimiento;
    private LocalDate fechaContratacion;
    private TipoContrato tipoContrato;
    private boolean activo;
    private Empleado supervisor;

    public Empleado(String dni, String nombre, String apellidos, String direccion,
                    String telefono, String correo, LocalDate fechaNacimiento,
                    LocalDate fechaContratacion, TipoContrato tipoContrato,
                    boolean activo, Empleado supervisor) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaContratacion = fechaContratacion;
        this.tipoContrato = tipoContrato;
        this.activo = activo;
        this.supervisor = supervisor;
    }

    public int calcularEdad() {
        if (fechaNacimiento == null) return 0;
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate fechaContratacion) { this.fechaContratacion = fechaContratacion; }
    public TipoContrato getTipoContrato() { return tipoContrato; }
    public void setTipoContrato(TipoContrato tipoContrato) { this.tipoContrato = tipoContrato; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public Empleado getSupervisor() { return supervisor; }
    public void setSupervisor(Empleado supervisor) { this.supervisor = supervisor; }

    @Override
    public String toString() {
        String sup = (supervisor != null) ? supervisor.getNombre() + " " + supervisor.getApellidos() : "Ninguno";
        return String.format("Empleado[DNI=%s, Nombre=%s %s, Edad=%d, Contrato=%s, Activo=%s, Supervisor=%s, Correo=%s]",
                dni, nombre, apellidos, calcularEdad(), tipoContrato, activo ? "Si" : "No", sup, correo);
    }
}