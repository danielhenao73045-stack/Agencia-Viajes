package Modelos;

import Interfaces.Agendable;
import Interfaces.Facturable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class ServicioTransporte implements Serializable, Agendable, Facturable {
    private int id;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Double costo;
    private Vehiculo miVehiculo;
    private Trayecto miTrayecto;
    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;

    public ServicioTransporte(int id, LocalDateTime fechaInicio, LocalDateTime fechaFin, Double costo) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costo = costo;
        this.miVehiculo = null;
        this.miTrayecto = null;
        this.misItinerariosTransporte = new LinkedList<>();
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
    public Double getCosto() { return costo; }
    public void setCosto(Double costo) { this.costo = costo; }
    public Vehiculo getMiVehiculo() { return miVehiculo; }
    public void setMiVehiculo(Vehiculo miVehiculo) { this.miVehiculo = miVehiculo; }
    public Trayecto getMiTrayecto() { return miTrayecto; }
    public void setMiTrayecto(Trayecto miTrayecto) { this.miTrayecto = miTrayecto; }
    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() { return misItinerariosTransporte; }
    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) { this.misItinerariosTransporte = misItinerariosTransporte; }

    @Override
    public double calcularCosto() {
        return this.costo != null ? this.costo : 0;
    }
}
