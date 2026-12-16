package cl.duoc.proyecto_final.Controller;

import cl.duoc.proyecto_final.App;
import cl.duoc.proyecto_final.Repository.EncargoRepository;
import cl.duoc.proyecto_final.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class EncargoController {
    @FXML
    private Label labelError;
    @FXML
    private Label labelGestion;
    @FXML
    private TextField textFieldBuscar;
    @FXML
    private Button buttonBuscar;
    @FXML
    private Button buttonLimpiar;
    @FXML
    private Button buttonAgregar; //este es para pasar a la ventana de agregar jajaja
    @FXML
    private TableView<Encargo> TableViewEncargos;
    @FXML
    private TableColumn<Encargo, String> tableColumnCodigo;
    @FXML
    private TableColumn<Encargo, String> tableColumnMueble;
    @FXML
    private TableColumn<Encargo, Cliente> tableColumnCliente;
    @FXML
    private TableColumn<Encargo, String> tableColumnMadera;
    @FXML
    private TableColumn<Encargo, LocalDate> tableColumnEntrega;
    @FXML
    private TableColumn<Encargo, String> tableColumnEstado;
    @FXML
    private TableColumn<Encargo, Boolean> tableColumnGarantia;
    @FXML
    private TableColumn<Encargo, Double> tableColumnPrecioTotal;
    @FXML
    private Button buttonAvanzarEstado;
    @FXML
    private Button buttonModificar;
    @FXML
    private Button buttonEliminar;
    @FXML
    private Label labelMensaje;
    @FXML
    private Label labelRegistro;
    @FXML
    private Label labelDatosCliente;
    @FXML
    private GridPane gridPaneDatosCliente;
    @FXML
    private Label labelRUT;
    @FXML
    private TextField textFieldRUT;
    @FXML
    private Label labelNombre;
    @FXML
    private TextField textFieldNombre;
    @FXML
    private Label labelTelefono;
    @FXML
    private TextField textFieldTelefono;
    @FXML
    private Label labelDatosGenerales;
    @FXML
    private GridPane gridPaneDatosGenerales;
    @FXML
    private Label labelCodigoEnc;
    @FXML
    private TextField textFieldCodigoEnc;
    @FXML
    private Label labelTipoMueble;
    @FXML
    private ComboBox<String> comboBoxTipoMueble;
    @FXML
    private Label labelTipoMadera;
    @FXML
    private ComboBox<String> comboBoxTipoMadera;
    @FXML
    private Label labelCostoBase;
    @FXML
    private TextField textFieldCostoBase;
    @FXML
    private Label labelFechaEntrega;
    @FXML
    private DatePicker datePickerFechaEntrega;
    @FXML
    private Label labelEspecMueble;
    @FXML
    private VBox boxMesa;
    @FXML
    private Label labelCantidadPuestos;
    @FXML
    private TextField textFieldCantidadPuestos;
    @FXML
    private CheckBox checkBoxEsExtensible;
    @FXML
    private Label labelCantidadRepisas;
    @FXML
    private TextField textFieldCantidadRepisas;
    @FXML
    private Label labelAltura;
    @FXML
    private TextField textFieldAltura;
    @FXML
    private VBox boxEscritorio;
    @FXML
    private Label labelCantCajones;
    @FXML
    private TextField textFieldCantCajones;
    @FXML
    private CheckBox checkBoxPasacables;
    @FXML
    private Button buttonGuardarEncargo;

    @FXML
    public void abrirVentanaNuevoEncargo() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("EncargoView.fxml"));
            Parent root = loader.load();

            Stage ventana = new Stage();
            ventana.setTitle("Nuevo Encargo");
            ventana.setScene(new Scene(root));
            ventana.show();
        } catch (IOException e) {
            if (labelMensaje != null) {
                labelMensaje.setText("No se pudo abrir EncargoView.fxml: " + e.getMessage());
            }
        }
    }

    private Encargo encargoEnModificacion;

    public void cargarDatosFormulario(Encargo encargo) {
        if (encargo == null) {
            return;
        }
        this.encargoEnModificacion = encargo;
        textFieldCodigoEnc.setText(encargo.getCodigo());
        textFieldCodigoEnc.setDisable(true);
        comboBoxTipoMadera.setValue(encargo.getTipoMadera());
        textFieldCostoBase.setText(encargo.getCostoBaseMateriales() + "");
        datePickerFechaEntrega.setValue(encargo.getFechaEntregaComprometida());

        if (encargo.getCliente() != null) {
            textFieldRUT.setText(encargo.getCliente().getRut());
            textFieldNombre.setText(encargo.getCliente().getNombreCompleto());
            textFieldTelefono.setText(encargo.getCliente().getTelefono());
        }
        if (encargo instanceof Mesa) {
            Mesa mesa = (Mesa) encargo;
            comboBoxTipoMueble.setValue("Mesa");
            textFieldCantidadPuestos.setText(mesa.getCantidadPuestos() + "");
            checkBoxEsExtensible.setSelected(mesa.isEsExtensible());
        } else if (encargo instanceof Estante) {
            Estante estante = (Estante) encargo;
            comboBoxTipoMueble.setValue("Estante");
            textFieldCantidadRepisas.setText(estante.getCantidadRepisas() + "");
            textFieldAltura.setText(estante.getAlturaCm() + "");
        } else if (encargo instanceof Escritorio) {
            Escritorio escritorio = (Escritorio) encargo;
            comboBoxTipoMueble.setValue("Escritorio");
            textFieldCantCajones.setText(escritorio.getCantidadCajones() + "");
            checkBoxPasacables.setSelected(escritorio.isTienePasacables());
        }
    }

    @FXML
    public void abrirVentanaModificarEncargo() {
        Encargo seleccionado = TableViewEncargos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            if (labelMensaje != null) {
                labelMensaje.setText("Seleccione un encargo para modificar.");
            }
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("EncargoView.fxml"));
            Parent root = loader.load();

            EncargoController controladorFormulario = loader.getController();
            controladorFormulario.cargarDatosFormulario(seleccionado);
            Stage ventana = new Stage();
            ventana.setTitle("Modificar Encargo");
            ventana.setScene(new Scene(root));
            ventana.show();
        } catch (IOException e) {
            if (labelMensaje != null) {
                labelMensaje.setText("No se pudo abrir EncargoView.fxml: " + e.getMessage());
            }
        }
    }

    public void cargarTabla() throws SQLException {
        try{
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            tableColumnMueble.setCellValueFactory(new PropertyValueFactory<>("tipoMueble"));
            tableColumnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
            tableColumnMadera.setCellValueFactory(new PropertyValueFactory<>("tipoMadera"));
            tableColumnEntrega.setCellValueFactory(new PropertyValueFactory<>("fechaEntregaComprometida"));
            tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            tableColumnGarantia.setCellValueFactory(new PropertyValueFactory<>("mesesGarantia"));
            tableColumnPrecioTotal.setCellValueFactory(new PropertyValueFactory<>("precioTotal"));
            tableColumnEstado.setCellFactory(col -> new TableCell<Encargo, String>() {
                @Override
                protected void updateItem(String estado, boolean empty) {
                    super.updateItem(estado, empty);
                    if (empty || estado == null) {
                        setText(null);
                        setStyle("");
                    } else {
                        setText(estado);
                        setStyle("");
                        if (estado.equals("En corte")) {
                            setStyle("-fx-background-color: #ffe082; -fx-alignment: CENTER;");
                        } else if (estado.equals("En armado")) {
                            setStyle("-fx-background-color: #90caf9; -fx-alignment: CENTER;");
                        } else if (estado.equals("Terminado")) {
                            setStyle("-fx-background-color: #a5d6a7; -fx-alignment: CENTER;");
                        }
                    }
                }
            });
            ObservableList<Encargo> data = FXCollections.observableArrayList(new EncargoRepository().obtenerEncargos());
            TableViewEncargos.setItems(data);
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }
    }

    ArrayList<Encargo> encargos = new ArrayList<>();

    @FXML
    public void initialize() throws SQLException {
        if (TableViewEncargos != null) {
            cargarTabla();
        }
        if (comboBoxTipoMueble != null) {
            comboBoxTipoMueble.getItems().addAll("Mesa", "Estante", "Escritorio");
            comboBoxTipoMadera.getItems().addAll("Pino", "Roble", "Raulí", "Melamina");
            comboBoxTipoMueble.setOnAction(evento -> {
                String tipo = comboBoxTipoMueble.getValue();
                if (tipo != null) {
                    if (tipo.equals("Mesa")) {
                        labelCantidadPuestos.setDisable(false);
                        textFieldCantidadPuestos.setVisible(true);
                        checkBoxEsExtensible.setDisable(false);
                        labelCantidadRepisas.setDisable(true);
                        textFieldCantidadRepisas.setDisable(true);
                        labelAltura.setDisable(true);
                        textFieldAltura.setDisable(true);
                        labelCantCajones.setDisable(true);
                        textFieldCantCajones.setDisable(true);
                        checkBoxPasacables.setDisable(true);
                    } else if (tipo.equals("Estante")) {
                        labelCantidadRepisas.setDisable(false);
                        textFieldCantidadRepisas.setDisable(false);
                        labelAltura.setDisable(false);
                        textFieldAltura.setDisable(false);
                        labelCantidadPuestos.setDisable(true);
                        textFieldCantidadPuestos.setVisible(false);
                        checkBoxEsExtensible.setDisable(true);
                        labelCantCajones.setDisable(true);
                        textFieldCantCajones.setDisable(true);
                        checkBoxPasacables.setDisable(true);
                    } else {
                        labelCantCajones.setDisable(false);
                        textFieldCantCajones.setDisable(false);
                        checkBoxPasacables.setDisable(false);
                        labelCantidadPuestos.setDisable(true);
                        textFieldCantidadPuestos.setVisible(false);
                        checkBoxEsExtensible.setDisable(true);
                        labelCantidadRepisas.setDisable(true);
                        textFieldCantidadRepisas.setDisable(true);
                        labelAltura.setDisable(true);
                        textFieldAltura.setDisable(true);
                    }

                }
            });
        }
    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    public void limpiarBusqueda() throws SQLException {
        textFieldBuscar.clear();
        verTodos();
    }

    public void verTodos() throws SQLException {
        cargarTabla();
        labelMensaje.setText("Mostrando todos los encargos.");
    }

    @FXML
    public void agregarEncargo() throws SQLException {
        try {
            if (textFieldCodigoEnc.getText().isBlank() || comboBoxTipoMueble.getValue() == null || comboBoxTipoMadera.getValue() == null || textFieldCostoBase.getText().isBlank()) {
                labelMensaje.setText("Complete todos los campos obligatorios");
                return;
            }
            String codigo = textFieldCodigoEnc.getText().trim();
            String tipoMueble = comboBoxTipoMueble.getValue().toString();
            String tipoMadera = comboBoxTipoMadera.getValue().toString();
            double costoBase = Double.parseDouble(textFieldCostoBase.getText().trim());
            LocalDate fechaEntrega = datePickerFechaEntrega.getValue();
            String estado = "En corte";
            Cliente cliente = new Cliente(
                    textFieldRUT.getText().trim(),
                    textFieldNombre.getText().trim(),
                    textFieldTelefono.getText().trim()
            );
            Encargo encargo;
            if (tipoMueble.equals("Mesa")) {
                if (textFieldCantidadPuestos.getText().isBlank()) {
                    labelMensaje.setText("Ingrese la cantidad de puestos");
                    return;
                }
                int cantPuestos = Integer.parseInt(textFieldCantidadPuestos.getText().trim());
                boolean esExtensible = checkBoxEsExtensible.isSelected();
                encargo = new Mesa(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantPuestos, esExtensible);
            } else if (tipoMueble.equals("Estante")) {
                if (textFieldCantidadRepisas.getText().isBlank() || textFieldAltura.getText().isBlank()) {
                    labelMensaje.setText("Ingrese cantidad de repisas y altura");
                    return;
                }
                int cantRepisas = Integer.parseInt(textFieldCantidadRepisas.getText().trim());
                double altura = Double.parseDouble(textFieldAltura.getText().trim());
                encargo = new Estante(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantRepisas, altura);
            } else if (tipoMueble.equals("Escritorio")) {
                if (textFieldCantCajones.getText().isBlank()) {
                    labelMensaje.setText("Ingrese la cantidad de cajones");
                    return;
                }
                int cantCajones = Integer.parseInt(textFieldCantCajones.getText().trim());
                boolean tienePasacables = checkBoxPasacables.isSelected();
                encargo = new Escritorio(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantCajones, tienePasacables);
            } else {
                labelMensaje.setText("Tipo de mueble no válido");
                return;
            }
            boolean resp = new EncargoRepository().agregarEncargo(encargo);
            if(resp){
                mostrarMensaje("ENCARGO AGREGADO");
                cargarTabla();
            }else {
                mostrarMensaje("ENCARGO NO AGREGADO");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void eliminarEncargo() throws SQLException {
        try{
           Encargo seleccionado = TableViewEncargos.getSelectionModel().getSelectedItem();
           if(seleccionado == null){
               labelMensaje.setText("Seleccione un encargo para eliminar");
               return;
           }
           boolean resp = new EncargoRepository().eliminarEncargo(seleccionado.getCodigo());
           if(resp){
               mostrarMensaje("ENCARGO ELIMINADO");
               cargarTabla();
           }else{
               mostrarMensaje("ENCARGO NO ELIMINADO");
           }
        }catch (Exception ex){
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void modificarEncargo() {
        try {
            if (textFieldCodigoEnc.getText().trim().isEmpty() || comboBoxTipoMueble.getValue() == null || comboBoxTipoMadera.getValue() == null || textFieldCostoBase.getText().trim().isEmpty()) {
                labelMensaje.setText("Seleccione un encargo y complete los campos");
                return;
            }
            String codigo = textFieldCodigoEnc.getText().trim();
            String tipoMueble = comboBoxTipoMueble.getValue().toString();
            String tipoMadera = comboBoxTipoMadera.getValue().toString();
            double costoBase = Double.parseDouble(textFieldCostoBase.getText().trim());
            LocalDate fechaEntrega = datePickerFechaEntrega.getValue();
            String estado = "En corte";

            if (costoBase <= 0 || !Double.isFinite(costoBase)) {
                labelMensaje.setText("El costo base debe ser mayor a cero");
                return;
            }
            Cliente cliente = new Cliente(
                    textFieldRUT.getText().trim(),
                    textFieldNombre.getText().trim(),
                    textFieldTelefono.getText().trim()
            );
            Encargo encargo;
            if (tipoMueble.equals("Mesa")) {
                if (textFieldCantidadPuestos.getText().trim().isEmpty()) {
                    labelMensaje.setText("Ingrese la cantidad de puestos");
                    return;
                }
                int cantPuestos = Integer.parseInt(textFieldCantidadPuestos.getText().trim());
                boolean esExtensible = checkBoxEsExtensible.isSelected();
                encargo = new Mesa(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantPuestos, esExtensible);
            } else if (tipoMueble.equals("Estante")) {
                if (textFieldCantidadRepisas.getText().trim().isEmpty() || textFieldAltura.getText().trim().isEmpty()) {
                    labelMensaje.setText("Ingrese cantidad de repisas y altura");
                    return;
                }
                int cantRepisas = Integer.parseInt(textFieldCantidadRepisas.getText().trim());
                double altura = Double.parseDouble(textFieldAltura.getText().trim());
                encargo = new Estante(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantRepisas, altura);
            } else if (tipoMueble.equals("Escritorio")) {
                if (textFieldCantCajones.getText().trim().isEmpty()) {
                    labelMensaje.setText("Ingrese la cantidad de cajones");
                    return;
                }
                int cantCajones = Integer.parseInt(textFieldCantCajones.getText().trim());
                boolean tienePasacables = checkBoxPasacables.isSelected();
                encargo = new Escritorio(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantCajones, tienePasacables);
            } else {
                labelMensaje.setText("Tipo de mueble no válido");
                return;
            }
            boolean resp = new EncargoRepository().modificarEncargo(encargo);
            if (resp) {
                mostrarMensaje("ENCARGO MODIFICADO");
                cargarTabla();
            } else {
                mostrarMensaje("ENCARGO NO MODIFICADO");
            }
        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void buscarEncargo() {
        try {
            String codigo = textFieldBuscar.getText().trim();
            if (codigo.isEmpty()) {
                cargarTabla();
                labelMensaje.setText("Mostrando todos los encargos.");
                return;
            }
            Encargo encontrado = new EncargoRepository().buscarEncargoPorCodigo(codigo);
            ArrayList<Encargo> lista = new ArrayList<>();

            if (encontrado != null) {
                lista.add(encontrado);
                labelMensaje.setText("Encargo encontrado.");
            } else {
                labelMensaje.setText("No se encontró un encargo con ese código.");
            }
            ObservableList<Encargo> data = FXCollections.observableArrayList(lista);
            TableViewEncargos.setItems(data);
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML
    public void avanzarEstado() {
        try {
            Encargo seleccionado = TableViewEncargos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                labelMensaje.setText("Seleccione un encargo de la tabla.");
                return;
            }

            if (seleccionado.avanzarEstado()) {
                boolean actualizado = new EncargoRepository().actualizarEstado(
                        seleccionado.getCodigo(),
                        seleccionado.getEstado()
                );
                if (actualizado) {
                    cargarTabla();
                    labelMensaje.setText("Estado actualizado a: " + seleccionado.getEstado());
                } else {
                    labelMensaje.setText("No se pudo actualizar el estado en la base de datos.");
                }
            } else {
                labelMensaje.setText("El encargo ya está Terminado.");
            }
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

}
