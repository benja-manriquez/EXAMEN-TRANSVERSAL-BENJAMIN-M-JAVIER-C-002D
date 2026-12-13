package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public class Estante extends Encargo {
    private int cantidadRepisas;
    private double alturaCm;

    public Estante() {
        super();
    }

    public Estante(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente, int cantidadRepisas, double alturaCm) {
        super(codigo, tipoMadera, costoBaseMateriales, fechaEntregaComprometida, estado, cliente);
        setCantidadRepisas(cantidadRepisas);
        setAlturaCm(alturaCm);
    }

    @Override
    public double calcularPresupuestoTotal() {
        double total = getCostoBaseMateriales() + 18000.0 + (4500.0 * cantidadRepisas);
        if (alturaCm > 180.0) {
            total = total + 10000.0;
        }
        total = total + calcularRecargoMadera();
        return total;
    }

    @Override
    public int obtenerMesesGarantia() {
        return 6;
    }

    @Override
    public String generarEtiquetaTaller() {
        return super.generarEtiquetaTaller() + " | Estante (" + cantidadRepisas + " repisas)";
    }

    public int getCantidadRepisas() {
        return cantidadRepisas;
    }

    public void setCantidadRepisas(int cantidadRepisas) {
        if (cantidadRepisas >= 2 && cantidadRepisas <= 20) {
            this.cantidadRepisas = cantidadRepisas;
        } else {
            throw new IllegalArgumentException("La cantidad de repisas debe estar entre 2 y 20.");
        }
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(double alturaCm) {
        if (alturaCm >= 30 && alturaCm <= 350) {
            this.alturaCm = alturaCm;
        } else {
            throw new IllegalArgumentException("La altura del estante debe estar entre 30 y 350 cm.");
        }
    }
}