package Vistas;

import Modelos.*;

import java.util.LinkedList;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

public class VistaReportes {
    Agencia laAgencia;

    public VistaReportes(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Reportes de la Agencia ---");
                System.out.println("1. Promedio de actividades por plan en viajes con trayecto aereo y terrestre");
                System.out.println("2. Minimo costo de un trayecto aereo para una aerolinea especifica");
                System.out.println("3. Cantidad de viajes con actividad X y carro del hotel con menos habitaciones");
                System.out.println("4. Suma total de costos de trayectos de tipo vuelo para un cliente");
                System.out.println("5. Hoteles con habitaciones reservadas en viajes con plan >= 3 actividades");
                System.out.println("6. Promedio de trayectos por viaje para clientes con mas de un viaje");
                System.out.println("7. Maximo numero de actividades en un plan para viajes con trayecto terrestre");
                System.out.println("8. Conteo de clientes que usaron aerolinea X y actividad en municipio Y");
                System.out.println("9. Suma total de costos de servicios de transporte para un viaje");
                System.out.println("10. Planes con actividad X contratados por clientes con mas de un viaje");
                System.out.println("11. Promedio de habitaciones reservadas por hotel en viajes con aereo y terrestre");
                System.out.println("12. Cantidad de carros diferentes usados por el cliente con mas viajes");
                System.out.println("0. Salir");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    System.out.println("Promedio: " + this.reporte1());
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id de la aerolinea: ");
                    System.out.println("Minimo costo: " + this.reporte2(lector.nextInt()));
                } else if (opcion == 3) {
                    System.out.println("Ingrese el nombre de la actividad: ");
                    System.out.println("Cantidad de viajes: " + this.reporte3(lector.next()));
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id del cliente: ");
                    System.out.println("Suma costos vuelos: " + this.reporte4(lector.nextInt()));
                } else if (opcion == 5) {
                    LinkedList<Hotel> respuesta = this.reporte5();
                    for (Hotel actual : respuesta) {
                        System.out.println(actual.getId() + " - " + actual.getNombre());
                    }
                } else if (opcion == 6) {
                    System.out.println("Promedio trayectos: " + this.reporte6());
                } else if (opcion == 7) {
                    System.out.println("Maximo actividades: " + this.reporte7());
                } else if (opcion == 8) {
                    System.out.println("Ingrese el id de la aerolinea: ");
                    int idAero = lector.nextInt();
                    System.out.println("Ingrese el id del municipio: ");
                    int idMuni = lector.nextInt();
                    System.out.println("Conteo clientes: " + this.reporte8(idAero, idMuni));
                } else if (opcion == 9) {
                    System.out.println("Ingrese el id del viaje: ");
                    System.out.println("Suma costos transporte: " + this.reporte9(lector.nextInt()));
                } else if (opcion == 10) {
                    System.out.println("Ingrese el nombre de la actividad: ");
                    LinkedList<Plan> respuesta = this.reporte10(lector.next());
                    for (Plan actual : respuesta) {
                        System.out.println(actual.getId() + " - " + actual.getNombre());
                    }
                } else if (opcion == 11) {
                    System.out.println("Promedio habitaciones por hotel: " + this.reporte11());
                } else if (opcion == 12) {
                    System.out.println("Cliente con mas viajes: " + this.ClienteMasViajes().getNombre());
                    System.out.println("Carros diferentes: " + this.reporte12());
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

    private boolean tieneAereoYTerrestre(Viaje viaje) {
        boolean aereo = false;
        boolean terrestre = false;
        for (ItinerarioTransporte it : viaje.getMisItinerariosTransporte()) {
            if (it.getMiServicioTransporte() != null && it.getMiServicioTransporte().getMiVehiculo() != null) {
                if (it.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave) {
                    aereo = true;
                }
                if (it.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                    terrestre = true;
                }
            }
        }
        return aereo && terrestre;
    }

    private LinkedList<Viaje> viajesDeCliente(Cliente cliente) {
        LinkedList<Viaje> respuesta = new LinkedList<>();
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            boolean participa = false;
            for (Participante part : actual.getMisParticipantes()) {
                if (part.getMiCliente() != null && part.getMiCliente().getId() == cliente.getId()) {
                    participa = true;
                }
            }
            if (participa && !respuesta.contains(actual)) {
                respuesta.add(actual);
            }
        }
        return respuesta;
    }

