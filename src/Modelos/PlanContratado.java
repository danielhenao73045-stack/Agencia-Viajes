package Modelos;

import Interfaces.Facturable;

import java.io.Serializable;
import java.time.LocalDateTime;

public class PlanContratado implements Serializable, Facturable {
    private double costo;
    private LocalDateTime fechaContratacion;
    private Viaje miViaje;
    private Plan miPlan;

    public PlanContratado(double costo, LocalDateTime fechaContratacion) {
        this.costo = costo;
        this.fechaContratacion = fechaContratacion;
        this.miViaje = null;
        this.miPlan = null;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public LocalDateTime getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(LocalDateTime fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public Viaje getMiViaje() {
        return miViaje;
    }

    public void setMiViaje(Viaje miViaje) {
        this.miViaje = miViaje;
    }

    public Plan getMiPlan() {
        return miPlan;
    }

    public void setMiPlan(Plan miPlan) {
        this.miPlan = miPlan;
    }

    @Override
    public double calcularCosto() {
        return this.costo;
    }
}
