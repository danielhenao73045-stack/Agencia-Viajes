package Modelos;

import java.io.Serializable;

public class Participante implements Serializable {
    private int id;
    private String rol;
    private Cliente miCliente;
    private Viaje miViaje;

    public Participante(String rol, int id) {
        this.rol = rol;
        this.id = id;
        this.miCliente = null;
        this.miViaje = null;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public Cliente getMiCliente() { return miCliente; }
    public void setMiCliente(Cliente miCliente) { this.miCliente = miCliente; }
    public Viaje getMiViaje() { return miViaje; }
    public void setMiViaje(Viaje miViaje) { this.miViaje = miViaje; }
}
