package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Plan implements Serializable {
    private int id;
    private String nombre;
    private boolean personalizado;
    private LinkedList<PlanActividad> misPlanActividades;
    private LinkedList<PlanContratado> misPlanesContratados;

    public Plan(int id, String nombre, boolean personalizado) {
        this.id = id;
        this.nombre = nombre;
        this.personalizado = personalizado;
        this.misPlanActividades = new LinkedList<>();
        this.misPlanesContratados = new LinkedList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public boolean isPersonalizado() { return personalizado; }
    public void setPersonalizado(boolean personalizado) { this.personalizado = personalizado; }
    public LinkedList<PlanActividad> getMisPlanActividades() { return misPlanActividades; }
    public void setMisPlanActividades(LinkedList<PlanActividad> misPlanActividades) { this.misPlanActividades = misPlanActividades; }
    public LinkedList<PlanContratado> getMisPlanesContratados() { return misPlanesContratados; }
    public void setMisPlanesContratados(LinkedList<PlanContratado> misPlanesContratados) { this.misPlanesContratados = misPlanesContratados; }
}
