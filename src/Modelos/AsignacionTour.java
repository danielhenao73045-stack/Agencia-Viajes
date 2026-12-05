package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;

public class AsignacionTour implements Serializable {
    private LocalDateTime fecha;
    private String horario;
    private Guia miGuia;
    private ActividadTuristica miActividadTuristica;

    public AsignacionTour(LocalDateTime fecha, String horario) {
        this.fecha = fecha;
        this.horario = horario;
        this.miGuia = null;
        this.miActividadTuristica = null;
    }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public Guia getMiGuia() { return miGuia; }
    public void setMiGuia(Guia miGuia) { this.miGuia = miGuia; }
    public ActividadTuristica getMiActividadTuristica() { return miActividadTuristica; }
    public void setMiActividadTuristica(ActividadTuristica miActividadTuristica) { this.miActividadTuristica = miActividadTuristica; }
}
