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
import javafx.scene.control.Alert;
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

        dpFechaVisita.setValue(LocalDate.now());
    }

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
        LocalDate fecha = dpFechaVisita.getValue();
        String motivo = txtMotivo.getText() == null ? "" : txtMotivo.getText().trim();
        String textoImporte = txtImporte.getText() == null ? "" : txtImporte.getText().trim().replace(",", ".");

        double importe;
        try {
            importe = Double.parseDouble(textoImporte);
        } catch (NumberFormatException e) {
            mostrarAviso("Importe inválido", "Introduce un importe numérico válido.");
            return;
        }

        try {
            Visita nueva = visitaService.registrarVisita(mascotaActual.getId(), fecha, motivo, importe);

            // Actualizar última visita en el objeto en memoria y en pantalla
            if (mascotaActual.getUltima_visita() == null || nueva.getFecha().isAfter(mascotaActual.getUltima_visita())) {
                mascotaActual.setUltima_visita(nueva.getFecha());
                lblUltimaVisita.setText("Última visita: " + mascotaActual.getUltima_visita());
            }

            // Limpiar campos y refrescar tabla y totales
            txtMotivo.clear();
            txtImporte.clear();
            dpFechaVisita.setValue(LocalDate.now());
            cargarHistorial();

        } catch (IllegalArgumentException e) {
            mostrarAviso("Datos incorrectos", e.getMessage());
        }
    }

    private void mostrarAviso(String cabecera, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(cabecera);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    @FXML
    private void handleVolver(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}