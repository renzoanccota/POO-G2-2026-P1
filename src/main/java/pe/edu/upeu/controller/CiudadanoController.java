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
    TextField txtCurp, txtNombre, txtFechaNac, txtDomicilio, txtEstadoCivil, txtBuscar;
    @FXML
    TableView<Ciudadano> regCiudadanoTabla;

    private TableColumn<Ciudadano, String> colCurp, colNombre, colFechaNac, colDomicilio, colEstadoCivil;

    ObservableList<Ciudadano> ciudadanos;
    String curp = "";

    CiudadanoService cs = CiudadanoServiceImp.getInstance();

    @FXML
    public void initialize() {
        definirColumnas();
        listar();
        agregarEventoSeleccion();
        desacActBotton(true);

        btnEliminar.setOnAction(e -> {
            if (!curp.equals("")) {
                cs.delete(curp);
                listar();
                limpiarForm();
                desacActBotton(true);
            }
        });

        btnLimpiar.setOnAction(e -> {
            limpiarForm();
        });

        btnGuardar.setOnAction(e -> {
            guardarCiudadano();
        });

        btnActualizar.setOnAction(e -> {
            if (!curp.equals("")) {
                guardarCiudadano();
                desacActBotton(true);
            }
        });
    }

    void desacActBotton(boolean valor) {
        btnActualizar.setDisable(valor);
        btnEliminar.setDisable(valor);
    }

    void guardarCiudadano() {
        Ciudadano c = new Ciudadano();
        c.setCurp(txtCurp.getText());
        c.setNombreCompleto(txtNombre.getText());
        c.setFechaNacimiento(txtFechaNac.getText());
        c.setDomicilio(txtDomicilio.getText());
        c.setEstadoCivil(txtEstadoCivil.getText());
        if (curp.equals("")) {
            cs.save(c);
            limpiarForm();
        } else {
            cs.update(c, curp);
            limpiarForm();
            curp = "";
        }
        listar();
    }

    void limpiarForm() {
        txtCurp.setText("");
        txtNombre.setText("");
        txtFechaNac.setText("");
        txtDomicilio.setText("");
        txtEstadoCivil.setText("");
        curp = "";
        regCiudadanoTabla.getSelectionModel().clearSelection();
        desacActBotton(true);
        btnGuardar.setDisable(false);
    }

    public void definirColumnas() {
        colCurp = new TableColumn<>("CURP");
        colNombre = new TableColumn<>("Nombre Completo");
        colFechaNac = new TableColumn<>("F. Nacimiento");
        colDomicilio = new TableColumn<>("Domicilio");
        colEstadoCivil = new TableColumn<>("Estado Civil");
        regCiudadanoTabla.getColumns().addAll(colCurp, colNombre, colFechaNac, colDomicilio, colEstadoCivil);
    }

    private void listar() {
        colCurp.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getCurp()));
        colNombre.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getNombreCompleto()));
        colFechaNac.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getFechaNacimiento()));
        colDomicilio.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getDomicilio()));
        colEstadoCivil.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getEstadoCivil()));
        ciudadanos = FXCollections.observableArrayList(cs.finAll());
        regCiudadanoTabla.setItems(ciudadanos);
    }

    private void agregarEventoSeleccion() {
        regCiudadanoTabla.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        curp = newValue.getCurp();
                        txtCurp.setText(newValue.getCurp());
                        txtNombre.setText(newValue.getNombreCompleto());
                        txtFechaNac.setText(newValue.getFechaNacimiento());
                        txtDomicilio.setText(newValue.getDomicilio());
                        txtEstadoCivil.setText(newValue.getEstadoCivil());
                        desacActBotton(false);
                        btnGuardar.setDisable(true);
                    }
                });
    }
}