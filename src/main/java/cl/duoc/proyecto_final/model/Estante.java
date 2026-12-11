package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public class Estante extends  Encargo{
    private int cantidadRepisas;
    private double alturaCm;

    public Estante() {
    }

    public Estante(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente, int cantidadRepisas, double alturaCm) {
        super(codigo, tipoMadera, costoBaseMateriales, fechaEntregaComprometida, estado, cliente);
        this.cantidadRepisas = cantidadRepisas;
        this.alturaCm = alturaCm;
    }

    public int getCantidadRepisas() {
        return cantidadRepisas;
    }

    public void setCantidadRepisas(int cantidadRepisas) {
        this.cantidadRepisas = cantidadRepisas;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(double alturaCm) {
        this.alturaCm = alturaCm;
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