    public double reporte1() {
        int sumaActividades = 0;
        int totalPlanes = 0;
        double respuesta;
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            if (this.tieneAereoYTerrestre(actual)) {
                for (PlanContratado pc : actual.getMisPlanesContratados()) {
                    if (pc.getMiPlan() != null) {
                        sumaActividades += pc.getMiPlan().getMisPlanActividades().size();
                        totalPlanes++;
                    }
                }
            }
        }
        respuesta = sumaActividades * totalPlanes;
        if (totalPlanes == 0) return 0;
        return respuesta;
    }

    public double reporte2(int idAerolinea) {
        double menor = Double.MAX_VALUE;
        for (ServicioTransporte actual : this.laAgencia.getMisServiciosTransporte()) {
            if (actual.getMiVehiculo() instanceof Aeronave) {
                Aeronave aux = (Aeronave) actual.getMiVehiculo();
                if (aux.getMiAerolinea() != null && aux.getMiAerolinea().getId() == idAerolinea) {
                    if (actual.getCosto() != null && actual.getCosto() < menor) {
                        menor = actual.getCosto();
                    }
                }
            }
        }
        if (menor == Double.MAX_VALUE) return 0;
        return menor;
    }

    public int reporte3(String nombreActividad) {
        Hotel hotelMenor = null;
        int menorHabitaciones = Integer.MAX_VALUE;
        for (Hotel actual : this.laAgencia.getMisHoteles()) {
            if (actual.getMishabitaciones().size() < menorHabitaciones) {
                menorHabitaciones = actual.getMishabitaciones().size();
                hotelMenor = actual;
            }
        }
        if (hotelMenor == null) return 0;
        int contador = 0;
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            boolean tieneActividad = false;
            for (PlanContratado pc : actual.getMisPlanesContratados()) {
                if (pc.getMiPlan() != null) {
                    for (PlanActividad pa : pc.getMiPlan().getMisPlanActividades()) {
                        if (pa.getMiActividadTuristica() != null
                                && pa.getMiActividadTuristica().getNombre().equalsIgnoreCase(nombreActividad)) {
                            tieneActividad = true;
                        }
                    }
                }
            }
            boolean usoCarroHotelMenor = false;
            for (ItinerarioTransporte it : actual.getMisItinerariosTransporte()) {
                if (it.getMiServicioTransporte() != null && it.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                    Carro aux = (Carro) it.getMiServicioTransporte().getMiVehiculo();
                    if (aux.getMiHotel() != null && aux.getMiHotel().getId() == hotelMenor.getId()) {
                        usoCarroHotelMenor = true;
                    }
                }
            }
            if (tieneActividad && usoCarroHotelMenor) {
                contador++;
            }
        }
        return contador;
    }

    public double reporte4(int idCliente) {
        Usuario u = this.laAgencia.buscarUsuario(idCliente);
        if (!(u instanceof Cliente)) return 0;
        double suma = 0;
        for (Viaje actual : this.viajesDeCliente((Cliente) u)) {
            for (ItinerarioTransporte actual1 : actual.getMisItinerariosTransporte()) {
                if (actual1.getMiServicioTransporte() != null && actual1.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave  && actual1.getMiServicioTransporte().getCosto() != null) {
                    suma += actual1.getMiServicioTransporte().getCosto();
                }
            }
        }
        return suma;
    }

    public LinkedList<Hotel> reporte5() {
        LinkedList<Hotel> respuesta = new LinkedList<>();
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            boolean cumplePlan = false;
            for (PlanContratado actual1 : actual.getMisPlanesContratados()) {
                if (actual1.getMiPlan() != null && actual1.getMiPlan().getMisPlanActividades().size() >= 3) {
                    cumplePlan = true;
                }
            }
            if (cumplePlan==true) {
                for (ItinerarioTransporte Itinerarioactual : actual.getMisItinerariosTransporte()) {
                    for (ReservaHabitacion ReservaActual : Itinerarioactual.getMisReservas()) {
                        if (ReservaActual.getMiHabitacion() != null && ReservaActual.getMiHabitacion().getMiHotel() != null) {
                            Hotel h = ReservaActual.getMiHabitacion().getMiHotel();
                            if (!respuesta.contains(h)) {
                                respuesta.add(h);
                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    public double reporte6() {
        int sumaTrayectos = 0;
        int totalViajes = 0;
        double respuesta = 0;
        for (Usuario actual : this.laAgencia.getMisUsuarios()) {
            if (actual instanceof Cliente) {
                LinkedList<Viaje> viajes = this.viajesDeCliente((Cliente) actual);
                if (viajes.size() > 1) {
                    for (Viaje v : viajes) {
                        sumaTrayectos += v.getMisItinerariosTransporte().size();
                        totalViajes++;
                    }
                }
            }
        }
        respuesta = sumaTrayectos/totalViajes;
        if (totalViajes == 0) return 0;
        return respuesta;
    }

    public int reporte7() {
        int maximo = Integer.MIN_VALUE;
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            boolean tieneTerrestre = false;
            for (ItinerarioTransporte actual1: actual.getMisItinerariosTransporte()) {
                if (actual1.getMiServicioTransporte() != null && actual1.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                    tieneTerrestre = true;
                }
            }
            if (tieneTerrestre == true) {
                for (PlanContratado PlanActual : actual.getMisPlanesContratados()) {
                    if (PlanActual.getMiPlan() != null) {
                        int cantidad = PlanActual.getMiPlan().getMisPlanActividades().size();
                        if (cantidad > maximo) {
                            maximo = cantidad;
                        }
                    }
                }
            }
        }
        return maximo;
    }

    public int reporte8(int idAerolinea, int idMunicipio) {
        int conteo = 0;
        for (Usuario actual : this.laAgencia.getMisUsuarios()) {
            if (actual instanceof Cliente) {
                boolean usoAerolinea = false;
                boolean hizoActividadMunicipio = false;
                for (Viaje v : this.viajesDeCliente((Cliente) actual)) {
                    for (ItinerarioTransporte actual1 : v.getMisItinerariosTransporte()) {
                        if (actual1.getMiServicioTransporte() != null && actual1.getMiServicioTransporte().getMiVehiculo() instanceof Aeronave) {
                            Aeronave aux = (Aeronave) actual1.getMiServicioTransporte().getMiVehiculo();
                            if (aux.getMiAerolinea() != null && aux.getMiAerolinea().getId() == idAerolinea) {
                                usoAerolinea = true;
                            }
                        }
                    }
                    for (PlanContratado pc : v.getMisPlanesContratados()) {
                        if (pc.getMiPlan() != null) {
                            for (PlanActividad pa : pc.getMiPlan().getMisPlanActividades()) {
                                if (pa.getMiActividadTuristica() != null && pa.getMiActividadTuristica().getMiMunicipio() != null && pa.getMiActividadTuristica().getMiMunicipio().getId() == idMunicipio) {
                                    hizoActividadMunicipio = true;
                                }
                            }
                        }
                    }
                }
                if (usoAerolinea && hizoActividadMunicipio) {
                    conteo++;
                }
            }
        }
        return conteo;
    }

    public double reporte9(int idViaje) {
        Viaje encontrado = this.laAgencia.buscarViaje(idViaje);
        if (encontrado == null) return 0;
        double suma = 0;
        for (ItinerarioTransporte actual : encontrado.getMisItinerariosTransporte()) {
            if (actual.getMiServicioTransporte() != null && actual.getMiServicioTransporte().getCosto() != null) {
                suma += actual.getMiServicioTransporte().getCosto();
            }
        }
        return suma;
    }

    public LinkedList<Plan> reporte10(String nombreActividad) {
        LinkedList<Plan> respuesta = new LinkedList<>();
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            boolean clienteMasDeUnViaje = false;
            for (Participante ParticipanteActual : actual.getMisParticipantes()) {
                if (ParticipanteActual.getMiCliente() != null && this.viajesDeCliente(ParticipanteActual.getMiCliente()).size() > 1) {
                    clienteMasDeUnViaje = true;
                }
            }
            if (clienteMasDeUnViaje==true) {
                for (PlanContratado PlanActual : actual.getMisPlanesContratados()) {
                    Plan plan = PlanActual.getMiPlan();
                    if (plan != null) {
                        for (PlanActividad PAactual : plan.getMisPlanActividades()) {
                            if (PAactual.getMiActividadTuristica() != null && PAactual.getMiActividadTuristica().getNombre().equalsIgnoreCase(nombreActividad)) {
                                if (!respuesta.contains(plan)) {
                                    respuesta.add(plan);
                                }
                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    public double reporte11() {
        LinkedList<Hotel> hoteles = new LinkedList<>();
        int totalReservas = 0;
        double respuesta = 0;
        for (Viaje actual : this.laAgencia.getMisViajes()) {
            if (this.tieneAereoYTerrestre(actual)) {
                for (ItinerarioTransporte actual1 : actual.getMisItinerariosTransporte()) {
                    for (ReservaHabitacion ReservaActual : actual1.getMisReservas()) {
                        if (ReservaActual.getMiHabitacion() != null && ReservaActual.getMiHabitacion().getMiHotel() != null) {
                            totalReservas++;
                            Hotel h = ReservaActual.getMiHabitacion().getMiHotel();
                            if (!hoteles.contains(h)) {
                                hoteles.add(h);
                            }
                        }
                    }
                }
            }
        }
        respuesta = totalReservas / hoteles.size();
        if (hoteles.size() == 0) return 0;
        return respuesta;
    }

   public Cliente ClienteMasViajes() {
       Cliente clienteMasViajes = null;
       int maxViajes = Integer.MIN_VALUE;
       for (Usuario actual : this.laAgencia.getMisUsuarios()) {
           if (actual instanceof Cliente) {
               int cantidad = this.viajesDeCliente((Cliente) actual).size();
               if (cantidad > maxViajes) {
                   maxViajes = cantidad;
                   clienteMasViajes = (Cliente) actual;
               }
           }
       }
       if (clienteMasViajes == null) return null;
       return clienteMasViajes;
   }
    public int reporte12() {
        LinkedList<Carro> carrosDiferentes = new LinkedList<>();
        for (Viaje ViajeActual : this.viajesDeCliente(this.ClienteMasViajes())) {
            for (ItinerarioTransporte Actual1 : ViajeActual.getMisItinerariosTransporte()) {
                if (Actual1.getMiServicioTransporte() != null && Actual1.getMiServicioTransporte().getMiVehiculo() instanceof Carro) {
                    Carro carro = (Carro) Actual1.getMiServicioTransporte().getMiVehiculo();
                    if (!carrosDiferentes.contains(carro)) {
                        carrosDiferentes.add(carro);
                    }
                }
            }
        }
        return carrosDiferentes.size();

    }

    public Agencia getLaAgencia() {
        return laAgencia;
    }

    public void setLaAgencia(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }
}
