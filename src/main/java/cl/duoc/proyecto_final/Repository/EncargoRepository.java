package cl.duoc.proyecto_final.Repository;


import cl.duoc.proyecto_final.model.Encargo;
import cl.duoc.proyecto_final.utils.Conexion;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import cl.duoc.proyecto_final.model.Escritorio;
import cl.duoc.proyecto_final.model.Estante;
import cl.duoc.proyecto_final.model.Cliente;
import cl.duoc.proyecto_final.model.Mesa;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

import cl.duoc.proyecto_final.utils.Conexion;

import javax.imageio.plugins.jpeg.JPEGImageReadParam;

public class EncargoRepository {
    private Connection coneLocal;

    public EncargoRepository() {
    }

    public boolean agregarEncargo(Encargo encargo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            //IGNORE: permite que el mismo cliente haga varios pedidos , como es primary key  si no tiene el ignore  , se rompe  y no deja al mismo
            //cliente registrar varios encargos
            String sqlCliente = "INSERT IGNORE INTO cliente VALUES(?,?,?)";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1,encargo.getCliente().getRut());
            psCliente.setString(2,encargo.getCliente().getNombreCompleto());
            psCliente.setString(3,encargo.getCliente().getTelefono());
            psCliente.executeUpdate();
            String sql="INSERT INTO encargo VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,encargo.getCodigo());
            ps.setString(3,encargo.getTipoMadera());
            ps.setDouble(4,encargo.getCostoBaseMateriales());
            ps.setDate(5,Date.valueOf(encargo.getFechaEntregaComprometida()));
            ps.setString(6,encargo.getEstado());
            ps.setString(7,encargo.getCliente().getRut());
            if (encargo instanceof Mesa mesa) {
                ps.setString(2,"Mesa");
                ps.setInt(8,mesa.getCantidadPuestos());
                ps.setBoolean(9,mesa.isEsExtensible());
                ps.setNull(10,Types.INTEGER);
                ps.setNull(11,Types.DOUBLE);
                ps.setNull(12,Types.INTEGER);
                ps.setNull(13,Types.BOOLEAN);
            } else if (encargo instanceof Estante estante) {
                ps.setString(2,"Estante");
                ps.setNull(8,Types.INTEGER);
                ps.setNull(9,Types.BOOLEAN);
                ps.setInt(10,estante.getCantidadRepisas());
                ps.setDouble(11,estante.getAlturaCm());
                ps.setNull(12,Types.INTEGER);
                ps.setNull(13,Types.BOOLEAN);
            } else if (encargo instanceof Escritorio escritorio) {
                ps.setString(2, "Escritorio");
                ps.setNull(8,Types.INTEGER);
                ps.setNull(9,Types.BOOLEAN);
                ps.setNull(10,Types.INTEGER);
                ps.setNull(11,Types.DOUBLE);
                ps.setInt(12,escritorio.getCantidadCajones());
                ps.setBoolean(13,escritorio.isTienePasacables());
            }
            int i=ps.executeUpdate();
            if (i==1) {
                resp=true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarEncargo(Encargo encargo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sqlCliente = "UPDATE cliente SET nombre_completo = ?, telefono = ? WHERE rut = ?";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1,encargo.getCliente().getNombreCompleto());
            psCliente.setString(2,encargo.getCliente().getTelefono());
            psCliente.setString(3,encargo.getCliente().getRut());
            psCliente.executeUpdate();
            String sql = "UPDATE encargo SET tipo_mueble = ?, tipo_madera = ?, costo_base_materiales = ?,fecha_entrega_comprometida = ?, estado = ?, cliente_rut = ?,cantidad_puestos = ?, es_extensible = ?, cantidad_repisas = ?,altura_cm = ?, cantidad_cajones = ?, tiene_pasacables = ? " +
                    "WHERE codigo = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(2, encargo.getTipoMadera());
            ps.setDouble(3, encargo.getCostoBaseMateriales());
            ps.setDate(4, Date.valueOf(encargo.getFechaEntregaComprometida()));
            ps.setString(5, encargo.getEstado());
            ps.setString(6, encargo.getCliente().getRut());
            if (encargo instanceof Mesa mesa) {
                ps.setString(1,"Mesa");
                ps.setInt(7,mesa.getCantidadPuestos());
                ps.setBoolean(8,mesa.isEsExtensible());
                ps.setNull(9,Types.INTEGER);
                ps.setNull(10,Types.DOUBLE);
                ps.setNull(11,Types.INTEGER);
                ps.setNull(12,Types.BOOLEAN);
            } else if (encargo instanceof Estante estante) {
                ps.setString(1,"Estante");
                ps.setNull(7,Types.INTEGER);
                ps.setNull(8,Types.BOOLEAN);
                ps.setInt(9,estante.getCantidadRepisas());
                ps.setDouble(10,estante.getAlturaCm());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.BOOLEAN);
            } else if (encargo instanceof Escritorio escritorio) {
                ps.setString(1, "Escritorio");
                ps.setNull(7,Types.INTEGER);
                ps.setNull(8,Types.BOOLEAN);
                ps.setNull(9,Types.INTEGER);
                ps.setNull(10,Types.DOUBLE);
                ps.setInt(11,escritorio.getCantidadCajones());
                ps.setBoolean(12,escritorio.isTienePasacables());
            }
            ps.setString(13, encargo.getCodigo());
            int i=ps.executeUpdate();
            if (i==1) {
                resp=true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarEncargo (String codigo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM encargo WHERE codigo = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            int i=ps.executeUpdate();
            if (i==1) {
                resp=true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Encargo> obtenerEncargos() throws SQLException {
        ArrayList<Encargo> encargos = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sqlEncargo = "SELECT * FROM encargo";
            PreparedStatement psEncargo = coneLocal.prepareStatement(sqlEncargo);
            ResultSet rsEncargo = psEncargo.executeQuery();

            while (rsEncargo.next()) {
                String codigo = rsEncargo.getString(1);
                String tipoMueble = rsEncargo.getString(2);
                String tipoMadera = rsEncargo.getString(3);
                double costoBase = rsEncargo.getDouble(4);
                LocalDate fechaEntrega = rsEncargo.getDate(5) != null ? rsEncargo.getDate(5).toLocalDate() : null;
                String estado = rsEncargo.getString(6);
                String rutCliente = rsEncargo.getString(7);

                Cliente cliente = null;
                String sqlCliente = "SELECT * FROM cliente WHERE rut = ?";
                PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
                psCliente.setString(1, rutCliente);
                ResultSet rsCliente = psCliente.executeQuery();
                if (rsCliente.next()) {
                    cliente = new Cliente(
                            rsCliente.getString(1),
                            rsCliente.getString(2),
                            rsCliente.getString(3)
                    );
                }
                rsCliente.close();
                psCliente.close();

                Encargo e = null;
                if ("Mesa".equalsIgnoreCase(tipoMueble)) {
                    int cantidadPuestos = rsEncargo.getInt(8);
                    boolean esExtensible = rsEncargo.getBoolean(9);
                    e = new Mesa(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantidadPuestos, esExtensible);
                } else if ("Estante".equalsIgnoreCase(tipoMueble)) {
                    int cantidadRepisas = rsEncargo.getInt(10);
                    double alturaCm = rsEncargo.getDouble(11);
                    e = new Estante(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantidadRepisas, alturaCm);
                } else if ("Escritorio".equalsIgnoreCase(tipoMueble)) {
                    int cantidadCajones = rsEncargo.getInt(12);
                    boolean tienePasacables = rsEncargo.getBoolean(13);
                    e = new Escritorio(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantidadCajones, tienePasacables);
                }

                if (e != null) {
                    encargos.add(e);
                }
            }

            rsEncargo.close();
            psEncargo.close();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return encargos;
    }

    public Encargo buscarEncargoPorCodigo(String codigoBuscado) throws SQLException {
        Encargo encargo = null;
        try {
            coneLocal = new Conexion().getCone();
            String sqlEncargo = "SELECT * FROM encargo WHERE codigo = ?";
            PreparedStatement psEncargo = coneLocal.prepareStatement(sqlEncargo);
            psEncargo.setString(1, codigoBuscado);
            ResultSet rsEncargo = psEncargo.executeQuery();

            if (rsEncargo.next()) {
                String codigo = rsEncargo.getString(1);
                String tipoMueble = rsEncargo.getString(2);
                String tipoMadera = rsEncargo.getString(3);
                double costoBase = rsEncargo.getDouble(4);
                LocalDate fechaEntrega = rsEncargo.getDate(5) != null ? rsEncargo.getDate(5).toLocalDate() : null;
                String estado = rsEncargo.getString(6);
                String rutCliente = rsEncargo.getString(7);

                Cliente cliente = null;
                String sqlCliente = "SELECT * FROM cliente WHERE rut = ?";
                PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
                psCliente.setString(1, rutCliente);
                ResultSet rsCliente = psCliente.executeQuery();
                if (rsCliente.next()) {
                    cliente = new Cliente(
                            rsCliente.getString(1),
                            rsCliente.getString(2),
                            rsCliente.getString(3)
                    );
                }
                rsCliente.close();
                psCliente.close();

                if ("Mesa".equalsIgnoreCase(tipoMueble)) {
                    int cantidadPuestos = rsEncargo.getInt(8);
                    boolean esExtensible = rsEncargo.getBoolean(9);
                    encargo = new Mesa(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantidadPuestos, esExtensible);
                } else if ("Estante".equalsIgnoreCase(tipoMueble)) {
                    int cantidadRepisas = rsEncargo.getInt(10);
                    double alturaCm = rsEncargo.getDouble(11);
                    encargo = new Estante(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantidadRepisas, alturaCm);
                } else if ("Escritorio".equalsIgnoreCase(tipoMueble)) {
                    int cantidadCajones = rsEncargo.getInt(12);
                    boolean tienePasacables = rsEncargo.getBoolean(13);
                    encargo = new Escritorio(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantidadCajones, tienePasacables);
                }
            }

            rsEncargo.close();
            psEncargo.close();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return encargo;
    }

    public boolean actualizarEstado(String codigo, String nuevoEstado) throws SQLException {
        boolean actualizado = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE encargo SET estado = ? WHERE codigo = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, nuevoEstado);
            ps.setString(2, codigo);

            if (ps.executeUpdate() > 0) {
                actualizado = true;
            }
            ps.close();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return actualizado;
    }
}