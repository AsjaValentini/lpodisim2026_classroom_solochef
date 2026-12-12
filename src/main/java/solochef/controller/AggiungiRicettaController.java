package solochef.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Orientation;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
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
    private Button bottoneSalvaRicetta;
    @FXML
    private Button bottoneInserisciIngrediente;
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
    private TableColumn<IngredienteRicetta, Button> colonnaModifica;
    @FXML
    private TextField textFieldInserisciNome;
    @FXML
    private TextField textFieldQuantita;
    @FXML
    private Spinner<Integer> spinnerValutazione;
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
    private Label labelErroreIngrediente;
    @FXML
    private Label labelErroreQuantita;
    @FXML
    private MenuButton menuButtonRegioni;
    @FXML
    private ComboBox<TipologiaRicetta> comboBoxTipologia;
    @FXML
    private Label labelConfermaRegione;
    @FXML
    private VBox vboxContenitore;
    private List<CategoriaPasto> categoriaSelezionata = new ArrayList<>();
    private List<Difficolta> difficolta = new ArrayList<>();
    private List<Regioni> regioneSelezionata= new ArrayList<>();
    private List<TipologiaRicetta> tipologia = new ArrayList<>();
    private static ObservableList<IngredienteRicetta> ingredientiRicetta = FXCollections.observableArrayList();
    private List<CategoriaPasto> categoriaPasto;
    private TipologiaRicetta tipologiaSelezionata;
    private RicettaService ricettaService;
    private IngredienteService ingredienteService;
    private Ingrediente ingrediente;
    private IngredienteRicetta ingredienteDaModificare;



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
       SpinnerValueFactory<Integer> quantitaDose = new SpinnerValueFactory.IntegerSpinnerValueFactory(1,20);
       spinnerDosi.setValueFactory(quantitaDose);
       SpinnerValueFactory<Integer> valutazione = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,10);
       spinnerValutazione.setValueFactory(valutazione);
       scrollPanePassaggi.setStyle("-fx-background-color: white");
       vboxContenitore.setStyle("-fx-background-color: white");





    }

    private void configuraIngredienti() {
        // Tabella
        tableViewIngredientiRicetta.setItems(ingredientiRicetta);
        nomeIngredienteRicetta.setCellValueFactory(cella -> new SimpleStringProperty(cella.getValue().getIngrediente().getNomeIngrediente()));
        quantitaIngredienteRicetta.setCellValueFactory(cella -> new SimpleStringProperty(cella.getValue().getQuantitaConUnita()));;
        TabellaUtil.configuraColonnaElimina(colonnaElimina, riga -> ingredientiRicetta.remove(riga));
        TabellaUtil.configuraColonnaModifica(colonnaModifica,riga->modificaIngrediente(riga));


        List<Ingrediente> ordinati = new ArrayList<>();
        
        ordinati.addAll(ingredienteService.getIngredienti());
        for (Ingrediente ingrediente : ordinati) {System.out.println(ingrediente.getNomeIngrediente());}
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

        boolean validazione =true;
        Ingrediente ingrediente = comboBoxSelezionaIngredienti.getValue();

        if (ingrediente == null) {
            MenuFiltroSingolo.mostra(labelErroreIngrediente,true);
            labelErroreIngrediente.setText("Il nome non puo' essere vuoto");
            validazione=false;}

        String testoQuantita = textFieldQuantita.getText().trim();

        if (testoQuantita.isEmpty()) {
            MenuFiltroSingolo.mostra(labelErroreQuantita,true);
            labelErroreQuantita.setText("La quantita' non puo' essere vuota");
             validazione=false;}

        double quantita = Double.parseDouble(testoQuantita.replace(",", "."));

        if (quantita <= 0) {
            MenuFiltroSingolo.mostra(labelErroreQuantita,true);
            labelErroreQuantita.setText("La quantita' non puo' essere negativa");
             validazione=false;}

        if (ingredienteDaModificare != null) {
            ingredienteDaModificare.setIngrediente(ingrediente);
            ingredienteDaModificare.setQuantita(quantita);
            ingredienteDaModificare = null;
            bottoneInserisciIngrediente.setText("Inserisci ingrediente");
        } else {

            IngredienteRicetta nuovoIngrediente = new IngredienteRicetta(quantita, ingrediente, null);
            ingredientiRicetta.add(nuovoIngrediente);
        }


        comboBoxSelezionaIngredienti.setValue(null);
        textFieldQuantita.clear();

        tableViewIngredientiRicetta.refresh();
    }


    public void modificaIngrediente(IngredienteRicetta riga) {


        ingredienteDaModificare = riga;


        comboBoxSelezionaIngredienti.setValue(riga.getIngrediente());

        textFieldQuantita.setText(String.valueOf(riga.getQuantita()));


        bottoneInserisciIngrediente.setText("Aggiorna ingrediente");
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

        // Tipologia tradizionale
        if (tipologiaSelezionata == TipologiaRicetta.TRADIZIONALE) {
            if (regioneSelezionata.isEmpty()) {
                mostraErrore(labelErroreRegione, "Devi selezionare una regione");
                MenuFiltroSingolo.mostra(labelConfermaRegione, false);
                validazione = false;
            } else {
                MenuFiltroSingolo.mostra(labelErroreRegione, false);
                MenuFiltroSingolo.mostra(labelConfermaRegione,true);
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


    int passaggi=0;
    @FXML
    void aggiungiPassaggio(ActionEvent event){
        Label label = new Label();
        label.setText("Passaggio"+ " "+ passaggi);
        label.getStyleClass().add("label-secondaria");

        TextField nomePassaggio = new TextField();
        nomePassaggio.setPromptText("Scrivi il nome del passaggio");


        TextArea procedimento = new TextArea();
        procedimento.setWrapText(true);
        procedimento.setPromptText("Scrivi il procedimento");
        Button bottoneElimina = new Button();
        bottoneElimina.setText("Elimina");
        bottoneElimina.getStyleClass().add("bottone-secondario");


        TextField minutiPerPassaggio = new TextField();
        minutiPerPassaggio.setPromptText("Scrivi i minuti per eseguire questo passaggio");
        vboxContenitore.getChildren().addAll(label,nomePassaggio,procedimento,minutiPerPassaggio,bottoneElimina);
        vboxContenitore.setSpacing(10);
        passaggi++;

    }



    @Override
    public void initializeData(RicettaBase ricettaBase) {
        DataInitializable.super.initializeData(ricettaBase);
    }
}
