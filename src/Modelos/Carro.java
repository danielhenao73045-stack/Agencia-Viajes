package Modelos;

public class Carro extends Vehiculo {
    private String marca;
    private String modelo;
    private Hotel miHotel;

    public Carro(int id, String placa, int capacidad, String marca, String modelo) {
        super(id, placa, capacidad);
        this.marca = marca;
        this.modelo = modelo;
        this.miHotel = null;
    }

    @Override
    public String getTipoTransporte() {
        return "Terrestre";
    }

    @Override
    public String getEmpresaProveedora() {
        return this.miHotel != null ? this.miHotel.getNombre() : "Sin hotel";
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Hotel getMiHotel() { return miHotel; }
    public void setMiHotel(Hotel miHotel) { this.miHotel = miHotel; }
}
