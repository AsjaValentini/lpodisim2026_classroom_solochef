package solochef.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import solochef.domain.Ingrediente;
import solochef.domain.IngredienteRicetta;
import solochef.domain.RicettaBase;
import solochef.enumerazioni.CategoriaPasto;

import solochef.enumerazioni.Difficolta;
import solochef.enumerazioni.Regioni;
import solochef.enumerazioni.TipologiaRicetta;
import solochef.service.IngredienteService;
import solochef.service.RicettaService;
import solochef.service.SoloChefServiceFactory;
import solochef.util.MenuFiltroSingolo;
import solochef.util.TabellaUtil;

import java.net.URL;
import java.util.*;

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
    private ComboBox<Ingrediente> comboBoxSelezionaIngredienti;

    @FXML
    private TableColumn<IngredienteRicetta, String> nomeIngredienteRicetta;

    @FXML
    private TableColumn<IngredienteRicetta, String> quantitaIngredienteRicetta;

    @FXML
    private ScrollPane scrollPanePassaggi;

    @FXML
    private Spinner<Integer> spinnerDosi;

    @FXML
    private TableView<IngredienteRicetta> tableViewIngredientiRicetta;
    @FXML
    private TableColumn<IngredienteRicetta, Button> colonnaElimina;



    @FXML
    private TextField textFieldInserisciNome;

    @FXML
    private TextField textFieldQuantita;

    @FXML
    private TextField textFieldValutazione;

    @FXML
    private Label labelRicettaVeloce;
    @FXML
    private Label labelConfermaCategoria;

    @FXML
    private Label labelConfermaDifficolta;

    @FXML
    private Label labelErroreCategoria;

    @FXML
    private Label labelErroreDifficolta;
    @FXML
    private Label labelErroreNomeRicetta;
    @FXML
    private Label labelErroreRegione;
    @FXML
    private MenuButton menuButtonRegioni;
    @FXML
    private ComboBox<TipologiaRicetta> comboBoxTipologia;
    @FXML
    private Label labelConfermaRegione;
    private List<CategoriaPasto> categoriaSelezionata = new ArrayList<>();
    private List<Difficolta> difficolta = new ArrayList<>();
    private List<Regioni> regioneSelezionata= new ArrayList<>();
    private List<TipologiaRicetta> tipologia = new ArrayList<>();
    private ObservableList<IngredienteRicetta> ingredientiRicetta = FXCollections.observableArrayList();
    private List<CategoriaPasto> categoriaPasto;
    private TipologiaRicetta tipologiaSelezionata;
    private RicettaService ricettaService;
    private IngredienteService ingredienteService;



    @Override
    public void initialize(URL location, ResourceBundle resources) {
     //   System.out.println("Prima di configurare la ComboBox: " + ingredienteService.getIngredienti().size());
        ricettaService = SoloChefServiceFactory.getInstance().getRicettaService();
        ingredienteService = SoloChefServiceFactory.getInstance().getIngredienteService();


        MenuFiltroSingolo.popolaMenuSingolo(menuButtonCategoriaPasto,CategoriaPasto.values(),categoriaSelezionata,labelConfermaCategoria,labelErroreCategoria);
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonDifficolta, Difficolta.values(),difficolta,labelConfermaDifficolta,labelErroreDifficolta);
        comboBoxTipologia.getItems().setAll(TipologiaRicetta.values());

        menuButtonRegioni.setVisible(false);
        menuButtonRegioni.setManaged(false);

        labelRicettaVeloce.setVisible(false);
        labelRicettaVeloce.setManaged(false);

       configuraIngredienti();





    }

    private void configuraIngredienti() {
        // Tabella
        tableViewIngredientiRicetta.setItems(ingredientiRicetta);
        nomeIngredienteRicetta.setCellValueFactory(new PropertyValueFactory<>("nomeIngrediente"));
        quantitaIngredienteRicetta.setCellValueFactory(cella -> new SimpleStringProperty(cella.getValue().getQuantitaConUnita()));;
        TabellaUtil.configuraColonnaElimina(colonnaElimina, riga -> ingredientiRicetta.remove(riga));


        List<Ingrediente> ordinati = new ArrayList<>();
        
        ordinati.addAll(ingredienteService.getIngredienti());
        for (Ingrediente ingrediente : ordinati) {
            System.out.println(ingrediente.getNomeIngrediente());
        }
        Collections.sort(ordinati);
        comboBoxSelezionaIngredienti.getItems().setAll(ordinati);
        System.out.println("Ingredienti recuperati dopo combo box : " + ordinati.size());



    }


    @FXML
    void cambiaTipologia(ActionEvent event) {
        tipologiaSelezionata = comboBoxTipologia.getValue();

        resetRegione();
        MenuFiltroSingolo.mostra(menuButtonRegioni, tipologiaSelezionata == TipologiaRicetta.TRADIZIONALE);

        boolean veloce = tipologiaSelezionata == TipologiaRicetta.VELOCE;
        MenuFiltroSingolo.mostra(labelRicettaVeloce, veloce);
        if (veloce) {labelRicettaVeloce.setText("Il tempo totale deve essere minore" +"\n"+ "di 30 minuti");}}

    private void resetRegione() {
        regioneSelezionata.clear();
        menuButtonRegioni.setText("Regioni");
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonRegioni, Regioni.values(), regioneSelezionata, labelConfermaRegione, labelErroreRegione);
        MenuFiltroSingolo.mostra(labelConfermaRegione, false);
        MenuFiltroSingolo.mostra(labelErroreRegione, false);
    }
    @FXML
    void immettiIngrediente(ActionEvent event) {
        Ingrediente ingrediente = comboBoxSelezionaIngredienti.getValue();
        if(ingrediente==null){return ;}
        String testoQuantita = textFieldQuantita.getText().trim();

        if (testoQuantita.isEmpty()) {return;}
        double quantita = Double.parseDouble(testoQuantita.replace(",", "."));

        if ( quantita <= 0) {return;}
        IngredienteRicetta ingredienteRicetta = new IngredienteRicetta(quantita, ingrediente, null);

        ingredientiRicetta.add(ingredienteRicetta);

        comboBoxSelezionaIngredienti.setValue(null);
        textFieldQuantita.clear();
    }


    @FXML
    void salvaRicetta(ActionEvent event) {
        boolean validazione = true;
        String nomeRicetta = textFieldInserisciNome.getText().trim();

        // Nome
        if (nomeRicetta.isEmpty()) {
            mostraErrore(labelErroreNomeRicetta, "Il nome non puo' essere vuoto");
            validazione = false;
        } else if (ricettaService.esisteRicetta(nomeRicetta)) {
            mostraErrore(labelErroreNomeRicetta, "Il nome gia' esiste");
            validazione = false;
        } else {
            MenuFiltroSingolo.mostra(labelErroreNomeRicetta, false);
        }

        // Categoria pasto
        if (categoriaSelezionata.isEmpty()) {
            mostraErrore(labelErroreCategoria, "Devi selezionare una categoria pasto");
            MenuFiltroSingolo.mostra(labelConfermaCategoria, false);
            validazione = false;
        } else {
            MenuFiltroSingolo.mostra(labelErroreCategoria, false);
        }

        // Difficoltà
        if (difficolta.isEmpty()) {
            mostraErrore(labelErroreDifficolta, "Devi selezionare una difficolta'");
            MenuFiltroSingolo.mostra(labelConfermaDifficolta, false);
            validazione = false;
        } else {
            MenuFiltroSingolo.mostra(labelErroreDifficolta, false);
        }

        // Tipologia (obbligatoria) e regione (solo per TRADIZIONALE)
        if (tipologiaSelezionata == TipologiaRicetta.TRADIZIONALE) {
            if (regioneSelezionata.isEmpty()) {
                mostraErrore(labelErroreRegione, "Devi selezionare una regione");
                MenuFiltroSingolo.mostra(labelConfermaRegione, false);
                validazione = false;
            } else {
                MenuFiltroSingolo.mostra(labelErroreRegione, false);
            }
        }

        if (!validazione) {
            return;
        }

    }

    private void mostraErrore(Label label, String messaggio) {
        label.setText(messaggio);
        MenuFiltroSingolo.mostra(label, true);
    }



    @Override
    public void initializeData(RicettaBase ricettaBase) {
        DataInitializable.super.initializeData(ricettaBase);
    }
}
