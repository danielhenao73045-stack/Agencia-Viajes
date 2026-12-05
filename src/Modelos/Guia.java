package Modelos;

import java.util.LinkedList;

public class Guia extends Usuario {
    private String especialidad;
    private String idiomas;
    private LinkedList<AsignacionTour> misAsignaciones;

    public Guia(int id, String nombre, String telefono, String correo, String especialidad, String idiomas) {
        super(id, nombre, telefono, correo);
        this.especialidad = especialidad;
        this.idiomas = idiomas;
        this.misAsignaciones = new LinkedList<>();
    }

    public void agregarAsignacion(AsignacionTour nueva) {
        this.misAsignaciones.add(nueva);
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }
    public LinkedList<AsignacionTour> getMisAsignaciones() { return misAsignaciones; }
    public void setMisAsignaciones(LinkedList<AsignacionTour> misAsignaciones) { this.misAsignaciones = misAsignaciones; }
}
