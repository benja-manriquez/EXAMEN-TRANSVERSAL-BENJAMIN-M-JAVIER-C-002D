package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public class Escritorio extends Encargo {
    private int cantidadCajones;
    private boolean tienePasacables;

    public Escritorio() {
        super();
    }

    public Escritorio(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente, int cantidadCajones, boolean tienePasacables) {
        super(codigo, tipoMadera, costoBaseMateriales, fechaEntregaComprometida, estado, cliente);
        setCantidadCajones(cantidadCajones);
        this.tienePasacables = tienePasacables;
    }

    @Override
    public double calcularPresupuestoTotal() {
        double total = getCostoBaseMateriales() + 30000.0 + (7000.0 * cantidadCajones);
        if (tienePasacables == true) {
            total = total + 5000.0;
        }
        total = total + calcularRecargoMadera();
        return total;
    }
    @Override
    public int obtenerMesesGarantia() {
        return 12;
    }

    @Override
    public String generarEtiquetaTaller() {
        return super.generarEtiquetaTaller() + " | Escritorio (" + cantidadCajones + " cajones)";
    }

    public int getCantidadCajones() {
        return cantidadCajones;
    }

    public void setCantidadCajones(int cantidadCajones) {
        if (cantidadCajones >= 0 && cantidadCajones <= 12) {
            this.cantidadCajones = cantidadCajones;
        } else {
            throw new IllegalArgumentException("La cantidad de cajones debe estar entre 0 y 12.");
        }
    }

    public boolean isTienePasacables() {
        return tienePasacables;
    }

    public void setTienePasacables(boolean tienePasacables) {
        this.tienePasacables = tienePasacables;
    }
}