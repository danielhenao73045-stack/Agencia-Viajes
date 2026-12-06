package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Aerolinea implements Serializable {
    private int id;
    private String nombre;
    private LinkedList<Aeronave> misAeronaves;

    public Aerolinea(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.misAeronaves = new LinkedList<>();
    }



    public void agregarAeronave(Aeronave nueva) {
        if (this.misAeronaves == null) this.misAeronaves = new LinkedList<>();
        if (nueva != null && !this.misAeronaves.contains(nueva)) {
            this.misAeronaves.add(nueva);
            nueva.setMiAerolinea(this);
        }
    }

    public Aeronave buscarAeronave(int id) {
        if (this.misAeronaves == null) return null;
        Aeronave respuesta = null;
        for (Aeronave actual : this.misAeronaves) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarAeronave(int idNave, String placa, int capacidad, String modelo) {
        Aeronave encontrada = this.buscarAeronave(idNave);
        if (encontrada == null) return false;
        encontrada.setPlaca(placa);
        encontrada.setCapacidad(capacidad);
        encontrada.setModelo(modelo);
        return true;
    }

    public boolean eliminarAeronave(Aeronave vieja) {
        if (vieja == null || this.misAeronaves == null) return false;
        vieja.setMiAerolinea(null);
        return this.misAeronaves.remove(vieja);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LinkedList<Aeronave> getMisAeronaves() { return misAeronaves; }
    public void setMisAeronaves(LinkedList<Aeronave> misAeronaves) { this.misAeronaves = misAeronaves; }
}
