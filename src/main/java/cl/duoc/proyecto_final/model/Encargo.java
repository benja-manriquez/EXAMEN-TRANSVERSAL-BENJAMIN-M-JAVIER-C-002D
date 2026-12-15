package cl.duoc.proyecto_final.model;

import java.time.LocalDate;

public abstract class Encargo implements Garantizable {
    private String codigo;
    private String tipoMadera;
    private double costoBaseMateriales;
    private LocalDate fechaEntregaComprometida;
    private String estado;
    private Cliente cliente;

    public Encargo() {
    }

    public Encargo(String codigo, String tipoMadera, double costoBaseMateriales, LocalDate fechaEntregaComprometida, String estado, Cliente cliente) {
        setCodigo(codigo);
        setTipoMadera(tipoMadera);
        setCostoBaseMateriales(costoBaseMateriales);
        setFechaEntregaComprometida(fechaEntregaComprometida);
        setEstado(estado);
        setCliente(cliente);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        String limpio = codigo.trim().toUpperCase();

        if (!limpio.startsWith("ENC-")) {
            throw new IllegalArgumentException("El código debe comenzar con ENC- (ejemplo: ENC-001).");
        }

        String numeros = limpio.substring(4); // lo que va después de "ENC-"

        try {
            int numero = Integer.parseInt(numeros);
            if (numero <= 0) {
                throw new IllegalArgumentException("El número del código debe ser mayor a 0 (ejemplo: ENC-001).");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Después de ENC- solo puede haber números (ejemplo: ENC-001).");
        }

        this.codigo = limpio;
    }

    public String getTipoMadera() {
        return tipoMadera;
    }

    public void setTipoMadera(String tipoMadera) {
        if (tipoMadera == null || tipoMadera.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de madera no puede estar vacío.");
        }
        this.tipoMadera = tipoMadera.trim();
    }

    public double getCostoBaseMateriales() {
        return costoBaseMateriales;
    }

    public void setCostoBaseMateriales(double costoBaseMateriales) {
        if (costoBaseMateriales <= 0) {
            throw new IllegalArgumentException("El costo base debe ser mayor a 0.");
        }
        this.costoBaseMateriales = costoBaseMateriales;
    }

    public LocalDate getFechaEntregaComprometida() {
        return fechaEntregaComprometida;
    }

    public void setFechaEntregaComprometida(LocalDate fechaEntregaComprometida) {
        if (fechaEntregaComprometida == null) {
            throw new IllegalArgumentException("La fecha de entrega no puede estar vacía.");
        }
        this.fechaEntregaComprometida = fechaEntregaComprometida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        this.estado = estado.trim();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede estar vacío.");
        }
        this.cliente = cliente;
    }

    public boolean avanzarEstado() {
        if ("En corte".equalsIgnoreCase(this.estado)) {
            this.estado = "En armado";
            return true;
        } else if ("En armado".equalsIgnoreCase(this.estado)) {
            this.estado = "Terminado";
            return true;
        }
        return false;
    }

    public double calcularRecargoMadera() {
        if (tipoMadera == null) {
            return 0;
        } else if (tipoMadera.equalsIgnoreCase("Roble")) {
            return 15000;
        } else if (tipoMadera.equalsIgnoreCase("Raulí")) {
            return 15000;
        } else {
            return 0;
        }
    }

    public abstract double calcularPresupuestoTotal();

    @Override
    public String generarEtiquetaTaller() {
        return "[" + codigo + "] " + tipoMadera + " | Estado: " + estado + " | Entrega: " + fechaEntregaComprometida;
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

    public String getTipoMueble() {
        if (this instanceof Mesa) {
            return "Mesa";
        } else if (this instanceof Estante) {
            return "Estante";
        } else if (this instanceof Escritorio) {
            return "Escritorio";
        } else {
            return "";
        }
    }

    public int getMesesGarantia() {
        return obtenerMesesGarantia();
    }

    public double getPrecioTotal() {
        return calcularPresupuestoTotal();
    }
}