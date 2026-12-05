package Persistencia;

import Modelos.Agencia;

public interface Almacenamiento {
    void guardar(Agencia laAgencia) throws Exception;
    Agencia cargar() throws Exception;
}
