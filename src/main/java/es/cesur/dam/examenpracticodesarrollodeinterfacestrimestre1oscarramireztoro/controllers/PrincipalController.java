package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.controllers;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.services.MascotaService;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class PrincipalController {

    @FXML private ImageView imgLogo;
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroEspecie;
    @FXML private Button btnBaja;

    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, Integer> colChip;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colEspecie;
    @FXML private TableColumn<Mascota, String> colPropietario;

    @FXML private Label lblResumenNombre;
    @FXML private Label lblResumenPropietario;
    @FXML private Label lblTotalMascotas;

    private final MascotaService mascotaService = new MascotaService();
    private ObservableList<Mascota> listaMascotas;
    private FilteredList<Mascota> listaFiltrada;

    @FXML
    public void initialize() {
        colChip.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        colNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));
        colEspecie.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEspecie()));
        colPropietario.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre_dueno()));

        // Activar/desactivar botón Baja según selección en la tabla
        tablaMascotas.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            btnBaja.setDisable(newSel == null);
        });

        cargarMascotas();
        configurarFiltros();
    }

    private void cargarMascotas() {
        listaMascotas = FXCollections.observableArrayList(mascotaService.listarTodas());
        listaFiltrada = new FilteredList<>(listaMascotas, p -> true);
        tablaMascotas.setItems(listaFiltrada);
        lblTotalMascotas.setText("Total mascotas: " + listaMascotas.size());
    }

    private void configurarFiltros() {
        Set<String> especies = listaMascotas.stream()
                .map(Mascota::getEspecie)
                .collect(Collectors.toSet());
        cmbFiltroEspecie.getItems().add("Todas");
        cmbFiltroEspecie.getItems().addAll(especies);
        cmbFiltroEspecie.setValue("Todas");

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cmbFiltroEspecie.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
    }

    private void aplicarFiltros() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().toLowerCase().trim();
        String especieSeleccionada = cmbFiltroEspecie.getValue();

        listaFiltrada.setPredicate(mascota -> {
            boolean coincideNombre = texto.isEmpty() ||
                    mascota.getNombre().toLowerCase().contains(texto);
            boolean coincideEspecie = especieSeleccionada == null ||
                    especieSeleccionada.equals("Todas") ||
                    mascota.getEspecie().equalsIgnoreCase(especieSeleccionada);

            return coincideNombre && coincideEspecie;
        });
    }

    @FXML
    private void handleBaja(ActionEvent event) {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) return;

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar baja");
        alerta.setHeaderText("Eliminar mascota: " + seleccionada.getNombre());
        alerta.setContentText("¿Estás seguro de que quieres dar de baja a esta mascota?");

        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            mascotaService.eliminarMascotaConHistorial(seleccionada.getId());
            listaMascotas.remove(seleccionada);
            lblTotalMascotas.setText("Total mascotas: " + listaMascotas.size());
        }
    }
}