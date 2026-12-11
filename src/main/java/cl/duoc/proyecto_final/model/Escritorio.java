package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public class Escritorio extends Encargo {
    private int cantidadCajones;
    private boolean tienePasacables;

    public Escritorio() {
    }

    public Escritorio(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente, int cantidadCajones, boolean tienePasacables) {
        super(codigo, tipoMadera, costoBaseMateriales, fechaEntregaComprometida, estado, cliente);
        this.cantidadCajones = cantidadCajones;
        this.tienePasacables = tienePasacables;
    }

    public int getCantidadCajones() {
        return cantidadCajones;
    }

    public void setCantidadCajones(int cantidadCajones) {
        this.cantidadCajones = cantidadCajones;
    }

    public boolean isTienePasacables() {
        return tienePasacables;
    }

    public void setTienePasacables(boolean tienePasacables) {
        this.tienePasacables = tienePasacables;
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

