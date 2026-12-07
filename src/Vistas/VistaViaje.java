package Vistas;

import Modelos.*;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Scanner;

public class VistaViaje {
    Agencia laAgencia;

    public VistaViaje(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Gestion de Viajes ---");
                System.out.println("1. Listar viajes");
                System.out.println("2. Buscar viaje");
                System.out.println("3. Crear viaje");
                System.out.println("4. Actualizar viaje");
                System.out.println("5. Eliminar viaje");
                System.out.println("6. Gestionar participantes");
                System.out.println("7. Gestionar tramos");
                System.out.println("8. Gestionar reservas de habitaciones");
                System.out.println("9. Gestionar planes contratados");
                System.out.println("0. Salir");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarViajes();
                } else if (opcion == 2) {
                    this.buscarViaje();
                } else if (opcion == 3) {
                    this.crearViaje();
                } else if (opcion == 4) {
                    this.actualizarViaje();
                } else if (opcion == 5) {
                    this.eliminarViaje();
                } else if (opcion == 6) {
                    this.menuParticipantes();
                } else if (opcion == 7) {
                    this.menuTramos();
                } else if (opcion == 8) {
                    this.menuReservas();
                } else if (opcion == 9) {
                    this.menuPlanesContratados();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Ingrese una opcion valida");
                }
            } catch (Exception e) {
                System.out.println("Error");
                lector.nextLine();
            }
        }
    }

    public void listarViajes() {
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            System.out.println("ID: " + actual.getId()
                    + " | Inicio: " + actual.getFechaInicio()
                    + " | Fin: " + actual.getFechaFin()
                    + " | Participantes: " + actual.getMisParticipantes().size()
                    + " | Tramos: " + actual.getMisItinerariosTransporte().size()
                    + " | Planes: " + actual.getMisPlanesContratados().size());
        }
    }

    public void buscarViaje() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id del viaje a buscar: ");
        try {
            int id = lector.nextInt();
            Viaje encontrado = this.laAgencia.buscarViaje(id);
            if (encontrado == null) {
                System.out.println("Viaje no encontrado");
            } else {
                System.out.println("ID: " + encontrado.getId()
                        + " | Inicio: " + encontrado.getFechaInicio()
                        + " | Fin: " + encontrado.getFechaFin());
                for (Participante part : encontrado.getMisParticipantes()) {
                    String nombreCli = "Sin cliente";
                    if (part.getMiCliente() != null) {
                        nombreCli = part.getMiCliente().getNombre();
                    }
                    System.out.println("  Participante [" + part.getId() + "] " + nombreCli + " (" + part.getRol() + ")");
                }
                for (ItinerarioTransporte it : encontrado.getMisItinerariosTransporte()) {
                    String tipoVeh = "Sin vehiculo";
                    if (it.getMiServicioTransporte() != null && it.getMiServicioTransporte().getMiVehiculo() != null) {
                        if (it.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave) {
                            tipoVeh = "Aereo";
                        } else if (it.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                            tipoVeh = "Terrestre";
                        }
                    }
                    System.out.println("  Tramo [" + it.getId() + "] Orden: " + it.getOrden() + " | Tipo: " + tipoVeh);
                }
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void crearViaje() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del cliente titular: ");
            int idCliente = lector.nextInt();
            Usuario usuario = this.laAgencia.buscarUsuario(idCliente);
            if (!(usuario instanceof Cliente)) {
                System.out.println("Cliente no encontrado");
                return;
            }
            Cliente titular = (Cliente) usuario;

            System.out.println("Ingrese el id del viaje: ");
            int id = lector.nextInt();
            System.out.println("Ingrese fecha inicio (ejemplo 2026-12-10T08:00): ");
            LocalDateTime inicio = LocalDateTime.parse(lector.next());
            System.out.println("Ingrese fecha fin (ejemplo 2026-12-15T18:00): ");
            LocalDateTime fin = LocalDateTime.parse(lector.next());

            Viaje nuevo = new Viaje(id, inicio, fin);
            Participante part = new Participante("Titular", id * 100 + 1);
            part.setMiCliente(titular);
            part.setMiViaje(nuevo);
            nuevo.getMisParticipantes().add(part);
            titular.agregarParticipante(part);

            this.laAgencia.agregarViaje(nuevo);
        } catch (Exception e) {
            System.out.println("Error en la creacion del viaje");
        }
    }

    public void actualizarViaje() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id del viaje a actualizar: ");
        try {
            int id = lector.nextInt();
            Viaje encontrado = this.laAgencia.buscarViaje(id);
            if (encontrado == null) {
                System.out.println("Viaje no encontrado");
            } else {
                System.out.println("Ingrese nueva fecha inicio (ejemplo 2026-12-10T08:00): ");
                encontrado.setFechaInicio(LocalDateTime.parse(lector.next()));
                System.out.println("Ingrese nueva fecha fin (ejemplo 2026-12-15T18:00): ");
                encontrado.setFechaFin(LocalDateTime.parse(lector.next()));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarViaje() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id del viaje a eliminar: ");
        try {
            int id = lector.nextInt();
            Viaje encontrado = this.laAgencia.buscarViaje(id);
            if (encontrado == null) {
                System.out.println("Viaje no encontrado");
            } else {
                this.laAgencia.eliminarViaje(encontrado);
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void agregarParticipante() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del viaje: ");
            Viaje viaje = this.laAgencia.buscarViaje(lector.nextInt());
            System.out.println("Ingrese el id del cliente: ");
            Usuario u = this.laAgencia.buscarUsuario(lector.nextInt());

            if (viaje == null || !(u instanceof Cliente)) {
                System.out.println("Viaje o cliente no encontrados");
                return;
            }
            System.out.println("Ingrese el id del participante: ");
            int idPart = lector.nextInt();
            System.out.println("Ingrese el rol (ej. Acompanante): ");
            String rol = lector.next();

            Cliente cliente = (Cliente) u;
            Participante nuevo = new Participante(rol, idPart);
            nuevo.setMiCliente(cliente);
            nuevo.setMiViaje(viaje);
            viaje.getMisParticipantes().add(nuevo);
            cliente.agregarParticipante(nuevo);
        } catch (Exception e) {
            System.out.println("Error al agregar participante");
        }
    }

    public void agregarTramo() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del viaje: ");
            Viaje viaje = this.laAgencia.buscarViaje(lector.nextInt());
            System.out.println("Ingrese el id del trayecto: ");
            Trayecto trayecto = this.laAgencia.buscarTrayecto(lector.nextInt());
            System.out.println("Ingrese el id del servicio de transporte: ");
            ServicioTransporte servicio = this.laAgencia.buscarServicioTransporte(lector.nextInt());

            if (viaje == null || trayecto == null || servicio == null) {
                System.out.println("Datos no encontrados");
                return;
            }
            System.out.println("Ingrese el id del tramo (ItinerarioTransporte): ");
            int idIt = lector.nextInt();
            System.out.println("Ingrese el orden: ");
            String orden = lector.next();

            ItinerarioTransporte nuevo = new ItinerarioTransporte(idIt, orden);
            nuevo.setMiViaje(viaje);
            nuevo.setMiTrayecto(trayecto);
            nuevo.setMiServicioTransporte(servicio);

            viaje.getMisItinerariosTransporte().add(nuevo);
            trayecto.getMisItinerariosTransporte().add(nuevo);
            servicio.getMisItinerariosTransporte().add(nuevo);
        } catch (Exception e) {
            System.out.println("Error al agregar tramo");
        }
    }

    public void reservarHabitacion() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del viaje: ");
            Viaje viaje = this.laAgencia.buscarViaje(lector.nextInt());
            if (viaje == null) {
                System.out.println("Viaje no encontrado");
                return;
            }

            System.out.println("Ingrese el id del tramo: ");
            int idIt = lector.nextInt();
            ItinerarioTransporte tramo = null;
            for (ItinerarioTransporte actual : viaje.getMisItinerariosTransporte()) {
                if (actual.getId() == idIt) {
                    tramo = actual;
                }
            }
            if (tramo == null) {
                System.out.println("Tramo no encontrado en ese viaje");
                return;
            }

            System.out.println("Ingrese el id del hotel: ");
            Hotel hotel = this.laAgencia.buscarHotel(lector.nextInt());
            if (hotel == null) {
                System.out.println("Hotel no encontrado");
                return;
            }

            System.out.println("Ingrese el id de la habitacion: ");
            Habitacion habitacion = hotel.buscarHabitacion(lector.nextInt());
            if (habitacion == null) {
                System.out.println("Habitacion no encontrada");
                return;
            }

            System.out.println("Ingrese el costo de la reserva: ");
            double costo = lector.nextDouble();
            System.out.println("Ingrese fecha entrada (ejemplo 2026-12-10T15:00): ");
            LocalDateTime entrada = LocalDateTime.parse(lector.next());
            System.out.println("Ingrese fecha salida (ejemplo 2026-12-12T12:00): ");
            LocalDateTime salida = LocalDateTime.parse(lector.next());

            ReservaHabitacion nueva = new ReservaHabitacion(costo, entrada, salida);
            nueva.setMiItinerarioTransporte(tramo);
            nueva.setMiHabitacion(habitacion);

            tramo.getMisReservas().add(nueva);
            habitacion.agregarReserva(nueva);
        } catch (Exception e) {
            System.out.println("Error al reservar habitacion");
        }
    }

    public void contratarPlan() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del viaje: ");
            Viaje viaje = this.laAgencia.buscarViaje(lector.nextInt());
            System.out.println("Ingrese el id del plan: ");
            Plan plan = this.laAgencia.buscarPlan(lector.nextInt());

            if (viaje == null || plan == null) {
                System.out.println("Viaje o plan no encontrados");
                return;
            }
            System.out.println("Ingrese el costo del plan contratado: ");
            double costo = lector.nextDouble();
            System.out.println("Ingrese fecha contratacion (ejemplo 2026-12-05T10:00): ");
            LocalDateTime fecha = LocalDateTime.parse(lector.next());

            PlanContratado nuevo = new PlanContratado(costo, fecha);
            nuevo.setMiViaje(viaje);
            nuevo.setMiPlan(plan);

            viaje.getMisPlanesContratados().add(nuevo);
            plan.getMisPlanesContratados().add(nuevo);
        } catch (Exception e) {
            System.out.println("Error al contratar plan");
        }
    }

    private Viaje pedirViaje(Scanner lector) {
        System.out.println("Ingrese el id del viaje: ");
        Viaje viaje = this.laAgencia.buscarViaje(lector.nextInt());
        if (viaje == null) {
            System.out.println("Viaje no encontrado");
        }
        return viaje;
    }

    private String nombreMunicipio(Municipio m) {
        if (m == null) {
            return "?";
        }
        return m.getNombre();
    }

    private ItinerarioTransporte buscarTramoEnViaje(Viaje viaje, int idTramo) {
        for (ItinerarioTransporte actual : viaje.getMisItinerariosTransporte()) {
            if (actual.getId() == idTramo) {
                return actual;
            }
        }
        return null;
    }

    private LinkedList<ReservaHabitacion> reservasDelViaje(Viaje viaje) {
        LinkedList<ReservaHabitacion> todas = new LinkedList<ReservaHabitacion>();
        for (ItinerarioTransporte it : viaje.getMisItinerariosTransporte()) {
            todas.addAll(it.getMisReservas());
        }
        return todas;
    }

    private String describirTramo(ItinerarioTransporte it) {
        String ruta = "sin trayecto";
        if (it.getMiTrayecto() != null) {
            ruta = nombreMunicipio(it.getMiTrayecto().getMiMunicipioOrigen())
                    + " -> " + nombreMunicipio(it.getMiTrayecto().getMiMunicipioDestino());
        }
        String servicio = "sin servicio";
        if (it.getMiServicioTransporte() != null) {
            ServicioTransporte st = it.getMiServicioTransporte();
            servicio = "servicio " + st.getId();
            if (st.getMiVehiculo() != null) {
                servicio = servicio + " (" + st.getMiVehiculo().getTipoTransporte()
                        + ", " + st.getMiVehiculo().getEmpresaProveedora() + ")";
            }
        }
        return "Tramo [" + it.getId() + "] Orden: " + it.getOrden() + " | " + ruta + " | " + servicio
                + " | Reservas: " + it.getMisReservas().size();
    }

    private String describirReserva(ReservaHabitacion r) {
        String hab = "sin habitacion";
        if (r.getMiHabitacion() != null) {
            hab = "Hab. " + r.getMiHabitacion().getNumero();
            if (r.getMiHabitacion().getMiHotel() != null) {
                hab = hab + " de " + r.getMiHabitacion().getMiHotel().getNombre();
            }
        }
        String tramo = "?";
        if (r.getMiItinerarioTransporte() != null) {
            tramo = String.valueOf(r.getMiItinerarioTransporte().getId());
        }
        return "Tramo " + tramo + " | " + hab + " | Costo: " + r.getCosto()
                + " | Entrada: " + r.getFechaEntrada() + " | Salida: " + r.getFechaSalida();
    }

    public void menuParticipantes() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Participantes ---");
                System.out.println("1. Listar participantes de un viaje");
                System.out.println("2. Buscar participante");
                System.out.println("3. Agregar participante a un viaje");
                System.out.println("4. Actualizar participante");
                System.out.println("5. Eliminar participante");
                System.out.println("0. Volver");
                int opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarParticipantes();
                } else if (opcion == 2) {
                    this.buscarParticipante();
                } else if (opcion == 3) {
                    this.agregarParticipante();
                } else if (opcion == 4) {
                    this.actualizarParticipante();
                } else if (opcion == 5) {
                    this.eliminarParticipante();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Ingrese una opcion valida");
                }
            } catch (Exception e) {
                System.out.println("Error");
                lector.nextLine();
            }
        }
    }

    private String describirParticipante(Participante p) {
        String cliente = "Sin cliente";
        if (p.getMiCliente() != null) {
            cliente = p.getMiCliente().getNombre() + " (id " + p.getMiCliente().getId() + ")";
        }
        return "Participante [" + p.getId() + "] " + cliente + " - Rol: " + p.getRol();
    }

    private Participante buscarParticipanteEnViaje(Viaje viaje, int idParticipante) {
        for (Participante p : viaje.getMisParticipantes()) {
            if (p.getId() == idParticipante) {
                return p;
            }
        }
        return null;
    }

    public void listarParticipantes() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            if (viaje.getMisParticipantes().isEmpty()) {
                System.out.println("El viaje no tiene participantes");
            }
            for (Participante p : viaje.getMisParticipantes()) {
                System.out.println(this.describirParticipante(p));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void buscarParticipante() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            System.out.println("Ingrese el id del participante: ");
            Participante p = this.buscarParticipanteEnViaje(viaje, lector.nextInt());
            if (p == null) {
                System.out.println("Participante no encontrado en ese viaje");
            } else {
                System.out.println(this.describirParticipante(p));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void actualizarParticipante() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            System.out.println("Ingrese el id del participante a actualizar: ");
            Participante p = this.buscarParticipanteEnViaje(viaje, lector.nextInt());
            if (p == null) {
                System.out.println("Participante no encontrado en ese viaje");
                return;
            }
            System.out.println("Ingrese el nuevo rol: ");
            p.setRol(lector.next());

            System.out.println("Ingrese el id del nuevo cliente (0 para mantener el actual): ");
            int idCliente = lector.nextInt();
            if (idCliente != 0) {
                Usuario u = this.laAgencia.buscarUsuario(idCliente);
                if (u instanceof Cliente) {
                    Cliente nuevoCliente = (Cliente) u;
                    if (p.getMiCliente() != null && p.getMiCliente().getMisParticipantes() != null) {
                        p.getMiCliente().getMisParticipantes().remove(p);
                    }
                    p.setMiCliente(nuevoCliente);
                    nuevoCliente.agregarParticipante(p);
                } else {
                    System.out.println("Cliente no encontrado, se mantiene el actual");
                }
            }
            System.out.println("Participante actualizado");
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarParticipante() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            System.out.println("Ingrese el id del participante a eliminar: ");
            Participante p = this.buscarParticipanteEnViaje(viaje, lector.nextInt());
            if (p == null) {
                System.out.println("Participante no encontrado en ese viaje");
            } else {
                viaje.eliminarParticipante(p);
                System.out.println("Participante eliminado");
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void menuTramos() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Tramos del viaje ---");
                System.out.println("1. Listar tramos de un viaje");
                System.out.println("2. Buscar tramo");
                System.out.println("3. Agregar tramo a un viaje");
                System.out.println("4. Actualizar tramo");
                System.out.println("5. Eliminar tramo");
                System.out.println("0. Volver");
                int opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarTramos();
                } else if (opcion == 2) {
                    this.buscarTramo();
                } else if (opcion == 3) {
                    this.agregarTramo();
                } else if (opcion == 4) {
                    this.actualizarTramo();
                } else if (opcion == 5) {
                    this.eliminarTramo();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Ingrese una opcion valida");
                }
            } catch (Exception e) {
                System.out.println("Error");
                lector.nextLine();
            }
        }
    }

    public void listarTramos() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            if (viaje.getMisItinerariosTransporte().isEmpty()) {
                System.out.println("El viaje no tiene tramos");
            }
            for (ItinerarioTransporte it : viaje.getMisItinerariosTransporte()) {
                System.out.println(this.describirTramo(it));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void buscarTramo() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            System.out.println("Ingrese el id del tramo: ");
            ItinerarioTransporte it = this.buscarTramoEnViaje(viaje, lector.nextInt());
            if (it == null) {
                System.out.println("Tramo no encontrado en ese viaje");
            } else {
                System.out.println(this.describirTramo(it));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void actualizarTramo() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            System.out.println("Ingrese el id del tramo a actualizar: ");
            ItinerarioTransporte it = this.buscarTramoEnViaje(viaje, lector.nextInt());
            if (it == null) {
                System.out.println("Tramo no encontrado en ese viaje");
                return;
            }
            System.out.println("Ingrese el nuevo orden: ");
            it.setOrden(lector.next());

            System.out.println("Ingrese el id del nuevo trayecto (0 para mantener el actual): ");
            int idTrayecto = lector.nextInt();
            if (idTrayecto != 0) {
                Trayecto nuevo = this.laAgencia.buscarTrayecto(idTrayecto);
                if (nuevo == null) {
                    System.out.println("Trayecto no encontrado, se mantiene el actual");
                } else {
                    if (it.getMiTrayecto() != null && it.getMiTrayecto().getMisItinerariosTransporte() != null) {
                        it.getMiTrayecto().getMisItinerariosTransporte().remove(it);
                    }
                    it.setMiTrayecto(nuevo);
                    nuevo.getMisItinerariosTransporte().add(it);
                }
            }

            System.out.println("Ingrese el id del nuevo servicio de transporte (0 para mantener el actual): ");
            int idServicio = lector.nextInt();
            if (idServicio != 0) {
                ServicioTransporte nuevo = this.laAgencia.buscarServicioTransporte(idServicio);
                if (nuevo == null) {
                    System.out.println("Servicio no encontrado, se mantiene el actual");
                } else {
                    if (it.getMiServicioTransporte() != null
                            && it.getMiServicioTransporte().getMisItinerariosTransporte() != null) {
                        it.getMiServicioTransporte().getMisItinerariosTransporte().remove(it);
                    }
                    it.setMiServicioTransporte(nuevo);
                    nuevo.getMisItinerariosTransporte().add(it);
                }
            }
            System.out.println("Tramo actualizado");
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarTramo() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            System.out.println("Ingrese el id del tramo a eliminar (se eliminan tambien sus reservas): ");
            ItinerarioTransporte it = this.buscarTramoEnViaje(viaje, lector.nextInt());
            if (it == null) {
                System.out.println("Tramo no encontrado en ese viaje");
            } else {
                viaje.eliminarTramo(it);
                System.out.println("Tramo eliminado");
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void menuReservas() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Reservas de habitaciones ---");
                System.out.println("1. Listar reservas de un viaje");
                System.out.println("2. Buscar reserva");
                System.out.println("3. Reservar habitacion en un tramo");
                System.out.println("4. Actualizar reserva");
                System.out.println("5. Eliminar reserva");
                System.out.println("0. Volver");
                int opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarReservas();
                } else if (opcion == 2) {
                    this.buscarReserva();
                } else if (opcion == 3) {
                    this.reservarHabitacion();
                } else if (opcion == 4) {
                    this.actualizarReserva();
                } else if (opcion == 5) {
                    this.eliminarReserva();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Ingrese una opcion valida");
                }
            } catch (Exception e) {
                System.out.println("Error");
                lector.nextLine();
            }
        }
    }

    public void listarReservas() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            LinkedList<ReservaHabitacion> todas = this.reservasDelViaje(viaje);
            if (todas.isEmpty()) {
                System.out.println("El viaje no tiene reservas");
            }
            int numero = 1;
            for (ReservaHabitacion r : todas) {
                System.out.println(numero + ". " + this.describirReserva(r));
                numero++;
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    private ReservaHabitacion pedirReserva(Scanner lector, Viaje viaje) {
        LinkedList<ReservaHabitacion> todas = this.reservasDelViaje(viaje);
        if (todas.isEmpty()) {
            System.out.println("El viaje no tiene reservas");
            return null;
        }
        int numero = 1;
        for (ReservaHabitacion r : todas) {
            System.out.println(numero + ". " + this.describirReserva(r));
            numero++;
        }
        System.out.println("Ingrese el numero de la reserva: ");
        int elegida = lector.nextInt();
        if (elegida < 1 || elegida > todas.size()) {
            System.out.println("Numero de reserva no valido");
            return null;
        }
        return todas.get(elegida - 1);
    }

    public void buscarReserva() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            ReservaHabitacion r = this.pedirReserva(lector, viaje);
            if (r != null) {
                System.out.println(this.describirReserva(r));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void actualizarReserva() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            ReservaHabitacion r = this.pedirReserva(lector, viaje);
            if (r == null) {
                return;
            }

            System.out.println("Ingrese el nuevo costo: ");
            double costo = lector.nextDouble();
            System.out.println("Ingrese la nueva fecha entrada (ejemplo 2026-12-10T15:00): ");
            LocalDateTime entrada = LocalDateTime.parse(lector.next());
            System.out.println("Ingrese la nueva fecha salida (ejemplo 2026-12-12T12:00): ");
            LocalDateTime salida = LocalDateTime.parse(lector.next());
            if (!salida.isAfter(entrada)) {
                System.out.println("La fecha de salida debe ser posterior a la de entrada. No se actualizo la reserva");
                return;
            }

            System.out.println("Ingrese el id del nuevo hotel (0 para mantener la habitacion actual): ");
            int idHotel = lector.nextInt();
            Habitacion nuevaHabitacion = null;
            if (idHotel != 0) {
                Hotel hotel = this.laAgencia.buscarHotel(idHotel);
                if (hotel == null) {
                    System.out.println("Hotel no encontrado. No se actualizo la reserva");
                    return;
                }
                System.out.println("Ingrese el id de la nueva habitacion: ");
                nuevaHabitacion = hotel.buscarHabitacion(lector.nextInt());
                if (nuevaHabitacion == null) {
                    System.out.println("Habitacion no encontrada. No se actualizo la reserva");
                    return;
                }
            }

            r.setCosto(costo);
            r.setFechaEntrada(entrada);
            r.setFechaSalida(salida);
            if (nuevaHabitacion != null) {
                if (r.getMiHabitacion() != null && r.getMiHabitacion().getMisReservas() != null) {
                    r.getMiHabitacion().getMisReservas().remove(r);
                }
                r.setMiHabitacion(nuevaHabitacion);
                nuevaHabitacion.agregarReserva(r);
            }
            System.out.println("Reserva actualizada");
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarReserva() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            ReservaHabitacion r = this.pedirReserva(lector, viaje);
            if (r != null) {
                if (r.getMiItinerarioTransporte() != null) {
                    r.getMiItinerarioTransporte().eliminarReserva(r);
                }
                System.out.println("Reserva eliminada");
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void menuPlanesContratados() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Planes contratados ---");
                System.out.println("1. Listar planes contratados de un viaje");
                System.out.println("2. Buscar plan contratado");
                System.out.println("3. Contratar plan en un viaje");
                System.out.println("4. Actualizar plan contratado");
                System.out.println("5. Eliminar plan contratado");
                System.out.println("0. Volver");
                int opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarPlanesContratados();
                } else if (opcion == 2) {
                    this.buscarPlanContratado();
                } else if (opcion == 3) {
                    this.contratarPlan();
                } else if (opcion == 4) {
                    this.actualizarPlanContratado();
                } else if (opcion == 5) {
                    this.eliminarPlanContratado();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Ingrese una opcion valida");
                }
            } catch (Exception e) {
                System.out.println("Error");
                lector.nextLine();
            }
        }
    }

    private String describirPlanContratado(PlanContratado pc) {
        String plan = "sin plan";
        if (pc.getMiPlan() != null) {
            plan = pc.getMiPlan().getNombre() + " (id " + pc.getMiPlan().getId() + ")";
        }
        return "Plan: " + plan + " | Costo: " + pc.getCosto() + " | Contratado: " + pc.getFechaContratacion();
    }

    public void listarPlanesContratados() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            if (viaje.getMisPlanesContratados().isEmpty()) {
                System.out.println("El viaje no tiene planes contratados");
            }
            int numero = 1;
            for (PlanContratado pc : viaje.getMisPlanesContratados()) {
                System.out.println(numero + ". " + this.describirPlanContratado(pc));
                numero++;
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    private PlanContratado pedirPlanContratado(Scanner lector, Viaje viaje) {
        if (viaje.getMisPlanesContratados().isEmpty()) {
            System.out.println("El viaje no tiene planes contratados");
            return null;
        }
        int numero = 1;
        for (PlanContratado pc : viaje.getMisPlanesContratados()) {
            System.out.println(numero + ". " + this.describirPlanContratado(pc));
            numero++;
        }
        System.out.println("Ingrese el numero del plan contratado: ");
        int elegido = lector.nextInt();
        if (elegido < 1 || elegido > viaje.getMisPlanesContratados().size()) {
            System.out.println("Numero no valido");
            return null;
        }
        return viaje.getMisPlanesContratados().get(elegido - 1);
    }

    public void buscarPlanContratado() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            PlanContratado pc = this.pedirPlanContratado(lector, viaje);
            if (pc != null) {
                System.out.println(this.describirPlanContratado(pc));
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void actualizarPlanContratado() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            PlanContratado pc = this.pedirPlanContratado(lector, viaje);
            if (pc == null) {
                return;
            }

            System.out.println("Ingrese el nuevo costo: ");
            double costo = lector.nextDouble();
            System.out.println("Ingrese la nueva fecha de contratacion (ejemplo 2026-12-05T10:00): ");
            LocalDateTime fecha = LocalDateTime.parse(lector.next());
            System.out.println("Ingrese el id del nuevo plan (0 para mantener el actual): ");
            int idPlan = lector.nextInt();
            Plan nuevoPlan = null;
            if (idPlan != 0) {
                nuevoPlan = this.laAgencia.buscarPlan(idPlan);
                if (nuevoPlan == null) {
                    System.out.println("Plan no encontrado. No se actualizo el plan contratado");
                    return;
                }
            }

            pc.setCosto(costo);
            pc.setFechaContratacion(fecha);
            if (nuevoPlan != null) {
                if (pc.getMiPlan() != null && pc.getMiPlan().getMisPlanesContratados() != null) {
                    pc.getMiPlan().getMisPlanesContratados().remove(pc);
                }
                pc.setMiPlan(nuevoPlan);
                nuevoPlan.getMisPlanesContratados().add(pc);
            }
            System.out.println("Plan contratado actualizado");
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarPlanContratado() {
        Scanner lector = new Scanner(System.in);
        try {
            Viaje viaje = this.pedirViaje(lector);
            if (viaje == null) {
                return;
            }
            PlanContratado pc = this.pedirPlanContratado(lector, viaje);
            if (pc != null) {
                viaje.eliminarPlanContratado(pc);
                System.out.println("Plan contratado eliminado");
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public Agencia getLaAgencia() {
        return laAgencia;
    }

    public void setLaAgencia(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }
}
