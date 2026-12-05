package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public abstract class Vehiculo implements Serializable {
    private int id;
    private String placa;
    private int capacidad;
    private LinkedList<ServicioTransporte> misServicios;

    public Vehiculo(int id, String placa, int capacidad) {
        this.id = id;
        this.placa = placa;
        this.capacidad = capacidad;
        this.misServicios = new LinkedList<>();
    }

    public abstract String getTipoTransporte();
    public abstract String getEmpresaProveedora();

    public void agregarServicio(ServicioTransporte nuevo) {
        this.misServicios.add(nuevo);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public LinkedList<ServicioTransporte> getMisServicios() { return misServicios; }
    public void setMisServicios(LinkedList<ServicioTransporte> misServicios) { this.misServicios = misServicios; }
}
