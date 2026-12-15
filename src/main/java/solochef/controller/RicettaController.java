package solochef.controller;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Slider;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Callback;
import solochef.domain.Ingrediente;
import solochef.domain.IngredienteRicetta;
import solochef.domain.RicettaBase;
import solochef.domain.RicettaSemplice;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;
import solochef.enumerazioni.TipologiaRicetta;
import solochef.exception.RicettaException;
import solochef.service.IngredienteService;
import solochef.service.RicettaService;
import solochef.service.SoloChefServiceFactory;
import solochef.view.ViewDispatcher;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import solochef.util.TabellaUtil;

public class RicettaController implements Initializable,DataInitializable<RicettaBase> {

    @FXML
    private Button bottoneAggiungiRicetta;

    @FXML
    private Button bottoneCercaNome;

    @FXML
    private TableColumn<?, ?> colonnaApriRicetta;

    @FXML
    private TableColumn<RicettaBase, Double> colonnaCalorieTotali;

    @FXML
    private TableColumn<RicettaBase, CategoriaPasto> colonnaCategoria;

    @FXML
    private TableColumn<RicettaBase, Difficolta> colonnaDifficolta;

    @FXML
    private TableColumn<RicettaBase, Button> colonnaEliminaRicetta;

    @FXML
    private TableColumn<RicettaBase, Button> colonnaModificaRicetta;

    @FXML
    private TableColumn<RicettaBase, String> colonnaNome;

    @FXML
    private TableColumn<RicettaBase, Integer> colonnaTempoTotale;

    @FXML
    private TableColumn<RicettaBase, String> colonnaValutazione;

    @FXML
    private ComboBox<Allergene> comboBoxAllergene;

    @FXML
    private ComboBox<CategoriaPasto> comboBoxCategoria;

    @FXML
    private ComboBox<Difficolta> comboBoxDifficolta;

    @FXML
    private TableColumn<RicettaBase, String> colonnaAllergeni;

    @FXML
    private Slider sliderCalorie;

    @FXML
    private Slider sliderTempo;

    @FXML
    private TableView<RicettaBase> tableViewRicette;

    @FXML
    private TextField textFieldNomeRicetta;

    private RicettaBase ricetta;
    private ObservableList<RicettaBase> listaRicette = FXCollections.observableArrayList();
    private RicettaService ricettaService;
    private ViewDispatcher dispatcher;

    public RicettaController() {
        dispatcher = ViewDispatcher.getInstance();
        SoloChefServiceFactory factory = SoloChefServiceFactory.getInstance();
        ricettaService = factory.getRicettaService();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        colonnaNome.setCellValueFactory(new PropertyValueFactory<>("titolo"));
        colonnaCategoria.setCellValueFactory(new PropertyValueFactory<>("categoriaPasto"));
        colonnaDifficolta.setCellValueFactory((new PropertyValueFactory<>("difficolta")));
        colonnaTempoTotale.setCellValueFactory(new PropertyValueFactory<>("tempoPreparazioneTotale"));
        colonnaValutazione.setCellValueFactory(new PropertyValueFactory<>("valutazione"));
        colonnaAllergeni.setCellValueFactory(cellData -> new SimpleStringProperty(recuperaAllergeni(cellData.getValue())));
        colonnaCalorieTotali.setCellValueFactory(cellData -> new SimpleObjectProperty<>(ricettaService.calcolaCalorieTotali(cellData.getValue())));


        tableViewRicette.setItems(listaRicette);
        TabellaUtil.configuraColonnaModifica(colonnaModificaRicetta, riga -> dispatcher.renderView("aggiuntaRicetta", riga));
        TabellaUtil.configuraColonnaElimina(colonnaEliminaRicetta, ricetta -> {
            try {
                ricettaService.rimuoviRicetta(ricetta.getId());
                listaRicette.remove(ricetta);
            } catch (RicettaException e) {
                e.printStackTrace();
            }
        });

        comboBoxCategoria.getItems().setAll(CategoriaPasto.values());
        comboBoxDifficolta.getItems().setAll(Difficolta.values());
        comboBoxAllergene.getItems().setAll(Allergene.values());




    }
    @FXML
    private void aggiungiRicettaAction() {
        RicettaSemplice nuovaRicetta = new RicettaSemplice();

        dispatcher.renderView("aggiuntaRicetta", nuovaRicetta);
    }
    private String recuperaAllergeni(RicettaBase ricetta) {

        System.out.println("RECUPERO ALLERGENI: " + ricetta.getTitolo());

        List<String> allergeni = new ArrayList<>();

        for (IngredienteRicetta ingredienteRicetta : ricetta.getIngredienti()) {

            Ingrediente ingrediente = ingredienteRicetta.getIngrediente();
            Allergene allergene = ingrediente.getAllergene();

            System.out.println("Allergene trovato: " + allergene);

            if (allergene != Allergene.NESSUN_ALLERGENE) {
                String nomeAllergene = allergene.name();

                if (!allergeni.contains(nomeAllergene)) {
                    allergeni.add(nomeAllergene);
                }
            }
        }

        return allergeni.isEmpty() ? "Nessuno" : allergeni.toString();
    }
    @Override
    public void initializeData(RicettaBase ricettaBase) {
        listaRicette.setAll(ricettaService.getRicette());
    }



}
