package Vistas;

import Modelos.*;

import java.time.LocalDateTime;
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
                System.out.println("\n--- Gestion de Viajes ---");
                System.out.println("1. Listar viajes");
                System.out.println("2. Buscar viaje");
                System.out.println("3. Crear viaje");
                System.out.println("4. Actualizar viaje");
                System.out.println("5. Eliminar viaje");
                System.out.println("6. Agregar participante a viaje");
                System.out.println("7. Agregar tramo a viaje");
                System.out.println("8. Reservar habitacion en un tramo");
                System.out.println("9. Contratar plan en viaje");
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
                    this.agregarParticipante();
                } else if (opcion == 7) {
                    this.agregarTramo();
                } else if (opcion == 8) {
                    this.reservarHabitacion();
                } else if (opcion == 9) {
                    this.contratarPlan();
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
                    System.out.println("   Participante [" + part.getId() + "] " + nombreCli + " (" + part.getRol() + ")");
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
                    System.out.println("   Tramo [" + it.getId() + "] Orden: " + it.getOrden() + " | Tipo: " + tipoVeh);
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
                this.laAgencia.getMisViajes().remove(encontrado);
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

    public Agencia getLaAgencia() {
        return laAgencia;
    }

    public void setLaAgencia(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }
}
