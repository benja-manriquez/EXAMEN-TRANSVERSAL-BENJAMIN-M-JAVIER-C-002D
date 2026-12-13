package cl.duoc.proyecto_final.Controller;

import cl.duoc.proyecto_final.model.Cliente;
import cl.duoc.proyecto_final.model.Encargo;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.util.Date;

public class EncargoController {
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
    private Label labelEstadoInicial;
    @FXML
    private ComboBox<String> comboBoxEstadoInicial;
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


}
