package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class ActividadTuristica implements Serializable {
    private int id;
    private String nombre;
    private String descripcion;
    private Municipio miMunicipio;
    private LinkedList<PlanActividad> misPlanActividades;
    private LinkedList<AsignacionTour> misAsignaciones;

    public ActividadTuristica(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.miMunicipio = null;
        this.misPlanActividades = new LinkedList<>();
        this.misAsignaciones = new LinkedList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LinkedList<AsignacionTour> getMisAsignaciones() { return misAsignaciones; }
    public void setMisAsignaciones(LinkedList<AsignacionTour> misAsignaciones) { this.misAsignaciones = misAsignaciones; }
    public LinkedList<PlanActividad> getMisPlanActividades() { return misPlanActividades; }
    public void setMisPlanActividades(LinkedList<PlanActividad> misPlanActividades) { this.misPlanActividades = misPlanActividades; }
    public Municipio getMiMunicipio() { return miMunicipio; }
    public void setMiMunicipio(Municipio miMunicipio) { this.miMunicipio = miMunicipio; }
}
