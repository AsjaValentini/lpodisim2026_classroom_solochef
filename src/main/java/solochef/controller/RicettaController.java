package solochef.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Slider;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import solochef.domain.RicettaBase;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;
import solochef.view.ViewDispatcher;

import java.net.URL;
import java.util.ResourceBundle;

public class RicettaController implements Initializable,DataInitializable<RicettaBase> {

    @FXML
    private Button bottoneAggiungiRicetta;

    @FXML
    private Button bottoneCercaNome;

    @FXML
    private TableColumn<?, ?> colonnaApriRicetta;

    @FXML
    private TableColumn<?, ?> colonnaCalorieTotali;

    @FXML
    private TableColumn<?, ?> colonnaCategoria;

    @FXML
    private TableColumn<?, ?> colonnaDifficolta;

    @FXML
    private TableColumn<?, ?> colonnaEliminaRicetta;

    @FXML
    private TableColumn<?, ?> colonnaModificaRicetta;

    @FXML
    private TableColumn<?, ?> colonnaNome;

    @FXML
    private TableColumn<?, ?> colonnaTempoTotale;

    @FXML
    private TableColumn<?, ?> colonnaValutazione;

    @FXML
    private ComboBox<Allergene> comboBoxAllergene;

    @FXML
    private ComboBox<CategoriaPasto> comboBoxCategoria;

    @FXML
    private ComboBox<Difficolta> comboBoxDifficolta;

    @FXML
    private TableColumn<?, ?> colonnaAllergeni;

    @FXML
    private Slider sliderCalorie;

    @FXML
    private Slider sliderTempo;

    @FXML
    private TableView<?> tableViewRicette;

    @FXML
    private TextField textFieldNomeRicetta;

    private RicettaBase ricetta;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        comboBoxCategoria.getItems().setAll(CategoriaPasto.values());
        comboBoxDifficolta.getItems().setAll(Difficolta.values());
        comboBoxAllergene.getItems().setAll(Allergene.values());

    }

    @Override
    public void initializeData(RicettaBase ricettaBase) {
        DataInitializable.super.initializeData(ricettaBase);
    }


    @FXML
    private void aggiungiRicettaAction(){
        ViewDispatcher.getInstance().renderView("aggiuntaRicetta",ricetta );
    }
}
