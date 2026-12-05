package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Habitacion implements Serializable {
    private int id;
    private int numero;
    private int capacidad;
    private String tipo;
    private double precioNoche;
    private Hotel miHotel;
    private LinkedList<ReservaHabitacion> misReservas;

    public Habitacion(int id, int numero, int capacidad, String tipo, double precioNoche) {
        this.id = id;
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.precioNoche = precioNoche;
        this.miHotel = null;
        this.misReservas = new LinkedList<>();
    }

    public void agregarReserva(ReservaHabitacion nueva) {
        this.misReservas.add(nueva);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getPrecioNoche() { return precioNoche; }
    public void setPrecioNoche(double precioNoche) { this.precioNoche = precioNoche; }
    public Hotel getMiHotel() { return miHotel; }
    public void setMiHotel(Hotel miHotel) { this.miHotel = miHotel; }
    public LinkedList<ReservaHabitacion> getMisReservas() { return misReservas; }
    public void setMisReservas(LinkedList<ReservaHabitacion> misReservas) { this.misReservas = misReservas; }
}
