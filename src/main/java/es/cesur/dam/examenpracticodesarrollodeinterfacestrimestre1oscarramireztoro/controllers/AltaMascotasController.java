package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.controllers;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.services.MascotaService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.time.LocalDate;

public class AltaMascotasController {

    @FXML private ImageView imgLogo;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbEspecie;
    @FXML private DatePicker dpFechaNacimiento;
    @FXML private TextField txtDueno;
    @FXML private TextField txtTelefono;

    private final MascotaService mascotaService = new MascotaService();

    @FXML
    public void initialize() {
        cmbEspecie.getItems().addAll("Perro", "Gato", "Ave", "Conejo", "Reptil", "Otro");

        // Restringir teléfono para que solo admita números
        txtTelefono.setTextFormatter(new TextFormatter<>(change -> {
            String nuevoTexto = change.getControlNewText();
            return nuevoTexto.matches("\\d*") ? change : null;
        }));
    }

    @FXML
    private void handleGuardar(ActionEvent event) {
        String nombre = txtNombre.getText() == null ? "" : txtNombre.getText().trim();
        String especie = cmbEspecie.getEditor().getText() == null ? "" : cmbEspecie.getEditor().getText().trim();
        LocalDate fechaNacimiento = dpFechaNacimiento.getValue();
        String dueno = txtDueno.getText() == null ? "" : txtDueno.getText().trim();
        String telefono = txtTelefono.getText() == null ? "" : txtTelefono.getText().trim();

        try {
            mascotaService.registrarMascota(nombre, especie, fechaNacimiento, dueno, telefono);
            cerrarVentana(event);
        } catch (IllegalArgumentException e) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos obligatorios");
            alerta.setHeaderText("Datos incompletos");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    @FXML
    private void handleCancelar(ActionEvent event) {
        cerrarVentana(event);
    }

    private void cerrarVentana(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}