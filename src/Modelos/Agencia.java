package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class Agencia implements Serializable {

    private static final long serialVersionUID = -7999101915163033341L;

    private int id;
    private String nombre;
    private LinkedList<Usuario> misUsuarios;
    private LinkedList<Hotel> misHoteles;
    private LinkedList<Plan> misPlanes;
    private LinkedList<Aerolinea> misAerolineas;
    private LinkedList<Municipio> misMunicipios;
    private LinkedList<Trayecto> misTrayectos;
    private LinkedList<ServicioTransporte> misServiciosTransporte;
    private LinkedList<ActividadTuristica> misActividades;
    private LinkedList<Viaje> misViajes;

    public Agencia(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.misUsuarios = new LinkedList<>();
        this.misHoteles = new LinkedList<>();
        this.misPlanes = new LinkedList<>();
        this.misAerolineas = new LinkedList<>();
        this.misMunicipios = new LinkedList<>();
        this.misTrayectos = new LinkedList<>();
        this.misServiciosTransporte = new LinkedList<>();
        this.misActividades = new LinkedList<>();
        this.misViajes = new LinkedList<>();
    }

    private void asegurarListasInicializadas() {
        if (this.misUsuarios == null) this.misUsuarios = new LinkedList<>();
        if (this.misHoteles == null) this.misHoteles = new LinkedList<>();
        if (this.misPlanes == null) this.misPlanes = new LinkedList<>();
        if (this.misAerolineas == null) this.misAerolineas = new LinkedList<>();
        if (this.misMunicipios == null) this.misMunicipios = new LinkedList<>();
        if (this.misTrayectos == null) this.misTrayectos = new LinkedList<>();
        if (this.misServiciosTransporte == null) this.misServiciosTransporte = new LinkedList<>();
        if (this.misActividades == null) this.misActividades = new LinkedList<>();
        if (this.misViajes == null) this.misViajes = new LinkedList<>();
    }

    private Habitacion buscarHabitacionPorId(int idHabitacion) {
        for (Hotel h : this.misHoteles) {
            if (h != null && h.getMishabitaciones() != null) {
                for (Habitacion hab : h.getMishabitaciones()) {
                    if (hab != null && hab.getId() == idHabitacion) {
                        return hab;
                    }
                }
            }
        }
        return null;
    }

    public boolean eliminarReserva(ReservaHabitacion r) {
        if (r == null) {
            return false;
        }
        if (r.getMiItinerarioTransporte() != null && r.getMiItinerarioTransporte().getMisReservas() != null) {
            r.getMiItinerarioTransporte().getMisReservas().remove(r);
        }
        if (r.getMiHabitacion() != null && r.getMiHabitacion().getMisReservas() != null) {
            r.getMiHabitacion().getMisReservas().remove(r);
        }
        r.setMiHabitacion(null);
        r.setMiItinerarioTransporte(null);
        return true;
    }

    public boolean eliminarTramo(ItinerarioTransporte it) {
        if (it == null) {
            return false;
        }
        if (it.getMisReservas() != null) {
            for (ReservaHabitacion r : new LinkedList<>(it.getMisReservas())) {
                this.eliminarReserva(r);
            }
        }
        if (it.getMiViaje() != null && it.getMiViaje().getMisItinerariosTransporte() != null) {
            it.getMiViaje().getMisItinerariosTransporte().remove(it);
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
        return true;
    }

    public boolean eliminarParticipante(Participante p) {
        if (p == null) {
            return false;
        }
        if (p.getMiViaje() != null && p.getMiViaje().getMisParticipantes() != null) {
            p.getMiViaje().getMisParticipantes().remove(p);
        }
        if (p.getMiCliente() != null && p.getMiCliente().getMisParticipantes() != null) {
            p.getMiCliente().getMisParticipantes().remove(p);
        }
        p.setMiCliente(null);
        p.setMiViaje(null);
        return true;
    }

    public boolean eliminarPlanContratado(PlanContratado pc) {
        if (pc == null) {
            return false;
        }
        if (pc.getMiViaje() != null && pc.getMiViaje().getMisPlanesContratados() != null) {
            pc.getMiViaje().getMisPlanesContratados().remove(pc);
        }
        if (pc.getMiPlan() != null && pc.getMiPlan().getMisPlanesContratados() != null) {
            pc.getMiPlan().getMisPlanesContratados().remove(pc);
        }
        pc.setMiViaje(null);
        pc.setMiPlan(null);
        return true;
    }

    public boolean eliminarAsignacion(AsignacionTour a) {
        if (a == null) {
            return false;
        }
        if (a.getMiGuia() != null && a.getMiGuia().getMisAsignaciones() != null) {
            a.getMiGuia().getMisAsignaciones().remove(a);
        }
        if (a.getMiActividadTuristica() != null && a.getMiActividadTuristica().getMisAsignaciones() != null) {
            a.getMiActividadTuristica().getMisAsignaciones().remove(a);
        }
        a.setMiGuia(null);
        a.setMiActividadTuristica(null);
        return true;
    }

    public boolean eliminarPlanActividad(PlanActividad pa) {
        if (pa == null) {
            return false;
        }
        if (pa.getMiPlan() != null && pa.getMiPlan().getMisPlanActividades() != null) {
            pa.getMiPlan().getMisPlanActividades().remove(pa);
        }
        if (pa.getMiActividadTuristica() != null && pa.getMiActividadTuristica().getMisPlanActividades() != null) {
            pa.getMiActividadTuristica().getMisPlanActividades().remove(pa);
        }
        pa.setMiPlan(null);
        pa.setMiActividadTuristica(null);
        return true;
    }

    public Cliente crearCliente(int id, String nombre, String telefono, String correo) {
        Cliente nuevo = new Cliente(id, nombre, telefono, correo);
        this.agregarUsuario(nuevo);
        return nuevo;
    }

    public Guia crearGuia(int id, String nombre, String telefono, String correo, String especialidad, String idiomas) {
        Guia nuevo = new Guia(id, nombre, telefono, correo, especialidad, idiomas);
        this.agregarUsuario(nuevo);
        return nuevo;
    }

    public void agregarUsuario(Usuario nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misUsuarios.contains(nuevo)) {
            this.misUsuarios.add(nuevo);
        }
    }

    public Usuario buscarUsuario(int id) {
        asegurarListasInicializadas();
        Usuario respuesta = null;
        for (Usuario actual : this.misUsuarios) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarUsuario(int id, String nuevoNombre, String nuevoTelefono, String nuevoCorreo) {
        Usuario encontrado = this.buscarUsuario(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setNombre(nuevoNombre);
        encontrado.setTelefono(nuevoTelefono);
        encontrado.setCorreo(nuevoCorreo);
        return true;
    }

    public boolean eliminarUsuario(Usuario viejo) {
        asegurarListasInicializadas();
        if (viejo == null) return false;
        if (viejo instanceof Cliente) {
            Cliente cliente = (Cliente) viejo;
            if (cliente.getMisParticipantes() != null) {
                for (Participante p : new LinkedList<>(cliente.getMisParticipantes())) {
                    this.eliminarParticipante(p);
                }
            }
        } else if (viejo instanceof Guia) {
            Guia guia = (Guia) viejo;
            if (guia.getMisAsignaciones() != null) {
                for (AsignacionTour a : new LinkedList<>(guia.getMisAsignaciones())) {
                    this.eliminarAsignacion(a);
                }
            }
        }
        return this.misUsuarios.remove(viejo);
    }

    public Hotel crearHotel(int id, String nombre, String direccion, double estrellas, Municipio municipio) {
        Hotel nuevo = new Hotel(id, nombre, direccion, estrellas);
        if (municipio != null) {
            nuevo.setMiMunicipio(municipio);
            if (municipio.getMisHoteles() == null) {
                municipio.setMisHoteles(new LinkedList<>());
            }
            if (!municipio.getMisHoteles().contains(nuevo)) {
                municipio.getMisHoteles().add(nuevo);
            }
        }
        this.agregarHotel(nuevo);
        return nuevo;
    }

    public void agregarHotel(Hotel nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misHoteles.contains(nuevo)) {
            this.misHoteles.add(nuevo);
        }
    }

    public Hotel buscarHotel(int id) {
        asegurarListasInicializadas();
        Hotel respuesta = null;
        for (Hotel actual : this.misHoteles) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarHotel(int id, String nuevoNombre, String nuevaDireccion, double nuevasEstrellas) {
        Hotel encontrado = this.buscarHotel(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setNombre(nuevoNombre);
        encontrado.setDireccion(nuevaDireccion);
        encontrado.setEstrellas(nuevasEstrellas);
        return true;
    }

    public boolean eliminarHotel(Hotel viejo) {
        asegurarListasInicializadas();
        if (viejo == null) return false;
        if (viejo.getMiMunicipio() != null && viejo.getMiMunicipio().getMisHoteles() != null) {
            viejo.getMiMunicipio().getMisHoteles().remove(viejo);
        }
        viejo.setMiMunicipio(null);
        return this.misHoteles.remove(viejo);
    }

    public Plan crearPlan(int id, String nombre, boolean personalizado) {
        Plan nuevo = new Plan(id, nombre, personalizado);
        this.agregarPlan(nuevo);
        return nuevo;
    }

    public void agregarPlan(Plan nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misPlanes.contains(nuevo)) {
            this.misPlanes.add(nuevo);
        }
    }

    public Plan buscarPlan(int id) {
        asegurarListasInicializadas();
        Plan respuesta = null;
        for (Plan actual : this.misPlanes) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarPlan(int id, String nuevoNombre, boolean personalizado) {
        Plan encontrado = this.buscarPlan(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setNombre(nuevoNombre);
        encontrado.setPersonalizado(personalizado);
        return true;
    }

    public boolean eliminarPlan(Plan viejo) {
        asegurarListasInicializadas();
        if (viejo == null) return false;
        if (viejo.getMisPlanActividades() != null) {
            for (PlanActividad pa : new LinkedList<>(viejo.getMisPlanActividades())) {
                this.eliminarPlanActividad(pa);
            }
        }
        if (viejo.getMisPlanesContratados() != null) {
            for (PlanContratado pc : new LinkedList<>(viejo.getMisPlanesContratados())) {
                this.eliminarPlanContratado(pc);
            }
        }
        return this.misPlanes.remove(viejo);
    }

    public Aerolinea crearAerolinea(int id, String nombre) {
        Aerolinea nueva = new Aerolinea(id, nombre);
        this.agregarAerolinea(nueva);
        return nueva;
    }

    public void agregarAerolinea(Aerolinea nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misAerolineas.contains(nuevo)) {
            this.misAerolineas.add(nuevo);
        }
    }

    public Aerolinea buscarAerolinea(int id) {
        asegurarListasInicializadas();
        Aerolinea respuesta = null;
        for (Aerolinea actual : this.misAerolineas) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarAerolinea(int id, String nuevoNombre) {
        Aerolinea encontrada = this.buscarAerolinea(id);
        if (encontrada == null) {
            return false;
        }
        encontrada.setNombre(nuevoNombre);
        return true;
    }

    public boolean eliminarAerolinea(Aerolinea vieja) {
        asegurarListasInicializadas();
        return this.misAerolineas.remove(vieja);
    }

    public Municipio crearMunicipio(int id, String nombre, String departamento) {
        Municipio nuevo = new Municipio(id, nombre, departamento);
        this.agregarMunicipio(nuevo);
        return nuevo;
    }

    public void agregarMunicipio(Municipio nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misMunicipios.contains(nuevo)) {
            this.misMunicipios.add(nuevo);
        }
    }

    public Municipio buscarMunicipio(int id) {
        asegurarListasInicializadas();
        Municipio respuesta = null;
        for (Municipio actual : this.misMunicipios) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarMunicipio(int id, String nuevoNombre, String nuevoDepartamento) {
        Municipio encontrado = this.buscarMunicipio(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setNombre(nuevoNombre);
        encontrado.setDepartamento(nuevoDepartamento);
        return true;
    }

    public boolean eliminarMunicipio(Municipio viejo) {
        asegurarListasInicializadas();
        return this.misMunicipios.remove(viejo);
    }

    public Trayecto crearTrayecto(int id, int distanciaKm, Municipio origen, Municipio destino) {
        Trayecto nuevo = new Trayecto(id, distanciaKm);
        nuevo.setMiMunicipioOrigen(origen);
        nuevo.setMiMunicipioDestino(destino);
        if (origen != null) {
            if (origen.getMisTrayectos() == null) {
                origen.setMisTrayectos(new LinkedList<>());
            }
            if (!origen.getMisTrayectos().contains(nuevo)) {
                origen.getMisTrayectos().add(nuevo);
            }
        }
        this.agregarTrayecto(nuevo);
        return nuevo;
    }

    public void agregarTrayecto(Trayecto nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misTrayectos.contains(nuevo)) {
            this.misTrayectos.add(nuevo);
        }
    }

    public Trayecto buscarTrayecto(int id) {
        asegurarListasInicializadas();
        Trayecto respuesta = null;
        for (Trayecto actual : this.misTrayectos) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarTrayecto(int id, int nuevaDistanciaKm) {
        Trayecto encontrado = this.buscarTrayecto(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setDistanciaKm(nuevaDistanciaKm);
        return true;
    }

    public boolean eliminarTrayecto(Trayecto viejo) {
        asegurarListasInicializadas();
        if (viejo == null) return false;
        if (viejo.getMiMunicipioOrigen() != null && viejo.getMiMunicipioOrigen().getMisTrayectos() != null) {
            viejo.getMiMunicipioOrigen().getMisTrayectos().remove(viejo);
        }
        viejo.setMiMunicipioOrigen(null);
        viejo.setMiMunicipioDestino(null);
        return this.misTrayectos.remove(viejo);
    }

    public ServicioTransporte crearServicioTransporte(int id, LocalDateTime inicio, LocalDateTime fin, Double costo,
                                                     Trayecto trayecto, Vehiculo vehiculo) {
        ServicioTransporte nuevo = new ServicioTransporte(id, inicio, fin, costo);
        nuevo.setMiTrayecto(trayecto);
        nuevo.setMiVehiculo(vehiculo);
        if (trayecto != null) {
            if (trayecto.getMisServiciosTransporte() == null) {
                trayecto.setMisServiciosTransporte(new LinkedList<>());
            }
            if (!trayecto.getMisServiciosTransporte().contains(nuevo)) {
                trayecto.getMisServiciosTransporte().add(nuevo);
            }
        }
        if (vehiculo != null) {
            if (vehiculo.getMisServicios() == null) {
                vehiculo.setMisServicios(new LinkedList<>());
            }
            if (!vehiculo.getMisServicios().contains(nuevo)) {
                vehiculo.getMisServicios().add(nuevo);
            }
        }
        this.agregarServicioTransporte(nuevo);
        return nuevo;
    }

    public void agregarServicioTransporte(ServicioTransporte nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misServiciosTransporte.contains(nuevo)) {
            this.misServiciosTransporte.add(nuevo);
        }
    }

    public ServicioTransporte buscarServicioTransporte(int id) {
        asegurarListasInicializadas();
        ServicioTransporte respuesta = null;
        for (ServicioTransporte actual : this.misServiciosTransporte) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarServicioTransporte(int id, LocalDateTime inicio, LocalDateTime fin, Double costo) {
        ServicioTransporte encontrado = this.buscarServicioTransporte(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setFechaInicio(inicio);
        encontrado.setFechaFin(fin);
        encontrado.setCosto(costo);
        return true;
    }

    public boolean eliminarServicioTransporte(ServicioTransporte viejo) {
        asegurarListasInicializadas();
        if (viejo == null) return false;
        if (viejo.getMiTrayecto() != null && viejo.getMiTrayecto().getMisServiciosTransporte() != null) {
            viejo.getMiTrayecto().getMisServiciosTransporte().remove(viejo);
        }
        if (viejo.getMiVehiculo() != null && viejo.getMiVehiculo().getMisServicios() != null) {
            viejo.getMiVehiculo().getMisServicios().remove(viejo);
        }
        viejo.setMiTrayecto(null);
        viejo.setMiVehiculo(null);
        return this.misServiciosTransporte.remove(viejo);
    }

    public ActividadTuristica crearActividad(int id, String nombre, String descripcion, Municipio municipio) {
        ActividadTuristica nueva = new ActividadTuristica(id, nombre, descripcion);
        if (municipio != null) {
            nueva.setMiMunicipio(municipio);
            if (municipio.getMisactividadesTuristicas() == null) {
                municipio.setMisactividadesTuristicas(new LinkedList<>());
            }
            if (!municipio.getMisactividadesTuristicas().contains(nueva)) {
                municipio.getMisactividadesTuristicas().add(nueva);
            }
        }
        this.agregarActividad(nueva);
        return nueva;
    }

    public void agregarActividad(ActividadTuristica nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misActividades.contains(nuevo)) {
            this.misActividades.add(nuevo);
        }
    }

    public ActividadTuristica buscarActividad(int id) {
        asegurarListasInicializadas();
        ActividadTuristica respuesta = null;
        for (ActividadTuristica actual : this.misActividades) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarActividad(int id, String nuevoNombre, String nuevaDescripcion) {
        ActividadTuristica encontrada = this.buscarActividad(id);
        if (encontrada == null) {
            return false;
        }
        encontrada.setNombre(nuevoNombre);
        encontrada.setDescripcion(nuevaDescripcion);
        return true;
    }

    public boolean eliminarActividad(ActividadTuristica vieja) {
        asegurarListasInicializadas();
        if (vieja == null) return false;
        if (vieja.getMisPlanActividades() != null) {
            for (PlanActividad pa : new LinkedList<>(vieja.getMisPlanActividades())) {
                this.eliminarPlanActividad(pa);
            }
        }
        if (vieja.getMisAsignaciones() != null) {
            for (AsignacionTour a : new LinkedList<>(vieja.getMisAsignaciones())) {
                this.eliminarAsignacion(a);
            }
        }
        if (vieja.getMiMunicipio() != null && vieja.getMiMunicipio().getMisactividadesTuristicas() != null) {
            vieja.getMiMunicipio().getMisactividadesTuristicas().remove(vieja);
        }
        vieja.setMiMunicipio(null);
        return this.misActividades.remove(vieja);
    }

    public Viaje crearViaje(int id, LocalDateTime inicio, LocalDateTime fin, Cliente titular) {
        Viaje nuevo = new Viaje(id, inicio, fin);
        if (titular != null) {
            nuevo.crearParticipante(id * 100 + 1, "Titular", titular);
        }
        this.agregarViaje(nuevo);
        return nuevo;
    }

    public void agregarViaje(Viaje nuevo) {
        asegurarListasInicializadas();
        if (nuevo != null && !this.misViajes.contains(nuevo)) {
            this.misViajes.add(nuevo);
        }
    }

    public Viaje buscarViaje(int id) {
        asegurarListasInicializadas();
        Viaje respuesta = null;
        for (Viaje actual : this.misViajes) {
            if (actual != null && actual.getId() == id) {
                respuesta = actual;
            }
        }
        return respuesta;
    }

    public boolean actualizarViaje(int id, LocalDateTime nuevaFechaInicio, LocalDateTime nuevaFechaFin) {
        Viaje encontrado = this.buscarViaje(id);
        if (encontrado == null) {
            return false;
        }
        encontrado.setFechaInicio(nuevaFechaInicio);
        encontrado.setFechaFin(nuevaFechaFin);
        return true;
    }

    public boolean eliminarViaje(Viaje viejo) {
        asegurarListasInicializadas();
        if (viejo == null) return false;
        if (viejo.getMisItinerariosTransporte() != null) {
            for (ItinerarioTransporte it : new LinkedList<>(viejo.getMisItinerariosTransporte())) {
                this.eliminarTramo(it);
            }
        }
        if (viejo.getMisPlanesContratados() != null) {
            for (PlanContratado pc : new LinkedList<>(viejo.getMisPlanesContratados())) {
                this.eliminarPlanContratado(pc);
            }
        }
        if (viejo.getMisParticipantes() != null) {
            for (Participante p : new LinkedList<>(viejo.getMisParticipantes())) {
                this.eliminarParticipante(p);
            }
        }
        return this.misViajes.remove(viejo);
    }

    public void reconstruirReferencias() {
        asegurarListasInicializadas();

        for (Municipio actual : this.misMunicipios) {
            if (actual == null) continue;
            if (actual.getMisHoteles() == null) actual.setMisHoteles(new LinkedList<>());
            if (actual.getMisactividadesTuristicas() == null) actual.setMisactividadesTuristicas(new LinkedList<>());
            if (actual.getMisMunicipios() == null) actual.setMisMunicipios(new LinkedList<>());
            if (actual.getMisTrayectos() == null) actual.setMisTrayectos(new LinkedList<>());

            for (Hotel h : actual.getMisHoteles()) {
                if (h != null) {
                    h.setMiMunicipio(actual);
                }
            }
            for (ActividadTuristica a : actual.getMisactividadesTuristicas()) {
                if (a != null) {
                    a.setMiMunicipio(actual);
                }
            }
        }

        for (Hotel actual : this.misHoteles) {
            if (actual == null) continue;
            if (actual.getMishabitaciones() == null) actual.setMishabitaciones(new LinkedList<>());
            if (actual.getMiscarros() == null) actual.setMiscarros(new LinkedList<>());

            if (actual.getMiMunicipio() != null) {
                Municipio muniReal = buscarMunicipio(actual.getMiMunicipio().getId());
                if (muniReal != null) {
                    actual.setMiMunicipio(muniReal);
                    if (muniReal.getMisHoteles() == null) muniReal.setMisHoteles(new LinkedList<>());
                    if (!muniReal.getMisHoteles().contains(actual)) {
                        muniReal.getMisHoteles().add(actual);
                    }
                }
            }

            for (Habitacion hab : actual.getMishabitaciones()) {
                if (hab != null) {
                    hab.setMiHotel(actual);
                    if (hab.getMisReservas() == null) hab.setMisReservas(new LinkedList<>());
                }
            }
            for (Carro c : actual.getMiscarros()) {
                if (c != null) {
                    c.setMiHotel(actual);
                    if (c.getMisServicios() == null) c.setMisServicios(new LinkedList<>());
                }
            }
        }

        for (Aerolinea actual : this.misAerolineas) {
            if (actual == null) continue;
            if (actual.getMisAeronaves() == null) actual.setMisAeronaves(new LinkedList<>());

            for (Aeronave nave : actual.getMisAeronaves()) {
                if (nave != null) {
                    nave.setMiAerolinea(actual);
                    if (nave.getMisServicios() == null) nave.setMisServicios(new LinkedList<>());
                }
            }
        }

        for (Trayecto actual : this.misTrayectos) {
            if (actual == null) continue;
            if (actual.getMisServiciosTransporte() == null) actual.setMisServiciosTransporte(new LinkedList<>());
            if (actual.getMisItinerariosTransporte() == null) actual.setMisItinerariosTransporte(new LinkedList<>());

            if (actual.getMiMunicipioOrigen() != null) {
                Municipio origenReal = buscarMunicipio(actual.getMiMunicipioOrigen().getId());
                if (origenReal != null) actual.setMiMunicipioOrigen(origenReal);
            }
            if (actual.getMiMunicipioDestino() != null) {
                Municipio destinoReal = buscarMunicipio(actual.getMiMunicipioDestino().getId());
                if (destinoReal != null) actual.setMiMunicipioDestino(destinoReal);
            }

            for (ServicioTransporte st : actual.getMisServiciosTransporte()) {
                if (st != null) {
                    st.setMiTrayecto(actual);
                }
            }
        }

        for (ServicioTransporte actual : this.misServiciosTransporte) {
            if (actual == null) continue;
            if (actual.getMisItinerariosTransporte() == null) actual.setMisItinerariosTransporte(new LinkedList<>());

            if (actual.getMiTrayecto() != null) {
                Trayecto trayectoReal = buscarTrayecto(actual.getMiTrayecto().getId());
                if (trayectoReal != null) {
                    actual.setMiTrayecto(trayectoReal);
                    if (trayectoReal.getMisServiciosTransporte() == null) {
                        trayectoReal.setMisServiciosTransporte(new LinkedList<>());
                    }
                    if (!trayectoReal.getMisServiciosTransporte().contains(actual)) {
                        trayectoReal.getMisServiciosTransporte().add(actual);
                    }
                }
            }

            if (actual.getMiVehiculo() != null) {
                if (actual.getMiVehiculo().getMisServicios() == null) {
                    actual.getMiVehiculo().setMisServicios(new LinkedList<>());
                }
                if (!actual.getMiVehiculo().getMisServicios().contains(actual)) {
                    actual.getMiVehiculo().getMisServicios().add(actual);
                }
            }

            for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
                if (it != null) {
                    it.setMiServicioTransporte(actual);
                }
            }
        }

        for (Plan actual : this.misPlanes) {
            if (actual == null) continue;
            if (actual.getMisPlanActividades() == null) actual.setMisPlanActividades(new LinkedList<>());
            if (actual.getMisPlanesContratados() == null) actual.setMisPlanesContratados(new LinkedList<>());

            for (PlanActividad pa : actual.getMisPlanActividades()) {
                if (pa != null) {
                    pa.setMiPlan(actual);
                    if (pa.getMiActividadTuristica() != null) {
                        ActividadTuristica actReal = buscarActividad(pa.getMiActividadTuristica().getId());
                        if (actReal != null) pa.setMiActividadTuristica(actReal);
                        if (pa.getMiActividadTuristica().getMisPlanActividades() == null) {
                            pa.getMiActividadTuristica().setMisPlanActividades(new LinkedList<>());
                        }
                        if (!pa.getMiActividadTuristica().getMisPlanActividades().contains(pa)) {
                            pa.getMiActividadTuristica().getMisPlanActividades().add(pa);
                        }
                    }
                }
            }
            for (PlanContratado pc : actual.getMisPlanesContratados()) {
                if (pc != null) {
                    pc.setMiPlan(actual);
                }
            }
        }

        for (Usuario actual : this.misUsuarios) {
            if (actual instanceof Guia guia) {
                if (guia.getMisAsignaciones() == null) guia.setMisAsignaciones(new LinkedList<>());
                for (AsignacionTour asig : guia.getMisAsignaciones()) {
                    if (asig != null) {
                        asig.setMiGuia(guia);
                        if (asig.getMiActividadTuristica() != null) {
                            ActividadTuristica actReal = buscarActividad(asig.getMiActividadTuristica().getId());
                            if (actReal != null) asig.setMiActividadTuristica(actReal);
                            if (asig.getMiActividadTuristica().getMisAsignaciones() == null) {
                                asig.getMiActividadTuristica().setMisAsignaciones(new LinkedList<>());
                            }
                            if (!asig.getMiActividadTuristica().getMisAsignaciones().contains(asig)) {
                                asig.getMiActividadTuristica().getMisAsignaciones().add(asig);
                            }
                        }
                    }
                }
            } else if (actual instanceof Cliente cliente) {
                if (cliente.getMisParticipantes() == null) cliente.setMisParticipantes(new LinkedList<>());
            }
        }

        for (Viaje actual : this.misViajes) {
            if (actual == null) continue;
            if (actual.getMisParticipantes() == null) actual.setMisParticipantes(new LinkedList<>());
            if (actual.getMisPlanesContratados() == null) actual.setMisPlanesContratados(new LinkedList<>());
            if (actual.getMisItinerariosTransporte() == null) actual.setMisItinerariosTransporte(new LinkedList<>());

            for (Participante p : actual.getMisParticipantes()) {
                if (p != null) {
                    p.setMiViaje(actual);
                    if (p.getMiCliente() != null) {
                        Usuario uReal = buscarUsuario(p.getMiCliente().getId());
                        if (uReal instanceof Cliente cliReal) {
                            p.setMiCliente(cliReal);
                            if (cliReal.getMisParticipantes() == null) {
                                cliReal.setMisParticipantes(new LinkedList<>());
                            }
                            if (!cliReal.getMisParticipantes().contains(p)) {
                                cliReal.getMisParticipantes().add(p);
                            }
                        }
                    }
                }
            }
            for (PlanContratado pc : actual.getMisPlanesContratados()) {
                if (pc != null) {
                    pc.setMiViaje(actual);
                    if (pc.getMiPlan() != null) {
                        Plan planReal = buscarPlan(pc.getMiPlan().getId());
                        if (planReal != null) pc.setMiPlan(planReal);
                        if (pc.getMiPlan().getMisPlanesContratados() == null) {
                            pc.getMiPlan().setMisPlanesContratados(new LinkedList<>());
                        }
                        if (!pc.getMiPlan().getMisPlanesContratados().contains(pc)) {
                            pc.getMiPlan().getMisPlanesContratados().add(pc);
                        }
                    }
                }
            }
            for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
                if (it == null) continue;
                it.setMiViaje(actual);
                if (it.getMisReservas() == null) it.setMisReservas(new LinkedList<>());

                if (it.getMiTrayecto() != null) {
                    Trayecto trayectoReal = buscarTrayecto(it.getMiTrayecto().getId());
                    if (trayectoReal != null) it.setMiTrayecto(trayectoReal);
                    if (it.getMiTrayecto().getMisItinerariosTransporte() == null) {
                        it.getMiTrayecto().setMisItinerariosTransporte(new LinkedList<>());
                    }
                    if (!it.getMiTrayecto().getMisItinerariosTransporte().contains(it)) {
                        it.getMiTrayecto().getMisItinerariosTransporte().add(it);
                    }
                }
                if (it.getMiServicioTransporte() != null) {
                    ServicioTransporte stReal = buscarServicioTransporte(it.getMiServicioTransporte().getId());
                    if (stReal != null) it.setMiServicioTransporte(stReal);
                }
                for (ReservaHabitacion r : it.getMisReservas()) {
                    if (r != null) {
                        r.setMiItinerarioTransporte(it);
                        if (r.getMiHabitacion() != null) {
                            Habitacion habReal = buscarHabitacionPorId(r.getMiHabitacion().getId());
                            if (habReal != null) r.setMiHabitacion(habReal);
                            if (r.getMiHabitacion().getMisReservas() == null) {
                                r.getMiHabitacion().setMisReservas(new LinkedList<>());
                            }
                            if (!r.getMiHabitacion().getMisReservas().contains(r)) {
                                r.getMiHabitacion().getMisReservas().add(r);
                            }
                        }
                    }
                }
            }
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LinkedList<Usuario> getMisUsuarios() { return misUsuarios; }
    public void setMisUsuarios(LinkedList<Usuario> misUsuarios) { this.misUsuarios = misUsuarios; }
    public LinkedList<Hotel> getMisHoteles() { return misHoteles; }
    public void setMisHoteles(LinkedList<Hotel> misHoteles) { this.misHoteles = misHoteles; }
    public LinkedList<Plan> getMisPlanes() { return misPlanes; }
    public void setMisPlanes(LinkedList<Plan> misPlanes) { this.misPlanes = misPlanes; }
    public LinkedList<Aerolinea> getMisAerolineas() { return misAerolineas; }
    public void setMisAerolineas(LinkedList<Aerolinea> misAerolineas) { this.misAerolineas = misAerolineas; }
    public LinkedList<Municipio> getMisMunicipios() { return misMunicipios; }
    public void setMisMunicipios(LinkedList<Municipio> misMunicipios) { this.misMunicipios = misMunicipios; }
    public LinkedList<Trayecto> getMisTrayectos() { return misTrayectos; }
    public void setMisTrayectos(LinkedList<Trayecto> misTrayectos) { this.misTrayectos = misTrayectos; }
    public LinkedList<ServicioTransporte> getMisServiciosTransporte() { return misServiciosTransporte; }
    public void setMisServiciosTransporte(LinkedList<ServicioTransporte> misServiciosTransporte) { this.misServiciosTransporte = misServiciosTransporte; }
    public LinkedList<ActividadTuristica> getMisActividades() { return misActividades; }
    public void setMisActividades(LinkedList<ActividadTuristica> misActividades) { this.misActividades = misActividades; }
    public LinkedList<Viaje> getMisViajes() { return misViajes; }
    public void setMisViajes(LinkedList<Viaje> misViajes) { this.misViajes = misViajes; }
}
