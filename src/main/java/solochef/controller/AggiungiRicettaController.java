package solochef.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import solochef.domain.Ingrediente;
import solochef.domain.IngredienteRicetta;
import solochef.domain.RicettaBase;
import solochef.enumerazioni.CategoriaPasto;

import solochef.enumerazioni.Difficolta;
import solochef.enumerazioni.Regioni;
import solochef.enumerazioni.TipologiaRicetta;
import solochef.service.RicettaService;
import solochef.util.MenuFiltroSingolo;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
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
    private MenuButton menuButtonCategoriaPasto;


    @FXML
    private MenuButton menuButtonDifficolta;

    @FXML
    private MenuButton menuButtonSelezionaIngrediente;

    @FXML
    private TableColumn<Ingrediente, String> nomeIngredienteRicetta;

    @FXML
    private TableColumn<IngredienteRicetta, String> quantitaIngredienteRicetta;

    @FXML
    private ScrollPane scrollPanePassaggi;

    @FXML
    private Spinner<Integer> spinnerDosi;

    @FXML
    private TableView<?> tableViewIngredientiRicetta;

    @FXML
    private TextField textFieldInserisciNome;

    @FXML
    private TextField textFieldQuantita;

    @FXML
    private TextField textFieldValutazione;

    @FXML
    private Label labelRicettaVeloce;
    @FXML
    private Label labelCategoria;
    @FXML
    private Label labelDifficolta;
    @FXML
    private Label labelErroreNomeRicetta;
    @FXML
    private MenuButton menuButtonRegioni;
    @FXML
    private ComboBox<TipologiaRicetta> comboBoxTipologia;
    @FXML
    private Label labelRegione;
    private List<CategoriaPasto> categoriaSelezionata = new ArrayList<>();
    private List<Difficolta> difficolta = new ArrayList<>();
    private List<Regioni> regioneSelezionata= new ArrayList<>();
    private List<TipologiaRicetta> tipologia = new ArrayList<>();
    private List<CategoriaPasto> categoriaPasto;
    private TipologiaRicetta tipologiaSelezionata;
    private RicettaService ricettaService;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonCategoriaPasto,CategoriaPasto.values(),categoriaSelezionata,labelCategoria,labelCategoria);
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonDifficolta, Difficolta.values(),difficolta,labelDifficolta,labelDifficolta);
        comboBoxTipologia.getItems().setAll(TipologiaRicetta.values());

        menuButtonRegioni.setVisible(false);
        menuButtonRegioni.setManaged(false);

        labelRicettaVeloce.setVisible(false);
        labelRicettaVeloce.setManaged(false);


    }


    @FXML
    void cambiaTipologia(ActionEvent event) {

        tipologiaSelezionata=comboBoxTipologia.getValue();
        if(tipologiaSelezionata==TipologiaRicetta.TRADIZIONALE){
            menuButtonRegioni.setVisible(true);
            menuButtonRegioni.setManaged(true);
            labelRicettaVeloce.setVisible(false);
            MenuFiltroSingolo.popolaMenuSingolo(menuButtonRegioni,Regioni.values(),regioneSelezionata,labelRegione,labelRegione);
        }else if(tipologiaSelezionata==TipologiaRicetta.VELOCE){
            menuButtonRegioni.setVisible(false);
            labelRicettaVeloce.setManaged(true);
            labelRicettaVeloce.setVisible(true);
            labelRicettaVeloce.setText("Il tempo totale deve essere minore di 30 minuti");
        } else if(tipologiaSelezionata==TipologiaRicetta.BASE){
            menuButtonRegioni.setVisible(false);
            menuButtonRegioni.setManaged(false);
            labelRicettaVeloce.setVisible(false);
            labelRicettaVeloce.setManaged(false);

        }


    }


    @FXML
    void selezionaIngrediente(ActionEvent event) {

    }

    @FXML
    void salvaRicetta(ActionEvent event) {
        boolean validazione = true;
        String nomeRicetta = textFieldInserisciNome.getText().trim();

        if (nomeRicetta.isEmpty()) {
            labelErroreNomeRicetta.setManaged(true);
            labelErroreNomeRicetta.setVisible(true);
            labelErroreNomeRicetta.setText("Il nome non puo' essere vuoto");
        //    validazione = false;
        } else {
            labelErroreNomeRicetta.setManaged(false);
            labelErroreNomeRicetta.setVisible(false);
        }
        if (ricettaService.esisteRicetta(nomeRicetta)) {
            labelErroreNomeRicetta.setManaged(true);
            labelErroreNomeRicetta.setVisible(true);
            labelErroreNomeRicetta.setText("Il nome gia' esiste");
          //  validazione = false;
        } else {
            labelErroreNomeRicetta.setManaged(false);
            labelErroreNomeRicetta.setVisible(false);

        }

        if(categoriaSelezionata==null){
            labelCategoria.setVisible(true);
            labelCategoria.setManaged(true);
            labelCategoria.setText("Devi selezionare una categoria pasto");
         //   validazione=false;
        }else{
            labelCategoria.setVisible(false);
            labelCategoria.setManaged(false);

        }

        if(difficolta==null){
            labelDifficolta.setVisible(true);
            labelDifficolta.setManaged(true);
            labelDifficolta.setText("Devi selezionare una difficolta'");
       //     validazione=false;
        }else{
            labelDifficolta.setVisible(false);
            labelDifficolta.setManaged(false);

        }
        if(tipologiaSelezionata==TipologiaRicetta.TRADIZIONALE){
            if(menuButtonRegioni==null){
                labelRegione.setManaged(true);
                labelRegione.setVisible(true);
                labelRegione.setText("Devi selezionare una regione");
               // validazione=false;
            }else{
                labelRegione.setManaged(false);
                labelRegione.setVisible(false);
                labelRegione.setText(" Regione selezionata"+" "+ regioneSelezionata);
            }
        }
    }


    @Override
    public void initializeData(RicettaBase ricettaBase) {
        DataInitializable.super.initializeData(ricettaBase);
    }
}
