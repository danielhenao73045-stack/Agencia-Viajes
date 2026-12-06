package Vistas;

import Modelos.*;

import java.util.Scanner;

public class VistaHotel {
    Agencia laAgencia;

    public VistaHotel(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("\n--- Hoteles, Habitaciones y Carros ---");
                System.out.println("1. Listar hoteles");
                System.out.println("2. Buscar hotel");
                System.out.println("3. Crear hotel");
                System.out.println("4. Actualizar hotel");
                System.out.println("5. Eliminar hotel");
                System.out.println("6. Gestionar habitaciones de un hotel");
                System.out.println("7. Gestionar carros de un hotel");
                System.out.println("0. Salir");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    this.listarHoteles();
                } else if (opcion == 2) {
                    this.buscarHotel();
                } else if (opcion == 3) {
                    this.crearHotel();
                } else if (opcion == 4) {
                    this.actualizarHotel();
                } else if (opcion == 5) {
                    this.eliminarHotel();
                } else if (opcion == 6) {
                    this.menuHabitaciones();
                } else if (opcion == 7) {
                    this.menuCarros();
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

    public void listarHoteles() {
        for (Hotel actual : this.laAgencia.getMisHoteles()) {
            System.out.println(actual.getId() + " - " + actual.getNombre()
                    + " - " + actual.getEstrellas() + " estrellas");
        }
    }

    public void buscarHotel() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del hotel: ");
            int id = lector.nextInt();
            Hotel encontrado = this.laAgencia.buscarHotel(id);
            if (encontrado == null) {
                System.out.println("Hotel no encontrado");
            } else {
                System.out.println(encontrado.getId() + " - " + encontrado.getNombre()
                        + " - " + encontrado.getDireccion());
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void crearHotel() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id: ");
            int id = lector.nextInt();
            System.out.println("Ingrese el nombre: ");
            String nombre = lector.nextLine();
            System.out.println("Ingrese la direccion: ");
            String direccion = lector.next();
            System.out.println("Ingrese las estrellas: ");
            double estrellas = lector.nextDouble();
            System.out.println("Ingrese el id del municipio: ");
            int idMuni = lector.nextInt();

            Hotel nuevo = new Hotel(id, nombre, direccion, estrellas);
            Municipio muni = this.laAgencia.buscarMunicipio(idMuni);
            if (muni != null) {
                nuevo.setMiMunicipio(muni);
                muni.getMisHoteles().add(nuevo);
            }
            this.laAgencia.agregarHotel(nuevo);
        } catch (Exception e) {
            System.out.println("Error al crear el hotel");
        }
    }

