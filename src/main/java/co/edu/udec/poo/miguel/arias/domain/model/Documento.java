package co.edu.udec.poo.miguel.arias.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Documento {
    private String codigo;
    private String descripcion;
    private String tipo;
    private List<VersionDocumento> versiones;

    public Documento(String codigo, String descripcion, String tipo) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.versiones = new ArrayList<>();
    }

    public void agregarVersion(VersionDocumento version) {
        if (version != null) {
            this.versiones.add(version);
        }
    }

    public VersionDocumento obtenerUltimaVersion() {
        if (versiones.isEmpty()) return null;
        return versiones.get(versiones.size() - 1);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public List<VersionDocumento> getVersiones() { return versiones; }

    @Override
    public String toString() {
        return String.format("Documento[Codigo=%s, Desc='%s', Tipo=%s, Versiones=%d]",
                codigo, descripcion, tipo, versiones.size());
    }
}