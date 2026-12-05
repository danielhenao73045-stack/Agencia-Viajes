package Persistencia;

import Modelos.Agencia;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class AlmacenamientoBinario implements Almacenamiento {

    private static final String ARCHIVO = "agencia.dat";
    private static final String TEMPORAL = "agencia.dat.tmp";

    // Se escribe en un archivo temporal y solo si todo salio bien se reemplaza
    // agencia.dat, para no dejar nunca un archivo a medias.
    @Override
    public void guardar(Agencia laAgencia) throws Exception {
        Path temporal = Paths.get(TEMPORAL);
        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(temporal.toFile()))) {
            salida.writeObject(laAgencia);
        } catch (Throwable e) {
            Files.deleteIfExists(temporal);
            throw e;
        }
        Files.move(temporal, Paths.get(ARCHIVO), StandardCopyOption.REPLACE_EXISTING);
    }

    @Override
    public Agencia cargar() throws Exception {
        Agencia laAgencia;
        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(ARCHIVO))) {
            laAgencia = (Agencia) entrada.readObject();
        }
        laAgencia.reconstruirReferencias();
        return laAgencia;
    }
}