    public void actualizarHotel() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del hotel: ");
            int id = lector.nextInt();
            Hotel encontrado = this.laAgencia.buscarHotel(id);
            if (encontrado == null) {
                System.out.println("Hotel no encontrado");
            } else {
                System.out.println("Ingrese el nuevo nombre: ");
                encontrado.setNombre(lector.next());
                System.out.println("Ingrese la nueva direccion: ");
                encontrado.setDireccion(lector.next());
                System.out.println("Ingrese las nuevas estrellas: ");
                encontrado.setEstrellas(lector.nextDouble());
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarHotel() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("Ingrese el id del hotel: ");
            int id = lector.nextInt();
            Hotel encontrado = this.laAgencia.buscarHotel(id);
            if (encontrado == null) {
                System.out.println("Hotel no encontrado");
            } else {
                this.laAgencia.eliminarHotel(encontrado);
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    // ==================== HABITACIONES ====================
    public void menuHabitaciones() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id del hotel: ");
        int idHotel = lector.nextInt();
        Hotel elHotel = this.laAgencia.buscarHotel(idHotel);
        if (elHotel == null) {
            System.out.println("Hotel no encontrado");
            return;
        }

        boolean bandera = true;
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Habitaciones de " + elHotel.getNombre() + " ---");
                System.out.println("1. Listar habitaciones");
                System.out.println("2. Buscar habitacion");
                System.out.println("3. Crear habitacion");
                System.out.println("4. Actualizar habitacion");
                System.out.println("5. Eliminar habitacion");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Habitacion actual : elHotel.getMishabitaciones()) {
                        System.out.println(actual.getId() + " - Num: " + actual.getNumero()
                                + " - Tipo: " + actual.getTipo() + " - Precio: " + actual.getPrecioNoche());
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id de la habitacion: ");
                    Habitacion encontrada = elHotel.buscarHabitacion(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Habitacion no encontrada");
                    } else {
                        System.out.println(encontrada.getId() + " - Num: " + encontrada.getNumero());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id: ");
                    int id = lector.nextInt();
                    System.out.println("Ingrese el numero: ");
                    int numero = lector.nextInt();
                    System.out.println("Ingrese la capacidad: ");
                    int capacidad = lector.nextInt();
                    System.out.println("Ingrese el tipo: ");
                    String tipo = lector.next();
                    System.out.println("Ingrese el precio por noche: ");
                    double precio = lector.nextDouble();
                    elHotel.agregarHabitacion(new Habitacion(id, numero, capacidad, tipo, precio));
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id de la habitacion: ");
                    Habitacion encontrada = elHotel.buscarHabitacion(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Habitacion no encontrada");
                    } else {
                        System.out.println("Ingrese el nuevo tipo: ");
                        encontrada.setTipo(lector.next());
                        System.out.println("Ingrese el nuevo precio por noche: ");
                        encontrada.setPrecioNoche(lector.nextDouble());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id de la habitacion: ");
                    Habitacion encontrada = elHotel.buscarHabitacion(lector.nextInt());
                    if (encontrada == null) {
                        System.out.println("Habitacion no encontrada");
                    } else {
                        elHotel.eliminarHabitacion(encontrada);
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

    // ==================== CARROS ====================
    public void menuCarros() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el id del hotel: ");
        int idHotel = lector.nextInt();
        Hotel elHotel = this.laAgencia.buscarHotel(idHotel);
        if (elHotel == null) {
            System.out.println("Hotel no encontrado");
            return;
        }

        boolean bandera = true;
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println();
                System.out.println("--- Carros de " + elHotel.getNombre() + " ---");
                System.out.println("1. Listar carros");
                System.out.println("2. Buscar carro");
                System.out.println("3. Crear carro");
                System.out.println("4. Actualizar carro");
                System.out.println("5. Eliminar carro");
                System.out.println("0. Volver");
                opcion = lector.nextInt();

                if (opcion == 1) {
                    for (Carro actual : elHotel.getMiscarros()) {
                        System.out.println(actual.getId() + " - " + actual.getPlaca()
                                + " - " + actual.getMarca() + " " + actual.getModelo());
                    }
                } else if (opcion == 2) {
                    System.out.println("Ingrese el id del carro: ");
                    Carro encontrado = elHotel.buscarCarro(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Carro no encontrado");
                    } else {
                        System.out.println(encontrado.getId() + " - " + encontrado.getPlaca());
                    }
                } else if (opcion == 3) {
                    System.out.println("Ingrese el id: ");
                    int id = lector.nextInt();
                    System.out.println("Ingrese la placa: ");
                    String placa = lector.next();
                    System.out.println("Ingrese la capacidad: ");
                    int capacidad = lector.nextInt();
                    System.out.println("Ingrese la marca: ");
                    String marca = lector.next();
                    System.out.println("Ingrese el modelo: ");
                    String modelo = lector.next();
                    elHotel.agregarCarro(new Carro(id, placa, capacidad, marca, modelo));
                } else if (opcion == 4) {
                    System.out.println("Ingrese el id del carro: ");
                    Carro encontrado = elHotel.buscarCarro(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Carro no encontrado");
                    } else {
                        System.out.println("Ingrese la nueva placa: ");
                        encontrado.setPlaca(lector.next());
                        System.out.println("Ingrese la nueva capacidad: ");
                        encontrado.setCapacidad(lector.nextInt());
                    }
                } else if (opcion == 5) {
                    System.out.println("Ingrese el id del carro: ");
                    Carro encontrado = elHotel.buscarCarro(lector.nextInt());
                    if (encontrado == null) {
                        System.out.println("Carro no encontrado");
                    } else {
                        elHotel.eliminarCarro(encontrado);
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
