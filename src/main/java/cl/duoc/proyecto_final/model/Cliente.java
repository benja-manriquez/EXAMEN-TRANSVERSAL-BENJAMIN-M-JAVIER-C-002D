package cl.duoc.proyecto_final.model;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut) ;
        setNombreCompleto(nombreCompleto) ;
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del cliente es obligatorio.");
        }
        this.rut = rut.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
            if (telefono==null||telefono.trim().isEmpty()) {
                throw new IllegalArgumentException("El teléfono del cliente es obligatorio.");
            } else if (!telefono.trim().startsWith("+56")) {
                throw new IllegalArgumentException("El teléfono debe comenzar con +56 (ejemplo: +56912345678).");
            } else if (telefono.trim().length()!=12) {
                throw new IllegalArgumentException("El teléfono debe tener exactamente 12 caracteres (ejemplo: +56912345678).");
            } else {
                this.telefono = telefono.trim();
            }
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}

