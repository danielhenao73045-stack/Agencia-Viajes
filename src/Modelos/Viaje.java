package Modelos;

import Interfaces.Agendable;
import Interfaces.Facturable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class Viaje implements Serializable, Agendable, Facturable {
    private int id;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private LinkedList<ItinerarioTransporte> misItinerariosTransporte;
    private LinkedList<Participante> misParticipantes;
    private LinkedList<PlanContratado> misPlanesContratados;

    public Viaje(int id, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.misItinerariosTransporte = new LinkedList<>();
        this.misParticipantes = new LinkedList<>();
        this.misPlanesContratados = new LinkedList<>();
    }

    public Participante crearParticipante(int idParticipante, String rol, Cliente cliente) {
        Participante nuevo = new Participante(rol, idParticipante);
        nuevo.setMiCliente(cliente);
        this.agregarParticipante(nuevo);
        if (cliente != null) {
            if (cliente.getMisParticipantes() == null) {
                cliente.setMisParticipantes(new LinkedList<>());
            }
            if (!cliente.getMisParticipantes().contains(nuevo)) {
                cliente.getMisParticipantes().add(nuevo);
            }
        }
        return nuevo;
    }

    public void agregarParticipante(Participante nuevo) {
        if (this.misParticipantes == null) this.misParticipantes = new LinkedList<>();
        if (nuevo != null && !this.misParticipantes.contains(nuevo)) {
            this.misParticipantes.add(nuevo);
            nuevo.setMiViaje(this);
        }
    }

    public Participante buscarParticipante(int idParticipante) {
        if (this.misParticipantes == null) return null;
        for (Participante p : this.misParticipantes) {
            if (p != null && p.getId() == idParticipante) {
                return p;
            }
        }
        return null;
    }

    public boolean actualizarParticipante(int idParticipante, String nuevoRol, Cliente nuevoCliente) {
        Participante p = this.buscarParticipante(idParticipante);
        if (p == null) return false;
        p.setRol(nuevoRol);
        if (nuevoCliente != null) {
            if (p.getMiCliente() != null && p.getMiCliente().getMisParticipantes() != null) {
                p.getMiCliente().getMisParticipantes().remove(p);
            }
            p.setMiCliente(nuevoCliente);
            if (nuevoCliente.getMisParticipantes() == null) {
                nuevoCliente.setMisParticipantes(new LinkedList<>());
            }
            if (!nuevoCliente.getMisParticipantes().contains(p)) {
                nuevoCliente.getMisParticipantes().add(p);
            }
        }
        return true;
    }

    public boolean eliminarParticipante(Participante p) {
        if (p == null) return false;
        if (p.getMiCliente() != null && p.getMiCliente().getMisParticipantes() != null) {
            p.getMiCliente().getMisParticipantes().remove(p);
        }
        p.setMiCliente(null);
        p.setMiViaje(null);
        if (this.misParticipantes == null) return false;
        return this.misParticipantes.remove(p);
    }

    public ItinerarioTransporte crearTramo(int idTramo, String orden, Trayecto trayecto, ServicioTransporte servicio) {
        ItinerarioTransporte nuevo = new ItinerarioTransporte(idTramo, orden);
        nuevo.setMiTrayecto(trayecto);
        nuevo.setMiServicioTransporte(servicio);
        this.agregarTramo(nuevo);
        if (trayecto != null) {
            if (trayecto.getMisItinerariosTransporte() == null) {
                trayecto.setMisItinerariosTransporte(new LinkedList<>());
            }
            if (!trayecto.getMisItinerariosTransporte().contains(nuevo)) {
                trayecto.getMisItinerariosTransporte().add(nuevo);
            }
        }
        if (servicio != null) {
            if (servicio.getMisItinerariosTransporte() == null) {
                servicio.setMisItinerariosTransporte(new LinkedList<>());
            }
            if (!servicio.getMisItinerariosTransporte().contains(nuevo)) {
                servicio.getMisItinerariosTransporte().add(nuevo);
            }
        }
        return nuevo;
    }

    public void agregarTramo(ItinerarioTransporte nuevo) {
        if (this.misItinerariosTransporte == null) this.misItinerariosTransporte = new LinkedList<>();
        if (nuevo != null && !this.misItinerariosTransporte.contains(nuevo)) {
            this.misItinerariosTransporte.add(nuevo);
            nuevo.setMiViaje(this);
        }
    }

    public ItinerarioTransporte buscarTramo(int idTramo) {
        if (this.misItinerariosTransporte == null) return null;
        for (ItinerarioTransporte it : this.misItinerariosTransporte) {
            if (it != null && it.getId() == idTramo) {
                return it;
            }
        }
        return null;
    }

    public boolean actualizarTramo(int idTramo, String nuevoOrden, Trayecto nuevoTrayecto, ServicioTransporte nuevoServicio) {
        ItinerarioTransporte it = this.buscarTramo(idTramo);
        if (it == null) return false;
        it.setOrden(nuevoOrden);
        if (nuevoTrayecto != null) {
            if (it.getMiTrayecto() != null && it.getMiTrayecto().getMisItinerariosTransporte() != null) {
                it.getMiTrayecto().getMisItinerariosTransporte().remove(it);
            }
            it.setMiTrayecto(nuevoTrayecto);
            if (nuevoTrayecto.getMisItinerariosTransporte() == null) {
                nuevoTrayecto.setMisItinerariosTransporte(new LinkedList<>());
            }
            if (!nuevoTrayecto.getMisItinerariosTransporte().contains(it)) {
                nuevoTrayecto.getMisItinerariosTransporte().add(it);
            }
        }
        if (nuevoServicio != null) {
            if (it.getMiServicioTransporte() != null && it.getMiServicioTransporte().getMisItinerariosTransporte() != null) {
                it.getMiServicioTransporte().getMisItinerariosTransporte().remove(it);
            }
            it.setMiServicioTransporte(nuevoServicio);
            if (nuevoServicio.getMisItinerariosTransporte() == null) {
                nuevoServicio.setMisItinerariosTransporte(new LinkedList<>());
            }
            if (!nuevoServicio.getMisItinerariosTransporte().contains(it)) {
                nuevoServicio.getMisItinerariosTransporte().add(it);
            }
        }
        return true;
    }

    public boolean eliminarTramo(ItinerarioTransporte it) {
        if (it == null) return false;
        if (it.getMisReservas() != null) {
            for (ReservaHabitacion r : new LinkedList<>(it.getMisReservas())) {
                if (it.getMisReservas() != null) {
                    it.getMisReservas().remove(r);
                }
                if (r != null) {
                    if (r.getMiHabitacion() != null && r.getMiHabitacion().getMisReservas() != null) {
                        r.getMiHabitacion().getMisReservas().remove(r);
                    }
                    r.setMiHabitacion(null);
                    r.setMiItinerarioTransporte(null);
                }
            }
        }
        if (it.getMiTrayecto() != null && it.getMiTrayecto().getMisItinerariosTransporte() != null) {
            it.getMiTrayecto().getMisItinerariosTransporte().remove(it);
        }
        if (it.getMiServicioTransporte() != null && it.getMiServicioTransporte().getMisItinerariosTransporte() != null) {
            it.getMiServicioTransporte().getMisItinerariosTransporte().remove(it);
        }
        it.setMiViaje(null);
        it.setMiTrayecto(null);
        it.setMiServicioTransporte(null);
        if (this.misItinerariosTransporte == null) return false;
        return this.misItinerariosTransporte.remove(it);
    }

    public PlanContratado crearPlanContratado(double costo, LocalDateTime fechaContratacion, Plan plan) {
        PlanContratado nuevo = new PlanContratado(costo, fechaContratacion);
        nuevo.setMiPlan(plan);
        this.agregarPlanContratado(nuevo);
        if (plan != null) {
            if (plan.getMisPlanesContratados() == null) {
                plan.setMisPlanesContratados(new LinkedList<>());
            }
            if (!plan.getMisPlanesContratados().contains(nuevo)) {
                plan.getMisPlanesContratados().add(nuevo);
            }
        }
        return nuevo;
    }

    public void agregarPlanContratado(PlanContratado nuevo) {
        if (this.misPlanesContratados == null) this.misPlanesContratados = new LinkedList<>();
        if (nuevo != null && !this.misPlanesContratados.contains(nuevo)) {
            this.misPlanesContratados.add(nuevo);
            nuevo.setMiViaje(this);
        }
    }

    public boolean actualizarPlanContratado(PlanContratado pc, double nuevoCosto, LocalDateTime nuevaFecha, Plan nuevoPlan) {
        if (pc == null || this.misPlanesContratados == null || !this.misPlanesContratados.contains(pc)) {
            return false;
        }
        pc.setCosto(nuevoCosto);
        pc.setFechaContratacion(nuevaFecha);
        if (nuevoPlan != null) {
            if (pc.getMiPlan() != null && pc.getMiPlan().getMisPlanesContratados() != null) {
                pc.getMiPlan().getMisPlanesContratados().remove(pc);
            }
            pc.setMiPlan(nuevoPlan);
            if (nuevoPlan.getMisPlanesContratados() == null) {
                nuevoPlan.setMisPlanesContratados(new LinkedList<>());
            }
            if (!nuevoPlan.getMisPlanesContratados().contains(pc)) {
                nuevoPlan.getMisPlanesContratados().add(pc);
            }
        }
        return true;
    }

    public boolean eliminarPlanContratado(PlanContratado pc) {
        if (pc == null) return false;
        if (pc.getMiPlan() != null && pc.getMiPlan().getMisPlanesContratados() != null) {
            pc.getMiPlan().getMisPlanesContratados().remove(pc);
        }
        pc.setMiViaje(null);
        pc.setMiPlan(null);
        if (this.misPlanesContratados == null) return false;
        return this.misPlanesContratados.remove(pc);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDateTime getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }

    @Override
    public boolean seCruzaCon(Agendable otro) {
        return Agendable.super.seCruzaCon(otro);
    }

    public LinkedList<ItinerarioTransporte> getMisItinerariosTransporte() { return misItinerariosTransporte; }
    public void setMisItinerariosTransporte(LinkedList<ItinerarioTransporte> misItinerariosTransporte) { this.misItinerariosTransporte = misItinerariosTransporte; }
    public LinkedList<Participante> getMisParticipantes() { return misParticipantes; }
    public void setMisParticipantes(LinkedList<Participante> misParticipantes) { this.misParticipantes = misParticipantes; }
    public LinkedList<PlanContratado> getMisPlanesContratados() { return misPlanesContratados; }
    public void setMisPlanesContratados(LinkedList<PlanContratado> misPlanesContratados) { this.misPlanesContratados = misPlanesContratados; }

    @Override
    public double calcularCosto() {
        double total = 0;
        if (this.misPlanesContratados != null) {
            for (PlanContratado pc : this.misPlanesContratados) {
                if (pc != null) total += pc.calcularCosto();
            }
        }
        if (this.misItinerariosTransporte != null) {
            for (ItinerarioTransporte it : this.misItinerariosTransporte) {
                if (it == null) continue;
                if (it.getMiServicioTransporte() != null) {
                    total += it.getMiServicioTransporte().calcularCosto();
                }
                if (it.getMisReservas() != null) {
                    for (ReservaHabitacion r : it.getMisReservas()) {
                        if (r != null) total += r.calcularCosto();
                    }
                }
            }
        }
        return total;
    }
}
