package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Municipio implements Serializable {
    private int id;
    private String nombre;
    private String departamento;
    private LinkedList<ActividadTuristica> misactividadesTuristicas;
    private LinkedList<Municipio> misMunicipios;
    private LinkedList<Hotel> misHoteles;
    private LinkedList<Trayecto> misTrayectos;

    public Municipio(int id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.misactividadesTuristicas = new LinkedList<>();
        this.misMunicipios = new LinkedList<>();
        this.misHoteles = new LinkedList<>();
        this.misTrayectos = new LinkedList<>();
    }

    public LinkedList<Trayecto> getMisTrayectos() { return misTrayectos; }
    public void setMisTrayectos(LinkedList<Trayecto> misTrayectos) { this.misTrayectos = misTrayectos; }
    public LinkedList<Hotel> getMisHoteles() { return misHoteles; }
    public void setMisHoteles(LinkedList<Hotel> misHoteles) { this.misHoteles = misHoteles; }
    public LinkedList<ActividadTuristica> getMisactividadesTuristicas() { return misactividadesTuristicas; }
    public void setMisactividadesTuristicas(LinkedList<ActividadTuristica> misactividadesTuristicas) { this.misactividadesTuristicas = misactividadesTuristicas; }
    public LinkedList<Municipio> getMisMunicipios() { return misMunicipios; }
    public void setMisMunicipios(LinkedList<Municipio> misMunicipios) { this.misMunicipios = misMunicipios; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
