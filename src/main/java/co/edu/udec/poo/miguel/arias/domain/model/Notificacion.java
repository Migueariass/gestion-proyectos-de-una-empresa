package co.edu.udec.poo.miguel.arias.domain.model;

import java.time.LocalDateTime;

public class Notificacion {
    private String id;
    private String mensaje;
    private LocalDateTime fecha;
    private Empleado destinatario;

    public Notificacion(String id, String mensaje, LocalDateTime fecha, Empleado destinatario) {
        this.id = id;
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.destinatario = destinatario;
    }

    public String getId() { return id; }
    public String getMensaje() { return mensaje; }
    public LocalDateTime getFecha() { return fecha; }
    public Empleado getDestinatario() { return destinatario; }

    @Override
    public String toString() {
        return String.format("Notificacion[%s | Para: %s %s | %s]",
                fecha.toLocalDate(), destinatario.getNombre(), destinatario.getApellidos(), mensaje);
    }
}