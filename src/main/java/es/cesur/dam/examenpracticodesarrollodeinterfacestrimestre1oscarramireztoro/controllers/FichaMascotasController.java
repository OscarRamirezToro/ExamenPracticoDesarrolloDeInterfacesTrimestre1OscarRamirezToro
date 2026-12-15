package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.controllers;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Visita;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.services.VisitaService;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.time.LocalDate;

public class FichaMascotasController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblId;
    @FXML private Label lblNombre;
    @FXML private Label lblEspecie;
    @FXML private Label lblFechaNac;
    @FXML private Label lblDueno;
    @FXML private Label lblTelefono;
    @FXML private Label lblUltimaVisita;

    @FXML private DatePicker dpFechaVisita;
    @FXML private TextField txtMotivo;
    @FXML private TextField txtImporte;

    @FXML private TableView<Visita> tablaVisitas;
    @FXML private TableColumn<Visita, LocalDate> colFecha;
    @FXML private TableColumn<Visita, String> colMotivo;
    @FXML private TableColumn<Visita, Double> colImporte;

    @FXML private Label lblTotalVisitas;
    @FXML private Label lblTotalFacturadoMascota;

    private final VisitaService visitaService = new VisitaService();
    private Mascota mascotaActual;
    private ObservableList<Visita> listaVisitas;

    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getFecha()));
        colMotivo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMotivo()));
        colImporte.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getImporte()));
    }

    // Método llamado desde PrincipalController al abrir la ficha
    public void setMascota(Mascota mascota) {
        this.mascotaActual = mascota;
        cargarDatosMascota();
        cargarHistorial();
    }

    private void cargarDatosMascota() {
        lblId.setText("ID: " + mascotaActual.getId());
        lblNombre.setText("Nombre: " + mascotaActual.getNombre());
        lblEspecie.setText("Especie: " + mascotaActual.getEspecie());
        lblFechaNac.setText("Nacimiento: " + (mascotaActual.getFecha_nacimiento() != null ? mascotaActual.getFecha_nacimiento() : "-"));
        lblDueno.setText("Dueño: " + mascotaActual.getNombre_dueno());
        lblTelefono.setText("Teléfono: " + (mascotaActual.getTelefono_dueno() != null ? mascotaActual.getTelefono_dueno() : "-"));
        lblUltimaVisita.setText("Última visita: " + (mascotaActual.getUltima_visita() != null ? mascotaActual.getUltima_visita() : "Sin visitas"));
    }

    private void cargarHistorial() {
        listaVisitas = FXCollections.observableArrayList(visitaService.listarHistorialMascota(mascotaActual.getId()));
        tablaVisitas.setItems(listaVisitas);

        double totalFacturado = visitaService.calcularTotalFacturadoMascota(mascotaActual.getId());
        lblTotalVisitas.setText("Total visitas: " + listaVisitas.size());
        lblTotalFacturadoMascota.setText(String.format("Total facturado: %.2f €", totalFacturado));
    }

    @FXML
    private void handleRegistrarVisita(ActionEvent event) {
        // Siguiente paso
    }

    @FXML
    private void handleVolver(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}