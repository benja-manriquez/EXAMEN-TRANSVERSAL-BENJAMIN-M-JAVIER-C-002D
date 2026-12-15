package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public class Mesa extends Encargo {
    private int cantidadPuestos;
    private boolean esExtensible;

    public Mesa() {
        super();
    }

    public Mesa(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente, int cantidadPuestos, boolean esExtensible) {
        super(codigo, tipoMadera, costoBaseMateriales, fechaEntregaComprometida, estado, cliente);
        setCantidadPuestos(cantidadPuestos);
        this.esExtensible = esExtensible;
    }

    public Mesa(String codigo, String tipoMadera, String tipoMueble, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, String clienteRut, String nombreCompleto, String telefono) {
    }

    @Override
    public double calcularPresupuestoTotal() {
        double total = getCostoBaseMateriales() + 25000.0 + (6000.0 * cantidadPuestos);
        if (esExtensible == true) {
            total = total + 12000.0;
        }
        total = total + calcularRecargoMadera();
        return total;
    }

    @Override
    public int obtenerMesesGarantia() {
        if (esExtensible) {
            return 18;
        } else {
            return 12;
        }
    }
    @Override
    public String generarEtiquetaTaller() {
        return super.generarEtiquetaTaller() + " | Mesa (" + cantidadPuestos + " puestos)";
    }

    public int getCantidadPuestos() {
        return cantidadPuestos;
    }

    public void setCantidadPuestos(int cantidadPuestos) {
        if (cantidadPuestos >= 1 && cantidadPuestos <= 10) {
            this.cantidadPuestos = cantidadPuestos;
        } else {
            throw new IllegalArgumentException("La cantidad de puestos de la mesa debe estar entre 1 y 24.");
        }
    }

    public boolean isEsExtensible() {
        return esExtensible;
    }

    public void setEsExtensible(boolean esExtensible) {
        this.esExtensible = esExtensible;
    }
}