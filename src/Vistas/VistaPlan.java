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
                System.out.println();
                System.out.println("--- Planes y Actividades Turisticas ---");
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
                System.out.println();
                System.out.println("--- Actividades Turisticas ---");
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
                if (muni.getMisactividadesTuristicas() == null) {
                    muni.setMisactividadesTuristicas(new java.util.LinkedList<>());
                }
                if (!muni.getMisactividadesTuristicas().contains(nueva)) {
                    muni.getMisactividadesTuristicas().add(nueva);
                }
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
                this.laAgencia.eliminarActividad(encontrada);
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
                System.out.println();
                System.out.println("--- Planes ---");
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
                        this.laAgencia.eliminarPlan(encontrado);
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
                System.out.println();
                System.out.println("--- Actividades del plan " + elPlan.getNombre() + " ---");
                System.out.println("1. Listar actividades del plan");
                System.out.println("2. Agregar actividad al plan");
                System.out.println("3. Actualizar actividad del plan");
                System.out.println("4. Quitar actividad del plan");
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
                        if (elPlan.getMisPlanActividades() == null) {
                            elPlan.setMisPlanActividades(new java.util.LinkedList<>());
                        }
                        if (!elPlan.getMisPlanActividades().contains(nueva)) {
                            elPlan.getMisPlanActividades().add(nueva);
                        }
                        if (actividad.getMisPlanActividades() == null) {
                            actividad.setMisPlanActividades(new java.util.LinkedList<>());
                        }
                        if (!actividad.getMisPlanActividades().contains(nueva)) {
                            actividad.getMisPlanActividades().add(nueva);
                        }
                    }
                } else if (opcion == 3) {
                    this.actualizarPlanActividad(lector, elPlan);
                } else if (opcion == 4) {
                    System.out.println("Ingrese el orden de la actividad a quitar: ");
                    int orden = lector.nextInt();
                    PlanActividad encontrada = this.buscarPlanActividadPorOrden(elPlan, orden);
                    if (encontrada == null) {
                        System.out.println("Actividad del plan no encontrada");
                    } else {
                        elPlan.eliminarPlanActividad(encontrada);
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

    private PlanActividad buscarPlanActividadPorOrden(Plan plan, int orden) {
        PlanActividad encontrada = null;
        for (PlanActividad actual : plan.getMisPlanActividades()) {
            if (actual.getOrden() == orden) {
                encontrada = actual;
            }
        }
        return encontrada;
    }

    private void actualizarPlanActividad(Scanner lector, Plan elPlan) {
        System.out.println("Ingrese el orden de la actividad a actualizar: ");
        int ordenActual = lector.nextInt();
        PlanActividad pa = this.buscarPlanActividadPorOrden(elPlan, ordenActual);
        if (pa == null) {
            System.out.println("Actividad del plan no encontrada");
            return;
        }

        System.out.println("Ingrese el nuevo orden: ");
        int nuevoOrden = lector.nextInt();
        if (nuevoOrden != ordenActual && this.buscarPlanActividadPorOrden(elPlan, nuevoOrden) != null) {
            System.out.println("Ya existe una actividad con ese orden en el plan. No se actualizo");
            return;
        }
        System.out.println("Ingrese la nueva fecha (yyyy-MM-ddTHH:mm): ");
        LocalDateTime fecha = LocalDateTime.parse(lector.next());
        System.out.println("Ingrese la nueva hora programada (ej. 09:00): ");
        String hora = lector.next();
        System.out.println("Ingrese el id de la nueva actividad (0 para mantener la actual): ");
        int idActividad = lector.nextInt();
        ActividadTuristica nueva = null;
        if (idActividad != 0) {
            nueva = this.laAgencia.buscarActividad(idActividad);
            if (nueva == null) {
                System.out.println("Actividad no encontrada. No se actualizo");
                return;
            }
        }

        pa.setOrden(nuevoOrden);
        pa.setFecha(fecha);
        pa.setHoraProgramada(hora);
        if (nueva != null) {
            if (pa.getMiActividadTuristica() != null && pa.getMiActividadTuristica().getMisPlanActividades() != null) {
                pa.getMiActividadTuristica().getMisPlanActividades().remove(pa);
            }
            pa.setMiActividadTuristica(nueva);
            if (nueva.getMisPlanActividades() == null) {
                nueva.setMisPlanActividades(new java.util.LinkedList<>());
            }
            if (!nueva.getMisPlanActividades().contains(pa)) {
                nueva.getMisPlanActividades().add(pa);
            }
        }
        System.out.println("Actividad del plan actualizada");
    }

    public void menuAsignacionTour() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Asignacion de Guias ---");
                System.out.println("1. Listar asignaciones");
                System.out.println("2. Asignar guia a actividad");
                System.out.println("3. Actualizar asignacion");
                System.out.println("4. Eliminar asignacion");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Usuario actual : this.laAgencia.getMisUsuarios()) {
                        if (actual instanceof Guia) {
                            Guia guia = (Guia) actual;
                            for (AsignacionTour asig : guia.getMisAsignaciones()) {
                                System.out.println(guia.getNombre() + " -> " + this.describirAsignacion(asig));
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
                        if (guia.getMisAsignaciones() == null) {
                            guia.setMisAsignaciones(new java.util.LinkedList<>());
                        }
                        if (!guia.getMisAsignaciones().contains(nueva)) {
                            guia.getMisAsignaciones().add(nueva);
                        }
                        if (actividad.getMisAsignaciones() == null) {
                            actividad.setMisAsignaciones(new java.util.LinkedList<>());
                        }
                        if (!actividad.getMisAsignaciones().contains(nueva)) {
                            actividad.getMisAsignaciones().add(nueva);
                        }
                    }
                } else if (opcion == 3) {
                    this.actualizarAsignacion(lector);
                } else if (opcion == 4) {
                    this.eliminarAsignacion(lector);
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

    private String describirAsignacion(AsignacionTour asig) {
        String nombreAct = "N/A";
        if (asig.getMiActividadTuristica() != null) {
            nombreAct = asig.getMiActividadTuristica().getNombre();
        }
        return nombreAct + " - " + asig.getFecha() + " - " + asig.getHorario();
    }

    private AsignacionTour elegirAsignacion(Scanner lector) {
        System.out.println("Ingrese el id del guia: ");
        Usuario usuario = this.laAgencia.buscarUsuario(lector.nextInt());
        if (!(usuario instanceof Guia)) {
            System.out.println("Guia no encontrado");
            return null;
        }
        Guia guia = (Guia) usuario;
        if (guia.getMisAsignaciones().isEmpty()) {
            System.out.println("El guia no tiene asignaciones");
            return null;
        }
        int numero = 1;
        for (AsignacionTour asig : guia.getMisAsignaciones()) {
            System.out.println(numero + ". " + this.describirAsignacion(asig));
            numero++;
        }
        System.out.println("Ingrese el numero de la asignacion: ");
        int elegida = lector.nextInt();
        if (elegida < 1 || elegida > guia.getMisAsignaciones().size()) {
            System.out.println("Numero no valido");
            return null;
        }
        return guia.getMisAsignaciones().get(elegida - 1);
    }

    private void actualizarAsignacion(Scanner lector) {
        AsignacionTour asig = this.elegirAsignacion(lector);
        if (asig == null) {
            return;
        }

        System.out.println("Ingrese la nueva fecha (yyyy-MM-ddTHH:mm): ");
        LocalDateTime fecha = LocalDateTime.parse(lector.next());
        System.out.println("Ingrese el nuevo horario (ej. 09:00-12:00): ");
        String horario = lector.next();
        System.out.println("Ingrese el id de la nueva actividad (0 para mantener la actual): ");
        int idActividad = lector.nextInt();
        ActividadTuristica nueva = null;
        if (idActividad != 0) {
            nueva = this.laAgencia.buscarActividad(idActividad);
            if (nueva == null) {
                System.out.println("Actividad no encontrada. No se actualizo");
                return;
            }
        }

        asig.setFecha(fecha);
        asig.setHorario(horario);
        if (nueva != null) {
            if (asig.getMiActividadTuristica() != null && asig.getMiActividadTuristica().getMisAsignaciones() != null) {
                asig.getMiActividadTuristica().getMisAsignaciones().remove(asig);
            }
            asig.setMiActividadTuristica(nueva);
            if (nueva.getMisAsignaciones() == null) {
                nueva.setMisAsignaciones(new java.util.LinkedList<>());
            }
            if (!nueva.getMisAsignaciones().contains(asig)) {
                nueva.getMisAsignaciones().add(asig);
            }
        }
        System.out.println("Asignacion actualizada");
    }

    private void eliminarAsignacion(Scanner lector) {
        AsignacionTour asig = this.elegirAsignacion(lector);
        if (asig == null) {
            return;
        }
        if (asig.getMiGuia() != null && asig.getMiGuia().getMisAsignaciones() != null) {
            asig.getMiGuia().getMisAsignaciones().remove(asig);
        }
        if (asig.getMiActividadTuristica() != null && asig.getMiActividadTuristica().getMisAsignaciones() != null) {
            asig.getMiActividadTuristica().getMisAsignaciones().remove(asig);
        }
        asig.setMiGuia(null);
        asig.setMiActividadTuristica(null);
        System.out.println("Asignacion eliminada");
    }

    public Agencia getLaAgencia() {
        return laAgencia;
    }

    public void setLaAgencia(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }
}
