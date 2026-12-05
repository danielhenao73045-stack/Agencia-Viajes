import Modelos.Agencia;
import Persistencia.AlmacenamientoBinario;
import Persistencia.AlmacenamientoJSON;
import Vistas.VistaAgencia;
import java.io.File;
import java.util.Scanner;

public class
Main {
    public static void main(String[] args) {
        AlmacenamientoBinario almacen = new AlmacenamientoBinario();
        AlmacenamientoJSON almacenJson = new AlmacenamientoJSON();
        Scanner lector = new Scanner(System.in);
        Agencia laAgencia = null;

        /*
        // Descomenta este bloque solo cuando quieras crear una agencia nueva desde cero:
        try {
            File archivoJson = new File("agencia.json");
            File archivoDat = new File("agencia.dat");
            if (archivoJson.exists()) {
                archivoJson.delete();
            }
            if (archivoDat.exists()) {
                archivoDat.delete();
            }

            System.out.println("Ingrese el id de la agencia: ");
            int id = lector.nextInt();
            System.out.println("Ingrese el nombre de la agencia: ");
            lector.nextLine();
            String nombre = lector.nextLine();

            laAgencia = new Agencia(id, nombre);
            almacenJson.guardar(laAgencia);
            almacen.guardar(laAgencia);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        */

        try {
            if (laAgencia == null) {
                // El binario es el formato principal porque conserva todas las
                // relaciones entre objetos. El JSON queda como respaldo legible.
                if (new File("agencia.dat").exists()) {
                    laAgencia = almacen.cargar();
                } else if (new File("agencia.json").exists()) {
                    laAgencia = almacenJson.cargar();
                } else {
                    System.out.println("Ingrese el id de la agencia: ");
                    int id = lector.nextInt();
                    System.out.println("Ingrese el nombre de la agencia: ");
                    lector.nextLine();
                    String nombre = lector.nextLine();
                    laAgencia = new Agencia(id, nombre);
                }
            }

            System.out.println("Bienvenido a " + laAgencia.getNombre());
            VistaAgencia vistaAgencia = new VistaAgencia(laAgencia);
            vistaAgencia.menu();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (laAgencia != null) {
            // Primero el binario: es el que no debe fallar nunca.
            try {
                almacen.guardar(laAgencia);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            // El JSON va aparte: si falla, no se pierde lo ya guardado en el binario.
            try {
                almacenJson.guardar(laAgencia);
            } catch (Throwable e) {
                System.out.println("No se pudo guardar el JSON: " + e);
            }
        }
    }
}

void main() {
}
