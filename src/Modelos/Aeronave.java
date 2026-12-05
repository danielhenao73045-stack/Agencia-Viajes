package Modelos;

public class Aeronave extends Vehiculo {
    private String modelo;
    private Aerolinea miAerolinea;

    public Aeronave(int id, String placa, int capacidad, String modelo) {
        super(id, placa, capacidad);
        this.modelo = modelo;
        this.miAerolinea = null;
    }

    @Override
    public String getTipoTransporte() {
        return "Aereo";
    }

    @Override
    public String getEmpresaProveedora() {
        return this.miAerolinea != null ? this.miAerolinea.getNombre() : "Sin aerolinea";
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Aerolinea getMiAerolinea() { return miAerolinea; }
    public void setMiAerolinea(Aerolinea miAerolinea) { this.miAerolinea = miAerolinea; }
}
