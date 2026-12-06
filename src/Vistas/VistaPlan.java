package Vistas;

import Modelos.*;

import java.time.LocalDateTime;
import java.util.Scanner;

public class VistaPlan {
    Agencia laAgencia;

    public VistaPlan(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("\n--- Planes y Actividades Turisticas ---");
                System.out.println("1. Gestionar Actividades Turisticas");
                System.out.println("2. Gestionar Planes");
                System.out.println("3. Gestionar Actividades de un Plan");
                System.out.println("4. Gestionar Asignacion de Guias");
                System.out.println("0. Salir");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    this.menuActividades();
                } else if (opcion == 2) {
                    this.menuPlanes();
                } else if (opcion == 3) {
                    this.menuPlanActividad();
                } else if (opcion == 4) {
                    this.menuAsignacionTour();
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

    public void menuActividades() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("\n--- Actividades Turisticas ---");
                System.out.println("1. Listar actividades");
                System.out.println("2. Buscar actividad");
                System.out.println("3. Crear actividad");
                System.out.println("4. Actualizar actividad");
                System.out.println("5. Eliminar actividad");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarActividades();
                } else if (opcion == 2) {
                    this.buscarActividad();
                } else if (opcion == 3) {
                    this.crearActividad();
                } else if (opcion == 4) {
                    this.actualizarActividad();
                } else if (opcion == 5) {
                    this.eliminarActividad();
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

    public void listarActividades() {
        for (ActividadTuristica actual : this.laAgencia.getMisActividades()) {
            String nombreMuni = "Sin municipio";
            if (actual.getMiMunicipio() != null) {
                nombreMuni = actual.getMiMunicipio().getNombre();
            }
            System.out.println(actual.getId() + " - " + actual.getNombre() + " - " + actual.getDescripcion() + " (" + nombreMuni + ")");
        }
    }

    public void buscarActividad() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id de la actividad a buscar: ");
        try {
            int id = lector.nextInt();
            ActividadTuristica encontrada = this.laAgencia.buscarActividad(id);
            if (encontrada == null) {
                System.out.println("Actividad no encontrada");
            } else {
                String nombreMuni = "Sin municipio";
                if (encontrada.getMiMunicipio() != null) {
                    nombreMuni = encontrada.getMiMunicipio().getNombre();
                }
                System.out.println(encontrada.getId() + " - " + encontrada.getNombre() + " - " + encontrada.getDescripcion() + " (" + nombreMuni + ")");
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void crearActividad() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id: ");
            int id = lector.nextInt();
            System.out.println("Ingrese el nombre: ");
            String nombre = lector.next();
            System.out.println("Ingrese la descripcion: ");
            String descripcion = lector.next();
            System.out.println("Ingrese el id del municipio: ");
            int idMuni = lector.nextInt();

            ActividadTuristica nueva = new ActividadTuristica(id, nombre, descripcion);
            Municipio muni = this.laAgencia.buscarMunicipio(idMuni);
            if (muni != null) {
                nueva.setMiMunicipio(muni);
                muni.getMisactividadesTuristicas().add(nueva);
            } else {
                System.out.println("Municipio no encontrado, la actividad se crea sin municipio");
            }
            this.laAgencia.agregarActividad(nueva);
        } catch (Exception e) {
            System.out.println("Error al crear la actividad");
        }
    }

    public void actualizarActividad() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id de la actividad a actualizar: ");
        try {
            int id = lector.nextInt();
            ActividadTuristica encontrada = this.laAgencia.buscarActividad(id);
            if (encontrada == null) {
                System.out.println("Actividad no encontrada");
            } else {
                System.out.println("Ingrese el nuevo nombre: ");
                encontrada.setNombre(lector.next());
                System.out.println("Ingrese la nueva descripcion: ");
                encontrada.setDescripcion(lector.next());
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarActividad() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id de la actividad a eliminar: ");
        try {
            int id = lector.nextInt();
            ActividadTuristica encontrada = this.laAgencia.buscarActividad(id);
            if (encontrada == null) {
                System.out.println("Actividad no encontrada");
            } else {
                if (encontrada.getMiMunicipio() != null) {
                    encontrada.getMiMunicipio().getMisactividadesTuristicas().remove(encontrada);
                }
                this.laAgencia.getMisActividades().remove(encontrada);
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void menuPlanes() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("\n--- Planes ---");
                System.out.println("1. Listar planes");
                System.out.println("2. Buscar plan");
                System.out.println("3. Crear plan");
                System.out.println("4. Actualizar plan");
                System.out.println("5. Eliminar plan");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Plan actual : this.laAgencia.getMisPlanes()) {
                        System.out.println(actual.getId() + " - " + actual.getNombre()
                                + " - Personalizado: " + actual.isPersonalizado());
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id del plan: ");
                    Plan encontrado = this.laAgencia.buscarPlan(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Plan no encontrado");
                    } else {
                        System.out.println(encontrado.getId() + " - " + encontrado.getNombre()
                                + " - Actividades: " + encontrado.getMisPlanActividades().size());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id: ");
                    int id = lector.nextInt();
                    System.out.println("Ingrese el nombre: ");
                    String nombre = lector.next();
                    System.out.println("Es personalizado? (true/false): ");
                    boolean personalizado = lector.nextBoolean();
                    this.laAgencia.agregarPlan(new Plan(id, nombre, personalizado));
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id del plan: ");
                    Plan encontrado = this.laAgencia.buscarPlan(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Plan no encontrado");
                    } else {
                        System.out.println("Ingrese el nuevo nombre: ");
                        encontrado.setNombre(lector.next());
                        System.out.println("Es personalizado? (true/false): ");
                        encontrado.setPersonalizado(lector.nextBoolean());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id del plan: ");
                    Plan encontrado = this.laAgencia.buscarPlan(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Plan no encontrado");
                    } else {
                        this.laAgencia.getMisPlanes().remove(encontrado);
                    }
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

    public void menuPlanActividad() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id del plan: ");
        int idPlan = lector.nextInt();
        Plan elPlan = this.laAgencia.buscarPlan(idPlan);
        if (elPlan == null) {
            System.out.println("Plan no encontrado");
            return;
        }

        boolean bandera = true;
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("\n--- Actividades del plan " + elPlan.getNombre() + " ---");
                System.out.println("1. Listar actividades del plan");
                System.out.println("2. Agregar actividad al plan");
                System.out.println("3. Quitar actividad del plan");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (PlanActividad actual : elPlan.getMisPlanActividades()) {
                        String nombreAct = "N/A";
                        if (actual.getMiActividadTuristica() != null) {
                            nombreAct = actual.getMiActividadTuristica().getNombre();
                        }
                        System.out.println(actual.getOrden() + " - " + nombreAct + " - " + actual.getFecha() + " - " + actual.getHoraProgramada());
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id de la actividad: ");
                    ActividadTuristica actividad = this.laAgencia.buscarActividad(lector.nextInt());
                    if (actividad == null) {
                        System.out.println("Actividad no encontrada");
                    } else {
                        System.out.println("Ingrese el orden: ");
                        int orden = lector.nextInt();
                        System.out.println("Ingrese la fecha (yyyy-MM-ddTHH:mm): ");
                        LocalDateTime fecha = LocalDateTime.parse(lector.next());
                        System.out.println("Ingrese la hora programada (ej. 09:00): ");
                        String hora = lector.next();

                        PlanActividad nueva = new PlanActividad(orden, fecha, hora);
                        nueva.setMiPlan(elPlan);
                        nueva.setMiActividadTuristica(actividad);
                        elPlan.getMisPlanActividades().add(nueva);
                        actividad.getMisPlanActividades().add(nueva);
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el orden de la actividad a quitar: ");
                    int orden = lector.nextInt();
                    PlanActividad encontrada = null;
                    for (PlanActividad actual : elPlan.getMisPlanActividades()) {
                        if (actual.getOrden() == orden) {
                            encontrada = actual;
                        }
                    }
                    if (encontrada == null) {
                        System.out.println("Actividad del plan no encontrada");
                    } else {
                        if (encontrada.getMiActividadTuristica() != null) {
                            encontrada.getMiActividadTuristica().getMisPlanActividades().remove(encontrada);
                        }
                        elPlan.getMisPlanActividades().remove(encontrada);
                    }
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

    public void menuAsignacionTour() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("\n--- Asignacion de Guias ---");
                System.out.println("1. Listar asignaciones");
                System.out.println("2. Asignar guia a actividad");
                System.out.println("3. Eliminar asignacion");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Usuario actual : this.laAgencia.getMisUsuarios()) {
                        if (actual instanceof Guia guia) {
                            for (AsignacionTour asig : guia.getMisAsignaciones()) {
                                String nombreAct = "N/A";
                                if (asig.getMiActividadTuristica() != null) {
                                    nombreAct = asig.getMiActividadTuristica().getNombre();
                                }
                                System.out.println(guia.getNombre() + " -> " + nombreAct + " - " + asig.getFecha() + " - " + asig.getHorario());
                            }
                        }
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id del guia: ");
                    Usuario usuario = this.laAgencia.buscarUsuario(lector.nextInt());
                    System.out.println("Ingrese el id de la actividad: ");
                    ActividadTuristica actividad = this.laAgencia.buscarActividad(lector.nextInt());
                    if (!(usuario instanceof Guia) || actividad == null) {
                        System.out.println("Guia o actividad no encontrados");
                    } else {
                        Guia guia = (Guia) usuario;
                        System.out.println("Ingrese la fecha (yyyy-MM-ddTHH:mm): ");
                        LocalDateTime fecha = LocalDateTime.parse(lector.next());
                        System.out.println("Ingrese el horario (ej. 09:00-12:00): ");
                        String horario = lector.next();

                        AsignacionTour nueva = new AsignacionTour(fecha, horario);
                        nueva.setMiGuia(guia);
                        nueva.setMiActividadTuristica(actividad);
                        guia.agregarAsignacion(nueva);
                        actividad.getMisAsignaciones().add(nueva);
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id del guia: ");
                    Usuario usuario = this.laAgencia.buscarUsuario(lector.nextInt());
                    System.out.println("Ingrese el id de la actividad: ");
                    int idActividad = lector.nextInt();
                    if (!(usuario instanceof Guia)) {
                        System.out.println("Guia no encontrado");
                    } else {
                        Guia guia = (Guia) usuario;
                        AsignacionTour encontrada = null;
                        for (AsignacionTour actual : guia.getMisAsignaciones()) {
                            if (actual.getMiActividadTuristica() != null
                                    && actual.getMiActividadTuristica().getId() == idActividad) {
                                encontrada = actual;
                            }
                        }
                        if (encontrada == null) {
                            System.out.println("Asignacion no encontrada");
                        } else {
                            encontrada.getMiActividadTuristica().getMisAsignaciones().remove(encontrada);
                            guia.getMisAsignaciones().remove(encontrada);
                        }
                    }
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

    public Agencia getLaAgencia() { return laAgencia; }
    public void setLaAgencia(Agencia laAgencia) { this.laAgencia = laAgencia; }
}
