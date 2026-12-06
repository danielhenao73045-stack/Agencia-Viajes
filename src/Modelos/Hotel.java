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

    public Habitacion crearHabitacion(int idHab, int numero, int capacidad, String tipo, double precioNoche) {
        Habitacion nueva = new Habitacion(idHab, numero, capacidad, tipo, precioNoche);
        this.agregarHabitacion(nueva);
        return nueva;
    }

    public void agregarHabitacion(Habitacion nueva) {
        if (this.mishabitaciones == null) this.mishabitaciones = new LinkedList<>();
        if (nueva != null && !this.mishabitaciones.contains(nueva)) {
            this.mishabitaciones.add(nueva);
            nueva.setMiHotel(this);
        }
    }

    public Habitacion buscarHabitacion(int id) {
        if (this.mishabitaciones == null) return null;
        Habitacion respuesta = null;
        for (Habitacion actual : this.mishabitaciones) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarHabitacion(int idHab, int numero, int capacidad, String tipo, double precioNoche) {
        Habitacion encontrada = this.buscarHabitacion(idHab);
        if (encontrada == null) return false;
        encontrada.setNumero(numero);
        encontrada.setCapacidad(capacidad);
        encontrada.setTipo(tipo);
        encontrada.setPrecioNoche(precioNoche);
        return true;
    }

    public boolean eliminarHabitacion(Habitacion vieja) {
        if (vieja == null || this.mishabitaciones == null) return false;
        vieja.setMiHotel(null);
        return this.mishabitaciones.remove(vieja);
    }

    public Carro crearCarro(int idCarro, String placa, int capacidad, String marca, String modelo) {
        Carro nuevo = new Carro(idCarro, placa, capacidad, marca, modelo);
        this.agregarCarro(nuevo);
        return nuevo;
    }

    public void agregarCarro(Carro nuevo) {
        if (this.miscarros == null) this.miscarros = new LinkedList<>();
        if (nuevo != null && !this.miscarros.contains(nuevo)) {
            this.miscarros.add(nuevo);
            nuevo.setMiHotel(this);
        }
    }

    public Carro buscarCarro(int id) {
        if (this.miscarros == null) return null;
        Carro respuesta = null;
        for (Carro actual : this.miscarros) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarCarro(int idCarro, String placa, int capacidad, String marca, String modelo) {
        Carro encontrado = this.buscarCarro(idCarro);
        if (encontrado == null) return false;
        encontrado.setPlaca(placa);
        encontrado.setCapacidad(capacidad);
        encontrado.setMarca(marca);
        encontrado.setModelo(modelo);
        return true;
    }

    public boolean eliminarCarro(Carro viejo) {
        if (viejo == null || this.miscarros == null) return false;
        viejo.setMiHotel(null);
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
