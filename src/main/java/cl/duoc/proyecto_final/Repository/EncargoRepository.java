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
        try{
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM encargo";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Encargo e;
                String codigo = rs.getString(1);
                String tipoMadera = rs.getString(3);
                double costoBaseMateriales = rs.getDouble(4);
                LocalDate fechaEntregaComprometida = rs.getDate(String.valueOf(5)).toLocalDate();
                String estado = rs.getString(6);
                String tipoMueble = rs.getString(2);
                if(tipoMueble.equals("Mesa")){
                    int cantidadPuestos = rs.getInt(11);
                    boolean esExtensible = rs.getBoolean(12);
                    e = new Mesa(codigo,tipoMadera,tipoMueble,costoBaseMateriales,fechaEntregaComprometida,estado,,cantidadPuestos,esExtensible);
                }
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }
    }

    public Encargo buscarEncargoPorCodigo(String codigoBuscar) throws SQLException{
        Encargo encargo = null;
        try{
            coneLocal = new Conexion().getCone();
            String sqlEncargo = "SELECT * FROM encargo WHERE codigo = ?";
            PreparedStatement psEncargo = coneLocal.prepareStatement(sqlEncargo);
            psEncargo.setString(1, codigoBuscar);
            ResultSet rsEncargo = psEncargo.executeQuery();
            if (rsEncargo.next()) {
                String codigo = rsEncargo.getString(1);
                String tipoMadera = rsEncargo.getString(3);
                double costoBaseMateriales = rsEncargo.getDouble(4);
                LocalDate fechaEntregaComprometida = rsEncargo.getDate(String.valueOf(5)).toLocalDate();
                String estado = rsEncargo.getString(6);
                String rutCliente = rsEncargo.getString(7);

                Cliente cliente = null;
                String sqlCliente = "SELECT * FROM cliente WHERE codigo = ?";
                PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
                psCliente.setString(1, codigoBuscar);
                ResultSet rsCliente = psCliente.executeQuery();

                if (rsCliente.next()) {
                    cliente = new Cliente(
                            rsCliente.getString(1),
                            rsCliente.getString(2),
                            rsCliente.getString(3)
                    );
                }
            }
            String tipoMueble = rsEncargo.getString(2);
            if(tipoMueble.equals("Mesa")) {
                int cantidadPuestos = rsEncargo.getInt(8);
                boolean esExtensible = rsEncargo.getBoolean(9);
                encargo = new Mesa(codigo,)
            }else if(tipoMueble.equals("Estante")) {
                int cantidadPuestos = rsEncargo.getInt(10);
                boolean esExtensible = rsEncargo.getBoolean(11);
            }else if(tipoMueble.equals("Escritorio")) {
                int cantidadPuestos = rsEncargo.getInt(12);
                boolean esExtensible = rsEncargo.getBoolean(13);
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return encargo;
    }
}