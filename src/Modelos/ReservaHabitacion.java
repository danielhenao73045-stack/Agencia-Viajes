package Modelos;

import Interfaces.Agendable;
import Interfaces.Facturable;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ReservaHabitacion implements Serializable, Agendable, Facturable {
    private double costo;
    private LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;
    private ItinerarioTransporte miItinerarioTransporte;
    private Habitacion miHabitacion;

    public ReservaHabitacion(double costo, LocalDateTime fechaEntrada, LocalDateTime fechaSalida) {
        this.costo = costo;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.miItinerarioTransporte = null;
        this.miHabitacion = null;
    }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }
    public LocalDateTime getFechaEntrada() { return fechaEntrada; }
    public void setFechaEntrada(LocalDateTime fechaEntrada) { this.fechaEntrada = fechaEntrada; }
    public LocalDateTime getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDateTime fechaSalida) { this.fechaSalida = fechaSalida; }
    public ItinerarioTransporte getMiItinerarioTransporte() { return miItinerarioTransporte; }
    public void setMiItinerarioTransporte(ItinerarioTransporte miItinerarioTransporte) { this.miItinerarioTransporte = miItinerarioTransporte; }
    public Habitacion getMiHabitacion() { return miHabitacion; }
    public void setMiHabitacion(Habitacion miHabitacion) { this.miHabitacion = miHabitacion; }

    @Override
    public LocalDateTime getFechaInicio() {
        return null;
    }

    @Override
    public LocalDateTime getFechaFin() {
        return null;
    }

    @Override
    public boolean seCruzaCon(Agendable otro) {
        return Agendable.super.seCruzaCon(otro);
    }

    @Override
    public double calcularCosto() {
        return 0;
    }
}
