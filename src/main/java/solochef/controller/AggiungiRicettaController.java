package solochef.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import solochef.domain.RicettaBase;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;

import java.net.URL;
import java.util.ResourceBundle;

public class AggiungiRicettaController implements Initializable,DataInitializable<RicettaBase> {

    @FXML
    private Button bottoneAggiungiPassaggio;

    @FXML
    private Button bottoneEliminaRicetta;

    @FXML
    private Button bottoneInserisciIngrediente;

    @FXML
    private Button bottoneSalvaRicetta;

    @FXML
    private ComboBox<CategoriaPasto> comboBoxScegliCategoria;

    @FXML
    private ComboBox<Difficolta> comboBoxScegliDifficolta;

    @FXML
    private MenuButton menuButtonSelezionaIngrediente;

    @FXML
    private TableColumn<?, ?> nomeIngredienteRicetta;

    @FXML
    private TableColumn<?, ?> quantitaIngredienteRicetta;

    @FXML
    private ScrollPane scrollPanePassaggi;

    @FXML
    private Spinner<?> spinnerDosi;

    @FXML
    private TableView<?> tableViewIngredientiRicetta;

    @FXML
    private TextField textFieldInserisciNome;

    @FXML
    private TextField textFieldQuantita;

    @FXML
    private TextField textFieldValutazione;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        comboBoxScegliCategoria.getItems().setAll(CategoriaPasto.values());
        comboBoxScegliDifficolta.getItems().setAll(Difficolta.values());
    }



    @Override
    public void initializeData(RicettaBase ricettaBase) {
        DataInitializable.super.initializeData(ricettaBase);
    }
}
