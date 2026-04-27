package pe.edu.upeu.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import pe.edu.upeu.model.Ciudadano;
import pe.edu.upeu.service.CiudadanoService;
import pe.edu.upeu.service.CiudadanoServiceImp;

public class CiudadanoController {
    @FXML
    Button btnGuardar, btnActualizar, btnLimpiar, btnEliminar;
    @FXML
    // Campos adaptados al Padrón de Ciudadanos
    TextField txtNombre, txtCurp, txtFechaNac, txtDomicilio, txtEstadoCivil, txtBuscar;
    @FXML
    TableView<Ciudadano> regCiudadanoTabla;

    // Columnas adaptadas
    private TableColumn<Ciudadano, String> colNombre, colCurp, colFechaNac, colDomicilio, colEstadoCivil;

    ObservableList<Ciudadano> ciudadanos;
    int index = -1;

    // Usando tu lógica de Service
    CiudadanoService cs = CiudadanoServiceImp.getInstance();

    @FXML
    public void initialize() {
        definirColumnas();
        listar();
        agregarEventoSeleccion();

        btnEliminar.setOnAction(e -> {
            if (index != -1) {
                cs.delete(index);
                listar();
                limiparForm();
            }
        });

        btnLimpiar.setOnAction(e -> {
            limiparForm();
        });

        // Agregué el evento para Guardar siguiendo tu lógica
        btnGuardar.setOnAction(e -> {
            Ciudadano c = new Ciudadano();
            c.setNombreCompleto(txtNombre.getText());
            c.setCurp(txtCurp.getText());
            c.setFechaNacimiento(txtFechaNac.getText());
            c.setDomicilio(txtDomicilio.getText());
            c.setEstadoCivil(txtEstadoCivil.getText());
            cs.save(c);
            listar();
            limiparForm();
        });
    }

    void limiparForm() {
        txtNombre.setText("");
        txtCurp.setText("");
        txtFechaNac.setText("");
        txtDomicilio.setText("");
        txtEstadoCivil.setText("");
        index = -1;
    }

    public void definirColumnas() {
        colNombre = new TableColumn<>("Nombre Completo");
        colCurp = new TableColumn<>("CURP");
        colFechaNac = new TableColumn<>("F. Nacimiento");
        colDomicilio = new TableColumn<>("Domicilio");
        colEstadoCivil = new TableColumn<>("Estado Civil");

        regCiudadanoTabla.getColumns().addAll(colNombre, colCurp, colFechaNac, colDomicilio, colEstadoCivil);
    }

    private void listar() {
        colNombre.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getNombreCompleto()));
        colCurp.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getCurp()));
        colFechaNac.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getFechaNacimiento()));
        colDomicilio.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getDomicilio()));
        colEstadoCivil.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getEstadoCivil()));

        // Respeté tu método finAll() del código original
        ciudadanos = FXCollections.observableArrayList(cs.finAll());
        regCiudadanoTabla.setItems(ciudadanos);
    }

    private void agregarEventoSeleccion() {
        regCiudadanoTabla.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        index = regCiudadanoTabla.getItems().indexOf(newValue);
                        txtNombre.setText(newValue.getNombreCompleto());
                        txtCurp.setText(newValue.getCurp());
                        txtFechaNac.setText(newValue.getFechaNacimiento());
                        txtDomicilio.setText(newValue.getDomicilio());
                        txtEstadoCivil.setText(newValue.getEstadoCivil());
                    }
                });
    }
}