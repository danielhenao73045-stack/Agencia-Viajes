package Interfaces;
import java.time.LocalDateTime;

public interface Agendable {
    LocalDateTime getFechaInicio();
    LocalDateTime getFechaFin();

    default boolean seCruzaCon(Agendable otro) {
        if (otro == null || getFechaInicio() == null || getFechaFin() == null
                || otro.getFechaInicio() == null || otro.getFechaFin() == null) {
            return false;
        }
        return getFechaInicio().isBefore(otro.getFechaFin())
                && otro.getFechaInicio().isBefore(getFechaFin());
    }
}
