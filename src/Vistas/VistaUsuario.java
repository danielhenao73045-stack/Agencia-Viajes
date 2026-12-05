package Vistas;

import Modelos.Agencia;
import Modelos.Cliente;
import Modelos.Guia;
import Modelos.Usuario;
import java.util.Scanner;

public class VistaUsuario {
    Agencia laAgencia;

    public VistaUsuario(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("Ingrese una opcion");
                System.out.println("1. Listar usuarios");
                System.out.println("2. Buscar usuario");
                System.out.println("3. Crear usuario");
                System.out.println("4. Actualizar usuario");
                System.out.println("5. Eliminar usuario");
                System.out.println("0. Salir");
                opcion = lector.nextInt();
                if (opcion == 1) {
                    this.listarUsuarios();
                } else if (opcion == 2) {
                    this.buscarUsuario();
                } else if (opcion == 3) {
                    this.crearUsuario();
                } else if (opcion == 4) {
                    this.actualizarUsuario();
                } else if (opcion == 5) {
                    this.eliminarUsuario();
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

    public void listarUsuarios() {
        for (Usuario actual : this.laAgencia.getMisUsuarios()) {
            System.out.println(actual.getId() + " - " + actual.getNombre() + " - " + actual.getCorreo());
        }
    }

    public void buscarUsuario() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el identificador del usuario a buscar");
        try {
            int id = lector.nextInt();
            Usuario encontrado = this.laAgencia.buscarUsuario(id);
            if (encontrado == null) {
                System.out.println("Usuario no encontrado");
            } else {
                System.out.println(encontrado.getId() + " - " + encontrado.getNombre() + " - " + encontrado.getCorreo());
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void crearUsuario() {
        Scanner lector = new Scanner(System.in);
        try {
            System.out.println("1. Cliente | 2. Guia");
            int tipo = lector.nextInt();
            System.out.println("Ingrese el id: ");
            int id = lector.nextInt();
            System.out.println("Ingrese el nombre: ");
            String nombre = lector.next();
            System.out.println("Ingrese el telefono: ");
            String telefono = lector.next();
            System.out.println("Ingrese el correo: ");
            String correo = lector.next();

            if (tipo == 1) {
                Cliente nuevo = new Cliente(id, nombre, telefono, correo);
                this.laAgencia.agregarUsuario(nuevo);
            } else if (tipo == 2) {
                System.out.println("Ingrese la especialidad: ");
                String especialidad = lector.next();
                System.out.println("Ingrese los idiomas: ");
                String idiomas = lector.next();
                Guia nuevo = new Guia(id, nombre, telefono, correo, especialidad, idiomas);
                this.laAgencia.agregarUsuario(nuevo);
            } else {
                System.out.println("Tipo no valido");
            }
        } catch (Exception e) {
            System.out.println("Error en la creacion del usuario");
        }
    }

    public void actualizarUsuario() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el identificador del usuario a actualizar");
        try {
            int id = lector.nextInt();
            Usuario encontrado = this.laAgencia.buscarUsuario(id);
            if (encontrado == null) {
                System.out.println("Usuario no encontrado");
            } else {
                System.out.println("Ingrese el nuevo nombre: ");
                String nuevoNombre = lector.next();
                encontrado.setNombre(nuevoNombre);
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public void eliminarUsuario() {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese el identificador del usuario a eliminar");
        try {
            int id = lector.nextInt();
            Usuario encontrado = this.laAgencia.buscarUsuario(id);
            if (encontrado == null) {
                System.out.println("Usuario no encontrado");
            } else {
                this.laAgencia.eliminarUsuario(encontrado);
            }
        } catch (Exception e) {
            System.out.println("Valor invalido");
        }
    }

    public Agencia getLaAgencia() { return laAgencia; }
    public void setLaAgencia(Agencia laAgencia) { this.laAgencia = laAgencia; }
}
