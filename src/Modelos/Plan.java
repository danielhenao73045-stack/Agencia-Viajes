package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;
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

    public PlanActividad crearPlanActividad(int orden, LocalDateTime fecha, String horaProgramada, ActividadTuristica actividad) {
        PlanActividad nuevo = new PlanActividad(orden, fecha, horaProgramada);
        nuevo.setMiActividadTuristica(actividad);
        this.agregarPlanActividad(nuevo);
        if (actividad != null) {
            if (actividad.getMisPlanActividades() == null) {
                actividad.setMisPlanActividades(new LinkedList<>());
            }
            if (!actividad.getMisPlanActividades().contains(nuevo)) {
                actividad.getMisPlanActividades().add(nuevo);
            }
        }
        return nuevo;
    }

    public void agregarPlanActividad(PlanActividad nuevo) {
        if (this.misPlanActividades == null) this.misPlanActividades = new LinkedList<>();
        if (nuevo != null && !this.misPlanActividades.contains(nuevo)) {
            this.misPlanActividades.add(nuevo);
            nuevo.setMiPlan(this);
        }
    }

    public PlanActividad buscarPlanActividadPorOrden(int orden) {
        if (this.misPlanActividades == null) return null;
        for (PlanActividad pa : this.misPlanActividades) {
            if (pa != null && pa.getOrden() == orden) {
                return pa;
            }
        }
        return null;
    }

    public boolean actualizarPlanActividad(PlanActividad pa, int nuevoOrden, LocalDateTime nuevaFecha,
                                         String nuevaHora, ActividadTuristica nuevaActividad) {
        if (pa == null || this.misPlanActividades == null || !this.misPlanActividades.contains(pa)) {
            return false;
        }
        pa.setOrden(nuevoOrden);
        pa.setFecha(nuevaFecha);
        pa.setHoraProgramada(nuevaHora);
        if (nuevaActividad != null) {
            if (pa.getMiActividadTuristica() != null && pa.getMiActividadTuristica().getMisPlanActividades() != null) {
                pa.getMiActividadTuristica().getMisPlanActividades().remove(pa);
            }
            pa.setMiActividadTuristica(nuevaActividad);
            if (nuevaActividad.getMisPlanActividades() == null) {
                nuevaActividad.setMisPlanActividades(new LinkedList<>());
            }
            if (!nuevaActividad.getMisPlanActividades().contains(pa)) {
                nuevaActividad.getMisPlanActividades().add(pa);
            }
        }
        return true;
    }

    public boolean eliminarPlanActividad(PlanActividad pa) {
        if (pa == null) return false;
        if (pa.getMiActividadTuristica() != null && pa.getMiActividadTuristica().getMisPlanActividades() != null) {
            pa.getMiActividadTuristica().getMisPlanActividades().remove(pa);
        }
        pa.setMiPlan(null);
        pa.setMiActividadTuristica(null);
        if (this.misPlanActividades == null) return false;
        return this.misPlanActividades.remove(pa);
    }

    public void agregarPlanContratado(PlanContratado nuevo) {
        if (this.misPlanesContratados == null) this.misPlanesContratados = new LinkedList<>();
        if (nuevo != null && !this.misPlanesContratados.contains(nuevo)) {
            this.misPlanesContratados.add(nuevo);
            nuevo.setMiPlan(this);
        }
    }

    public boolean eliminarPlanContratado(PlanContratado pc) {
        if (pc == null) return false;
        pc.setMiPlan(null);
        if (this.misPlanesContratados == null) return false;
        return this.misPlanesContratados.remove(pc);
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
