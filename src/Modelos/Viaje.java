package Modelos;

import Interfaces.Agendable;
import Interfaces.Facturable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class Viaje implements Serializable, Agendable, Facturable {
    private int id;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;
    private LinkedList<Participante> misParticipantes;
    private LinkedList<PlanContratado> misPlanesContratados;

    public Viaje(int id, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.misItinerariosTransporte = new LinkedList<>();
        this.misParticipantes = new LinkedList<>();
        this.misPlanesContratados = new LinkedList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDateTime getFechaFin() { return fechaFin; }

    @Override
    public boolean seCruzaCon(Agendable otro) {
        return Agendable.super.seCruzaCon(otro);
    }

    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }
    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() { return misItinerariosTransporte; }
    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) { this.misItinerariosTransporte = misItinerariosTransporte; }
    public LinkedList<Participante> getMisParticipantes() { return misParticipantes; }
    public void setMisParticipantes(LinkedList<Participante> misParticipantes) { this.misParticipantes = misParticipantes; }
    public LinkedList<PlanContratado> getMisPlanesContratados() { return misPlanesContratados; }
    public void setMisPlanesContratados(LinkedList<PlanContratado> misPlanesContratados) { this.misPlanesContratados = misPlanesContratados; }

    @Override
    public double calcularCosto() {
        return 0;
    }
}
