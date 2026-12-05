package Modelos;

import java.util.LinkedList;

public class Cliente extends Usuario {
    private LinkedList<Participante> misParticipantes;

    public Cliente(int id, String nombre, String telefono, String correo) {
        super(id, nombre, telefono, correo);
        this.misParticipantes = new LinkedList<>();
    }

    public void agregarParticipante(Participante nuevo) {
        this.misParticipantes.add(nuevo);
    }

    public LinkedList<Participante> getMisParticipantes() { return misParticipantes; }
    public void setMisParticipantes(LinkedList<Participante> misParticipantes) { this.misParticipantes = misParticipantes; }
}
