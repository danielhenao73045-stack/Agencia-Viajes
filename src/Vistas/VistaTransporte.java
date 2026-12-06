package Vistas;

import Modelos.*;
import java.time.LocalDateTime;
import java.util.Scanner;

public class VistaTransporte {
    Agencia laAgencia;

    public VistaTransporte(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Destinos, trayectos y transporte ---");
                System.out.println("1. Gestionar Municipios");
                System.out.println("2. Gestionar Aerolineas");
                System.out.println("3. Gestionar Aeronaves");
                System.out.println("4. Gestionar Trayectos");
                System.out.println("5. Gestionar Servicios de Transporte");
                System.out.println("0. Salir");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    this.menuMunicipios();
                } else if (opcion == 2) {
                    this.menuAerolineas();
                } else if (opcion == 3) {
                    this.menuAeronaves();
                } else if (opcion == 4) {
                    this.menuTrayectos();
                } else if (opcion == 5) {
                    this.menuServiciosTransporte();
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

    public void menuMunicipios() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Municipios ---");
                System.out.println("1. Listar municipios");
                System.out.println("2. Buscar municipio");
                System.out.println("3. Crear municipio");
                System.out.println("4. Actualizar municipio");
                System.out.println("5. Eliminar municipio");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Municipio actual : this.laAgencia.getMisMunicipios()) {
                        System.out.println(actual.getId() + " - " + actual.getNombre() + " (" + actual.getDepartamento() + ")");
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id del municipio: ");
                    Municipio encontrado = this.laAgencia.buscarMunicipio(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Municipio no encontrado");
                    } else {
                        System.out.println(encontrado.getId() + " - " + encontrado.getNombre() + " - " + encontrado.getDepartamento());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id: ");
                    int id = lector.nextInt();
                    System.out.println("Ingrese el nombre: ");
                    String nombre = lector.next();
                    System.out.println("Ingrese el departamento: ");
                    String departamento = lector.next();
                    this.laAgencia.agregarMunicipio(new Municipio(id, nombre, departamento));
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id del municipio: ");
                    Municipio encontrado = this.laAgencia.buscarMunicipio(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Municipio no encontrado");
                    } else {
                        System.out.println("Ingrese el nuevo nombre: ");
                        encontrado.setNombre(lector.next());
                        System.out.println("Ingrese el nuevo departamento: ");
                        encontrado.setDepartamento(lector.next());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id del municipio: ");
                    Municipio encontrado = this.laAgencia.buscarMunicipio(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Municipio no encontrado");
                    } else {
                        this.laAgencia.getMisMunicipios().remove(encontrado);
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

    public void menuAerolineas() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Aerolineas ---");
                System.out.println("1. Listar aerolineas");
                System.out.println("2. Buscar aerolinea");
                System.out.println("3. Crear aerolinea");
                System.out.println("4. Actualizar aerolinea");
                System.out.println("5. Eliminar aerolinea");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Aerolinea actual : this.laAgencia.getMisAerolineas()) {
                        System.out.println(actual.getId() + " - " + actual.getNombre());
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id de la aerolinea: ");
                    Aerolinea encontrada = this.laAgencia.buscarAerolinea(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Aerolinea no encontrada");
                    } else {
                        System.out.println(encontrada.getId() + " - " + encontrada.getNombre());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id: ");
                    int id = lector.nextInt();
                    System.out.println("Ingrese el nombre: ");
                    String nombre = lector.next();
                    this.laAgencia.agregarAerolinea(new Aerolinea(id, nombre));
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id de la aerolinea: ");
                    Aerolinea encontrada = this.laAgencia.buscarAerolinea(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Aerolinea no encontrada");
                    } else {
                        System.out.println("Ingrese el nuevo nombre: ");
                        encontrada.setNombre(lector.next());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id de la aerolinea: ");
                    Aerolinea encontrada = this.laAgencia.buscarAerolinea(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Aerolinea no encontrada");
                    } else {
                        this.laAgencia.getMisAerolineas().remove(encontrada);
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

    public void menuAeronaves() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Aeronaves ---");
                System.out.println("1. Listar aeronaves");
                System.out.println("2. Buscar aeronave");
                System.out.println("3. Crear aeronave y asociar a aerolinea");
                System.out.println("4. Actualizar aeronave");
                System.out.println("5. Eliminar aeronave");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Aerolinea aero : this.laAgencia.getMisAerolineas()) {
                        for (Aeronave actual : aero.getMisAeronaves()) {
                            System.out.println(actual.getId() + " - " + actual.getPlaca() + " - " + actual.getModelo() + " (" + aero.getNombre() + ")");
                        }
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id de la aeronave: ");
                    Aeronave encontrada = this.buscarAeronave(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Aeronave no encontrada");
                    } else {
                        System.out.println(encontrada.getId() + " - " + encontrada.getPlaca() + " - " + encontrada.getModelo());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id de la aerolinea: ");
                    Aerolinea aero = this.laAgencia.buscarAerolinea(lector.nextInt());
                    if (aero == null) {
                        System.out.println("Aerolinea no encontrada");
                    } else {
                        System.out.println("Ingrese el id de la aeronave: ");
                        int id = lector.nextInt();
                        System.out.println("Ingrese la placa: ");
                        String placa = lector.next();
                        System.out.println("Ingrese la capacidad: ");
                        int capacidad = lector.nextInt();
                        System.out.println("Ingrese el modelo: ");
                        String modelo = lector.next();
                        aero.agregarAeronave(new Aeronave(id, placa, capacidad, modelo));
                    }
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id de la aeronave: ");
                    Aeronave encontrada = this.buscarAeronave(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Aeronave no encontrada");
                    } else {
                        System.out.println("Ingrese la nueva placa: ");
                        encontrada.setPlaca(lector.next());
                        System.out.println("Ingrese la nueva capacidad: ");
                        encontrada.setCapacidad(lector.nextInt());
                        System.out.println("Ingrese el nuevo modelo: ");
                        encontrada.setModelo(lector.next());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id de la aeronave: ");
                    int id = lector.nextInt();
                    boolean eliminada = false;
                    for (Aerolinea aero : this.laAgencia.getMisAerolineas()) {
                        Aeronave encontrada = aero.buscarAeronave(id);
                        if (encontrada != null) {
                            aero.eliminarAeronave(encontrada);
                            eliminada = true;
                        }
                    }
                    if (!eliminada) {
                        System.out.println("Aeronave no encontrada");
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

    private Aeronave buscarAeronave(int id) {
        Aeronave respuesta = null;
        for (Aerolinea aero : this.laAgencia.getMisAerolineas()) {
            Aeronave encontrada = aero.buscarAeronave(id);
            if (encontrada != null) {
                respuesta = encontrada;
            }
        }
        return respuesta;
    }

    public void menuTrayectos() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Trayectos ---");
                System.out.println("1. Listar trayectos");
                System.out.println("2. Buscar trayecto");
                System.out.println("3. Crear trayecto y asociar municipios");
                System.out.println("4. Actualizar trayecto");
                System.out.println("5. Eliminar trayecto");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Trayecto actual : this.laAgencia.getMisTrayectos()) {
                        String origen = "N/A";
                        if (actual.getMiMunicipioOrigen() != null) {
                            origen = actual.getMiMunicipioOrigen().getNombre();
                        }
                        String destino = "N/A";
                        if (actual.getMiMunicipioDestino() != null) {
                            destino = actual.getMiMunicipioDestino().getNombre();
                        }
                        System.out.println(actual.getId() + " - " + origen + " -> " + destino + " (" + actual.getDistanciaKm() + " km)");
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id del trayecto: ");
                    Trayecto encontrado = this.laAgencia.buscarTrayecto(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Trayecto no encontrado");
                    } else {
                        System.out.println(encontrado.getId() + " - " + encontrado.getDistanciaKm() + " km");
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id del municipio origen: ");
                    Municipio origen = this.laAgencia.buscarMunicipio(lector.nextInt());
                    System.out.println("Ingrese el id del municipio destino: ");
                    Municipio destino = this.laAgencia.buscarMunicipio(lector.nextInt());
                    if (origen == null || destino == null || origen.equals(destino)) {
                        System.out.println("Municipios invalidos");
                    } else {
                        System.out.println("Ingrese el id del trayecto: ");
                        int id = lector.nextInt();
                        System.out.println("Ingrese la distancia en km: ");
                        int km = lector.nextInt();
                        Trayecto nuevo = new Trayecto(id, km);
                        nuevo.setMiMunicipioOrigen(origen);
                        nuevo.setMiMunicipioDestino(destino);
                        origen.getMisTrayectos().add(nuevo);
                        this.laAgencia.agregarTrayecto(nuevo);
                    }
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id del trayecto: ");
                    Trayecto encontrado = this.laAgencia.buscarTrayecto(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Trayecto no encontrado");
                    } else {
                        System.out.println("Ingrese la nueva distancia en km: ");
                        encontrado.setDistanciaKm(lector.nextInt());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id del trayecto: ");
                    Trayecto encontrado = this.laAgencia.buscarTrayecto(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Trayecto no encontrado");
                    } else {
                        this.laAgencia.getMisTrayectos().remove(encontrado);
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

    public void menuServiciosTransporte() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Servicios de Transporte ---");
                System.out.println("1. Listar servicios");
                System.out.println("2. Buscar servicio");
                System.out.println("3. Crear servicio y asociar trayecto y vehiculo");
                System.out.println("4. Actualizar servicio");
                System.out.println("5. Eliminar servicio");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (ServicioTransporte actual : this.laAgencia.getMisServiciosTransporte()) {
                        String tipo = "N/A";
                        if (actual.getMiVehiculo() != null) {
                            tipo = actual.getMiVehiculo().getTipoTransporte();
                        }
                        System.out.println(actual.getId() + " - " + tipo + " - " + actual.getFechaInicio() + " - $" + actual.getCosto());
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id del servicio: ");
                    ServicioTransporte encontrado = this.laAgencia.buscarServicioTransporte(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Servicio no encontrado");
                    } else {
                        System.out.println(encontrado.getId() + " - " + encontrado.getFechaInicio() + " a " + encontrado.getFechaFin() + " - $" + encontrado.getCosto());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id del trayecto: ");
                    Trayecto trayecto = this.laAgencia.buscarTrayecto(lector.nextInt());
                    if (trayecto == null) {
                        System.out.println("Trayecto no encontrado");
                    } else {
                        System.out.println("1. Aeronave | 2. Carro");
                        int tipo = lector.nextInt();
                        System.out.println("Ingrese el id del vehiculo: ");
                        int idVehiculo = lector.nextInt();
                        Vehiculo vehiculo = null;
                        if (tipo == 1) {
                            vehiculo = this.buscarAeronave(idVehiculo);
                        } else if (tipo == 2) {
                            vehiculo = this.buscarCarro(idVehiculo);
                        }
                        if (vehiculo == null) {
                            System.out.println("Vehiculo no encontrado");
                        } else {
                            System.out.println("Ingrese el id del servicio: ");
                            int id = lector.nextInt();
                            System.out.println("Ingrese la fecha de inicio (yyyy-MM-ddTHH:mm): ");
                            LocalDateTime inicio = LocalDateTime.parse(lector.next());
                            System.out.println("Ingrese la fecha de fin (yyyy-MM-ddTHH:mm): ");
                            LocalDateTime fin = LocalDateTime.parse(lector.next());
                            System.out.println("Ingrese el costo: ");
                            double costo = lector.nextDouble();

                            ServicioTransporte nuevo = new ServicioTransporte(id, inicio, fin, costo);
                            nuevo.setMiTrayecto(trayecto);
                            nuevo.setMiVehiculo(vehiculo);
                            trayecto.getMisServiciosTransporte().add(nuevo);
                            vehiculo.agregarServicio(nuevo);
                            this.laAgencia.agregarServicioTransporte(nuevo);
                        }
                    }
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id del servicio: ");
                    ServicioTransporte encontrado = this.laAgencia.buscarServicioTransporte(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Servicio no encontrado");
                    } else {
                        System.out.println("Ingrese el nuevo costo: ");
                        encontrado.setCosto(lector.nextDouble());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id del servicio: ");
                    ServicioTransporte encontrado = this.laAgencia.buscarServicioTransporte(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Servicio no encontrado");
                    } else {
                        if (encontrado.getMiTrayecto() != null) {
                            encontrado.getMiTrayecto().getMisServiciosTransporte().remove(encontrado);
                        }
                        if (encontrado.getMiVehiculo() != null) {
                            encontrado.getMiVehiculo().getMisServicios().remove(encontrado);
                        }
                        this.laAgencia.getMisServiciosTransporte().remove(encontrado);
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

    private Carro buscarCarro(int id) {
        Carro respuesta = null;
        for (Hotel hotel : this.laAgencia.getMisHoteles()) {
            Carro encontrado = hotel.buscarCarro(id);
            if (encontrado != null) {
                respuesta = encontrado;
            }
        }
        return respuesta;
    }

    public Agencia getLaAgencia() { return laAgencia; }
    public void setLaAgencia(Agencia laAgencia) { this.laAgencia = laAgencia; }
}
