package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public class Mesa extends Encargo {
    private int cantidadPuestos;
    private boolean esExtensible;

    public Mesa() {
    }

    public Mesa(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente, int cantidadPuestos, boolean esExtensible) {
        super(codigo, tipoMadera, costoBaseMateriales, fechaEntregaComprometida, estado, cliente);
        this.cantidadPuestos = cantidadPuestos;
        this.esExtensible = esExtensible;
    }

    public int getCantidadPuestos() {
        return cantidadPuestos;
    }

    public void setCantidadPuestos(int cantidadPuestos) {
        this.cantidadPuestos = cantidadPuestos;
    }

    public boolean isEsExtensible() {
        return esExtensible;
    }

    public void setEsExtensible(boolean esExtensible) {
        this.esExtensible = esExtensible;
    }


    @Override
    public double calcularPresupuestoTotal() {
        return 0;
    }

    @Override
    public int obtenerMesesGarantia() {
        return 0;
    }

    @Override
    public String generarEtiquetaTaller() {
        return "";
    }
}
