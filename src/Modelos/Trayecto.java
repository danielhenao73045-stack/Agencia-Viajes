package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Trayecto implements Serializable {
    private int id;
    private int distanciaKm;
    private Municipio miMunicipioOrigen;
    private Municipio miMunicipioDestino;
    private LinkedList<ServicioTransporte> misServiciosTransporte;
    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;

    public Trayecto(int id, int distanciaKm) {
        this.id = id;
        this.distanciaKm = distanciaKm;
        this.miMunicipioOrigen = null;
        this.miMunicipioDestino = null;
        this.misServiciosTransporte = new LinkedList<>();
        this.misItinerariosTransporte = new LinkedList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getDistanciaKm() { return distanciaKm; }
    public void setDistanciaKm(int distanciaKm) { this.distanciaKm = distanciaKm; }
    public Municipio getMiMunicipioOrigen() { return miMunicipioOrigen; }
    public void setMiMunicipioOrigen(Municipio miMunicipioOrigen) { this.miMunicipioOrigen = miMunicipioOrigen; }
    public Municipio getMiMunicipioDestino() { return miMunicipioDestino; }
    public void setMiMunicipioDestino(Municipio miMunicipioDestino) { this.miMunicipioDestino = miMunicipioDestino; }
    public LinkedList<ServicioTransporte> getMisServiciosTransporte() { return misServiciosTransporte; }
    public void setMisServiciosTransporte(LinkedList<ServicioTransporte> misServiciosTransporte) { this.misServiciosTransporte = misServiciosTransporte; }
    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() { return misItinerariosTransporte; }
    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) { this.misItinerariosTransporte = misItinerariosTransporte; }
}
