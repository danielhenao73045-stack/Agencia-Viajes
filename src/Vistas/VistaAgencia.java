package Vistas;
import Modelos.Agencia;
import java.util.Scanner;

public class VistaAgencia {
    Agencia laAgencia;

    public VistaAgencia(Agencia laAgencia) {
        this.laAgencia = laAgencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner lector = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("Ingrese la opcion segun el siguiente menu");
                System.out.println("1. Gestionar Destinos, trayectos y transporte");
                System.out.println("2. Gestionar Hoteles");
                System.out.println("3. Gestionar Usuarios");
                System.out.println("4. Gestionar Planes y Actividades");
                System.out.println("5. Gestionar Viajes");
                System.out.println("6. Ver Reportes");
                System.out.println("0. Terminar");
                opcion = lector.nextInt();
                if (opcion == 1) {
                    VistaTransporte vistaTransporte = new VistaTransporte(laAgencia);
                    vistaTransporte.menu();
                } else if (opcion == 2) {
                    VistaHotel vistaHotel = new VistaHotel(laAgencia);
                    vistaHotel.menu();
                } else if (opcion == 3) {
                    VistaUsuario vistaUsuario = new VistaUsuario(laAgencia);
                    vistaUsuario.menu();
                } else if (opcion == 4) {
                    VistaPlan vistaPlan = new VistaPlan(laAgencia);
                    vistaPlan.menu();
                } else if (opcion == 5) {
                    VistaViaje vistaViaje = new VistaViaje(laAgencia);
                    vistaViaje.menu();
                } else if (opcion == 6) {
                    VistaReportes vistaReportes = new VistaReportes(laAgencia);
                    vistaReportes.menu();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opcion no valida");
                }
            } catch (Exception e) {
                System.out.println("Haz ingresado un valor erroneo");
                lector.nextLine();
            }
        }
    }

    public Agencia getLaAgencia() { return laAgencia; }
    public void setLaAgencia(Agencia laAgencia) { this.laAgencia = laAgencia; }
}

