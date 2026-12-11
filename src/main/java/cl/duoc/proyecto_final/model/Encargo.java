package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public abstract class Encargo implements Garantizable  {
    private String codigo;
    private String tipoMadera;
    private double costoBaseMateriales;
    private LocalDate fechaEntregaComprometida;
    private String estado;
    private Cliente cliente;


    public Encargo() {
    }

    public Encargo(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente) {
        this.codigo = codigo;
        this.tipoMadera = tipoMadera;
        this.costoBaseMateriales = costoBaseMateriales;
        this.fechaEntregaComprometida = fechaEntregaComprometida;
        this.estado = estado;
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipoMadera() {
        return tipoMadera;
    }

    public void setTipoMadera(String tipoMadera) {
        this.tipoMadera = tipoMadera;
    }

    public double getCostoBaseMateriales() {
        return costoBaseMateriales;
    }

    public void setCostoBaseMateriales(double costoBaseMateriales) {
        this.costoBaseMateriales = costoBaseMateriales;
    }

    public LocalDate getFechaEntregaComprometida() {
        return fechaEntregaComprometida;
    }

    public void setFechaEntregaComprometida(LocalDate fechaEntregaComprometida) {
        this.fechaEntregaComprometida = fechaEntregaComprometida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Encargo{" +
                "codigo='" + codigo + '\'' +
                ", tipoMadera='" + tipoMadera + '\'' +
                ", costoBaseMateriales=" + costoBaseMateriales +
                ", fechaEntregaComprometida=" + fechaEntregaComprometida +
                ", estado='" + estado + '\'' +
                ", cliente=" + cliente +
                '}';
    }

    public double calcularRecargoMadera() {
        if (tipoMadera != null && (tipoMadera.equalsIgnoreCase("Roble") || tipoMadera.equalsIgnoreCase("Raulí"))) {
            return 15000;
        }
        return 0;
    }

    public abstract double calcularPresupuestoTotal();
}
