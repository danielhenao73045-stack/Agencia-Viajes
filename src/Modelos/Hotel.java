package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Hotel implements Serializable {
    private int id;
    private String nombre;
    private String direccion;
    private double estrellas;
    private LinkedList<Carro> miscarros;
    private LinkedList<Habitacion> mishabitaciones;
    private Municipio miMunicipio;

    public Hotel(int id, String nombre, String direccion, double estrellas) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.estrellas = estrellas;
        this.miscarros = new LinkedList<>();
        this.mishabitaciones = new LinkedList<>();
        this.miMunicipio = null;
    }

    public void agregarHabitacion(Habitacion nueva) {
        this.mishabitaciones.add(nueva);
        nueva.setMiHotel(this);
    }

    public Habitacion buscarHabitacion(int id) {
        Habitacion respuesta = null;
        for (Habitacion actual : this.mishabitaciones) {
            if (actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean eliminarHabitacion(Habitacion vieja) {
        return this.mishabitaciones.remove(vieja);
    }

    public void agregarCarro(Carro nuevo) {
        this.miscarros.add(nuevo);
        nuevo.setMiHotel(this);
    }

    public Carro buscarCarro(int id) {
        Carro respuesta = null;
        for (Carro actual : this.miscarros) {
            if (actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean eliminarCarro(Carro viejo) {
        return this.miscarros.remove(viejo);
    }

    public LinkedList<Habitacion> getMishabitaciones() { return mishabitaciones; }
    public void setMishabitaciones(LinkedList<Habitacion> mishabitaciones) { this.mishabitaciones = mishabitaciones; }
    public LinkedList<Carro> getMiscarros() { return miscarros; }
    public void setMiscarros(LinkedList<Carro> miscarros) { this.miscarros = miscarros; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public double getEstrellas() { return estrellas; }
    public void setEstrellas(double estrellas) { this.estrellas = estrellas; }
    public Municipio getMiMunicipio() { return miMunicipio; }
    public void setMiMunicipio(Municipio miMunicipio) { this.miMunicipio = miMunicipio; }
}
