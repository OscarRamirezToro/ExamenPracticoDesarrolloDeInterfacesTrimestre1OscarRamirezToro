package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.controller;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.service.MascotaService;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class PrincipalController {

    @FXML private ImageView imgLogo;
    @FXML private TextField txtBuscar;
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

    @FXML
    public void initialize() {
        colChip.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        colNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));
        colEspecie.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEspecie()));
        colPropietario.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre_dueno()));

        cargarMascotas();
    }

    private void cargarMascotas() {
        listaMascotas = FXCollections.observableArrayList(mascotaService.listarTodas());
        tablaMascotas.setItems(listaMascotas);
        lblTotalMascotas.setText("Total mascotas: " + listaMascotas.size());
    }

    @FXML
    private void handleBaja(ActionEvent event) {
        // Siguiente paso
    }
}