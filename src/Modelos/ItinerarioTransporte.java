package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class ItinerarioTransporte implements Serializable {
    private int id;
    private String orden;
    private Viaje miViaje;
    private Trayecto miTrayecto;
    private ServicioTransporte miServicioTransporte;
    private LinkedList<ReservaHabitacion> misReservas;

    public ItinerarioTransporte(int id, String orden) {
        this.id = id;
        this.orden = orden;
        this.miViaje = null;
        this.miTrayecto = null;
        this.miServicioTransporte = null;
        this.misReservas = new LinkedList<>();
    }

    public boolean eliminarReserva(ReservaHabitacion r) {
        if (r == null) {
            return false;
        }
        if (r.getMiHabitacion() != null && r.getMiHabitacion().getMisReservas() != null) {
            r.getMiHabitacion().getMisReservas().remove(r);
        }
        r.setMiHabitacion(null);
        r.setMiItinerarioTransporte(null);
        if (this.misReservas == null) {
            return false;
        }
        return this.misReservas.remove(r);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOrden() { return orden; }
    public void setOrden(String orden) { this.orden = orden; }
    public Viaje getMiViaje() { return miViaje; }
    public void setMiViaje(Viaje miViaje) { this.miViaje = miViaje; }
    public Trayecto getMiTrayecto() { return miTrayecto; }
    public void setMiTrayecto(Trayecto miTrayecto) { this.miTrayecto = miTrayecto; }
    public ServicioTransporte getMiServicioTransporte() { return miServicioTransporte; }
    public void setMiServicioTransporte(ServicioTransporte miServicioTransporte) { this.miServicioTransporte = miServicioTransporte; }
    public LinkedList<ReservaHabitacion> getMisReservas() { return misReservas; }
    public void setMisReservas(LinkedList<ReservaHabitacion> misReservas) { this.misReservas = misReservas; }
}
