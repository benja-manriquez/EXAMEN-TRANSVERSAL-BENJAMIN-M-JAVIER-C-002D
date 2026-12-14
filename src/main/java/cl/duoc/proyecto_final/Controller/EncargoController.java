package cl.duoc.proyecto_final.Controller;

import cl.duoc.proyecto_final.App;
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

    public void cargarTabla(){
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tableColumnMueble.setCellValueFactory(new PropertyValueFactory<>("mueble"));
        tableColumnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        tableColumnMadera.setCellValueFactory(new PropertyValueFactory<>("madera"));
        tableColumnEntrega.setCellValueFactory(new PropertyValueFactory<>("entrega"));
        tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tableColumnGarantia.setCellValueFactory(new PropertyValueFactory<>("garantia"));
        tableColumnPrecioTotal.setCellValueFactory(new PropertyValueFactory<>("precio"));

        ObservableList<Encargo> data = FXCollections.observableArrayList();
        TableViewEncargos.setItems(null);
    }

    ArrayList<Encargo> encargos = new ArrayList<>();

    @FXML
    public void initialize() {
        if (TableViewEncargos != null) {
            cargarTabla();
        }
        if (buttonAgregar != null) {
            buttonAgregar.setOnAction(evento -> {
                try {
                    FXMLLoader loader = new FXMLLoader(App.class.getResource("EncargoView.fxml"));
                    Parent root = loader.load();
                    Stage ventana = new Stage();
                    ventana.setTitle("Nuevo Encargo - Carpintería Los Pájaros Locos");
                    ventana.setScene(new Scene(root));
                    ventana.show();
                } catch (IOException e) {
                    if (labelMensaje != null) {
                        labelMensaje.setText("Error al abrir el formulario: " + e.getMessage());
                    }
                }
            });
        }
        if (buttonLimpiar != null) {
            buttonLimpiar.setOnAction(evento -> verTodos());
        }
        if (buttonAvanzarEstado != null) {
            buttonAvanzarEstado.setOnAction(evento -> avanzarEstado());
        }
        if (buttonModificar != null) {
            buttonModificar.setOnAction(evento -> modificarEncargo());
        }
        if (buttonEliminar != null) {
            buttonEliminar.setOnAction(evento -> eliminarEncargo());
        }
        if (buttonGuardarEncargo != null) {
            buttonGuardarEncargo.setOnAction(evento -> agregarEncargo());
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

    @FXML
    public void agregarEncargo() {
        try {
            String rut = textFieldRUT.getText();
            String nombre = textFieldNombre.getText();
            String telefono = textFieldTelefono.getText();

            Cliente cliente = new Cliente(rut, nombre, telefono);

            String codigo = textFieldCodigoEnc.getText();
            String tipoMueble = comboBoxTipoMueble.getValue();
            String tipoMadera = comboBoxTipoMadera.getValue();
            double costoBase = Double.parseDouble(textFieldCostoBase.getText().trim());
            LocalDate fechaEntrega = datePickerFechaEntrega.getValue();
            String estado = "En corte";

            Encargo nuevoEncargo = null;

            if ("Mesa".equals(tipoMueble)) {
                int cantPuestos = Integer.parseInt(textFieldCantidadPuestos.getText().trim());
                boolean esExtensible = checkBoxEsExtensible.isSelected();
                nuevoEncargo = new Mesa(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantPuestos, esExtensible);
            } else if ("Estante".equals(tipoMueble)) {
                int cantRepisas = Integer.parseInt(textFieldCantidadRepisas.getText().trim());
                double altura = Double.parseDouble(textFieldAltura.getText().trim());
                nuevoEncargo = new Estante(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantRepisas, altura);
            } else if ("Escritorio".equals(tipoMueble)) {
                int cantCajones = Integer.parseInt(textFieldCantCajones.getText().trim());
                boolean tienePasacables = checkBoxPasacables.isSelected();
                nuevoEncargo = new Escritorio(codigo, tipoMadera, costoBase, fechaEntrega, estado, cliente, cantCajones, tienePasacables);
            } else {
                labelError.setText("Debe seleccionar un tipo de mueble.");
                return;
            }
            encargos.add(nuevoEncargo);
            labelError.setText("");
            Stage stage = (Stage) buttonGuardarEncargo.getScene().getWindow();
            stage.close();
        } catch (NumberFormatException e) {
            labelError.setText("Ingrese valores numéricos válidos.");
        } catch (IllegalArgumentException e) {
            labelError.setText(e.getMessage());
        }
    }

    @FXML
    public void eliminarEncargo() {
        Encargo seleccionado = TableViewEncargos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            if (labelMensaje != null) {
                labelMensaje.setText("Selecciona un encargo de la tabla para eliminar.");
            }
            return;
        }

        encargos.remove(seleccionado);
        TableViewEncargos.refresh();

        if (labelMensaje != null) {
            labelMensaje.setText("Encargo eliminado: " + seleccionado.getCodigo());
        }
    }

    public void limpiarBusqueda() {
        textFieldBuscar.clear();
        verTodos();
    }

    public void verTodos() {
        limpiarBusqueda();
        cargarTabla();
        labelMensaje.setText("Mostrando todos los encargos.");
    }


    public void avanzarEstado() {
        Encargo seleccionado = TableViewEncargos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            labelMensaje.setText("Seleccione un encargo.");
            return;
        }
        if (seleccionado.avanzarEstado()) {
            cargarTabla();
            labelMensaje.setText("Estado actualizado a: " + seleccionado.getEstado());
        } else {
            labelMensaje.setText("El encargo ya está Terminado.");
        }
    }
    public void modificarEncargo() {
        Encargo encargoModificar = null;
        Encargo seleccionado = TableViewEncargos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            labelMensaje.setText("Seleccione un encargo para modificar.");
            return;
        }else {
            seleccionado = encargoModificar ;
            abrirVentanaNuevoEncargo();
        }

    }

}
