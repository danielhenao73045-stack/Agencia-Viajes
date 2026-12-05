package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;

public class PlanActividad implements Serializable {
    private int orden;
    private LocalDateTime fecha;
    private String horaProgramada;
    private Plan miPlan;
    private ActividadTuristica miActividadTuristica;

    public PlanActividad(int orden, LocalDateTime fecha, String horaProgramada) {
        this.orden = orden;
        this.fecha = fecha;
        this.horaProgramada = horaProgramada;
        this.miPlan = null;
        this.miActividadTuristica = null;
    }

    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getHoraProgramada() { return horaProgramada; }
    public void setHoraProgramada(String horaProgramada) { this.horaProgramada = horaProgramada; }
    public Plan getMiPlan() { return miPlan; }
    public void setMiPlan(Plan miPlan) { this.miPlan = miPlan; }
    public ActividadTuristica getMiActividadTuristica() { return miActividadTuristica; }
    public void setMiActividadTuristica(ActividadTuristica miActividadTuristica) { this.miActividadTuristica = miActividadTuristica; }
}
