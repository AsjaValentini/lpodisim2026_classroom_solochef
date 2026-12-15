package solochef.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import solochef.domain.*;
import solochef.enumerazioni.*;
import solochef.exception.RicettaException;
import solochef.service.IngredienteService;
import solochef.service.RicettaService;
import solochef.service.SoloChefServiceFactory;
import solochef.util.MenuFiltroSingolo;
import solochef.util.TabellaUtil;
import solochef.view.ViewDispatcher;

import java.net.StandardSocketOptions;
import java.net.URL;
import java.util.*;

public class AggiungiRicettaController implements Initializable, DataInitializable<RicettaBase> {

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
    private Label labelErroreProcedimento;
    @FXML
    private VBox vboxContenitore;
    private List<CategoriaPasto> categoriaSelezionata = new ArrayList<>();
    private List<Difficolta> difficolta = new ArrayList<>();
    private List<Regioni> regioneSelezionata = new ArrayList<>();
    private List<TipologiaRicetta> tipologia = new ArrayList<>();
    private static ObservableList<IngredienteRicetta> ingredientiRicetta = FXCollections.observableArrayList();
    private List<CategoriaPasto> categoriaPasto;
    private TipologiaRicetta tipologiaSelezionata;
    private RicettaService ricettaService;
    private IngredienteService ingredienteService;
    private Ingrediente ingrediente;
    private IngredienteRicetta ingredienteDaModificare;
    private List<PassoDiPreparazione> passi = new ArrayList<>();
    RicettaBase ricetta;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        //   System.out.println("Prima di configurare la ComboBox: " + ingredienteService.getIngredienti().size());
        ricettaService = SoloChefServiceFactory.getInstance().getRicettaService();
        ingredienteService = SoloChefServiceFactory.getInstance().getIngredienteService();

        MenuFiltroSingolo.popolaMenuSingolo(menuButtonCategoriaPasto, CategoriaPasto.values(), categoriaSelezionata, labelConfermaCategoria, labelErroreCategoria);
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonDifficolta, Difficolta.values(), difficolta, labelConfermaDifficolta, labelErroreDifficolta);
        comboBoxTipologia.getItems().setAll(TipologiaRicetta.values());

        menuButtonRegioni.setVisible(false);
        menuButtonRegioni.setManaged(false);

        labelRicettaVeloce.setVisible(false);
        labelRicettaVeloce.setManaged(false);

        configuraIngredienti();
        SpinnerValueFactory<Integer> quantitaDose = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 20);
        spinnerDosi.setValueFactory(quantitaDose);
        SpinnerValueFactory<Integer> valutazione = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10);
        spinnerValutazione.setValueFactory(valutazione);
        scrollPanePassaggi.setStyle("-fx-background-color: white");
        vboxContenitore.setStyle("-fx-background-color: white");


    }

    private void configuraIngredienti() {
        // Tabella
        tableViewIngredientiRicetta.setItems(ingredientiRicetta);
        nomeIngredienteRicetta.setCellValueFactory(cella -> new SimpleStringProperty(cella.getValue().getIngrediente().getNomeIngrediente()));
        quantitaIngredienteRicetta.setCellValueFactory(cella -> new SimpleStringProperty(cella.getValue().getQuantitaConUnita()));
        TabellaUtil.configuraColonnaElimina(colonnaElimina, riga -> ingredientiRicetta.remove(riga));
        TabellaUtil.configuraColonnaModifica(colonnaModifica, riga -> modificaIngrediente(riga));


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
        if (veloce) {
            labelRicettaVeloce.setText("Il tempo totale deve essere minore" + "\n" + "di 30 minuti");
        }
    }

    private void resetRegione() {
        regioneSelezionata.clear();
        menuButtonRegioni.setText("Regioni");
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonRegioni, Regioni.values(), regioneSelezionata, labelConfermaRegione, labelErroreRegione);
        MenuFiltroSingolo.mostra(labelConfermaRegione, false);
        MenuFiltroSingolo.mostra(labelErroreRegione, false);
    }

    @FXML
    void immettiIngrediente(ActionEvent event) {


        boolean validazione = true;
        boolean nomeDuplicato = false;
        Ingrediente ingrediente = comboBoxSelezionaIngredienti.getValue();
        String testoQuantita = textFieldQuantita.getText().trim();


        if (ingrediente == null) {
            MenuFiltroSingolo.mostra(labelErroreIngrediente, true);
            labelErroreIngrediente.setText("Il nome non puo' essere vuoto");
            validazione = false;
        }

        for (IngredienteRicetta i : ingredientiRicetta) {
            if (i.getIngrediente().equals(ingrediente) && i != ingredienteDaModificare) {
                nomeDuplicato = true;
                MenuFiltroSingolo.mostra(labelErroreIngrediente, true);
                labelErroreIngrediente.setText("Ingrediente già presente nella ricetta");
                validazione = false;
            }
        }


        if (testoQuantita.isEmpty() || testoQuantita == null) {
            MenuFiltroSingolo.mostra(labelErroreQuantita, true);
            labelErroreQuantita.setText("La quantita' non puo' essere vuota");
            validazione = false;
        }

        double quantita = Double.parseDouble(testoQuantita.replace(",", "."));

        if (quantita <= 0) {
            MenuFiltroSingolo.mostra(labelErroreQuantita, true);
            labelErroreQuantita.setText("La quantita' non puo' essere negativa");
            validazione = false;
        }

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
    void salvaRicetta(ActionEvent event) throws RicettaException {


        boolean validazione = true;
        int numeroPorzioni = spinnerDosi.getValue();
        int valutazione = spinnerValutazione.getValue();
        String nomeRicetta = textFieldInserisciNome.getText().trim();
        CategoriaPasto categoria = categoriaSelezionata.get(0);
        Difficolta difficoltaSelezionata = difficolta.get(0);

        // Nome
        if (nomeRicetta.isEmpty()) {
            mostraErrore(labelErroreNomeRicetta, "Il nome non puo' essere vuoto");
            validazione = false;
            System.out.println("riga 262");
        } else if (ricettaService.esisteRicetta(nomeRicetta)) {
            mostraErrore(labelErroreNomeRicetta, "Il nome gia' esiste");
            System.out.println("riga 265");
            validazione = false;
        } else {
            MenuFiltroSingolo.mostra(labelErroreNomeRicetta, false);
        }

        // Categoria pasto
        if (categoriaSelezionata.isEmpty()) {
            mostraErrore(labelErroreCategoria, "Devi selezionare una categoria pasto");
            MenuFiltroSingolo.mostra(labelConfermaCategoria, false);
            System.out.println("riga 275");
            validazione = false;
        } else {
            MenuFiltroSingolo.mostra(labelErroreCategoria, false);
        }

        // Difficoltà
        if (difficolta.isEmpty()) {
            mostraErrore(labelErroreDifficolta, "Devi selezionare una difficolta'");
            MenuFiltroSingolo.mostra(labelConfermaDifficolta, false);
            System.out.println("riga 285");
            validazione = false;
        } else {
            MenuFiltroSingolo.mostra(labelErroreDifficolta, false);
        }

        // Tipologia tradizionale
        if (tipologiaSelezionata == TipologiaRicetta.TRADIZIONALE) {
            if (regioneSelezionata.isEmpty()) {
                mostraErrore(labelErroreRegione, "Devi selezionare una regione");
                MenuFiltroSingolo.mostra(labelConfermaRegione, false);
                System.out.println("riga 296");
                validazione = false;
            } else {
                MenuFiltroSingolo.mostra(labelErroreRegione, false);
                MenuFiltroSingolo.mostra(labelConfermaRegione, true);
            }
        }
        if (vboxContenitore.getChildren().isEmpty()) {
            System.out.println("riga 304");
            validazione = false;
        }


        int tempoDiPreparazioneTotale = 0;
        for (int i = 1; i < vboxContenitore.getChildren().size(); i += 5) {
            TextField nomePassaggio = (TextField) vboxContenitore.getChildren().get(i);
            TextArea procedimento = (TextArea) vboxContenitore.getChildren().get(i + 1);
            TextField minuti = (TextField) vboxContenitore.getChildren().get(i + 2);
            if (nomePassaggio.getText().isEmpty()) {
                MenuFiltroSingolo.mostra(labelErroreProcedimento, true);
                labelErroreProcedimento.setText("Il nome non puo' essere vuoto");
                System.out.println("riga 317");
                validazione = false;
            }
            if (procedimento.getText().isEmpty()) {
                MenuFiltroSingolo.mostra(labelErroreProcedimento, true);
                labelErroreProcedimento.setText("Il procedimento non puo' essere vuoto");
                System.out.println("riga 323");
                validazione = false;
            }

            if (minuti.getText().isEmpty()) {
                MenuFiltroSingolo.mostra(labelErroreProcedimento, true);
                labelErroreProcedimento.setText("I minuti non possono essere vuoti");
                System.out.println("riga 330");
                validazione = false;
            }

            String testoMinuti = minuti.getText().trim();
            int valoreMinuti = Integer.parseInt(testoMinuti);
            if (valoreMinuti < 0) {
                MenuFiltroSingolo.mostra(labelErroreProcedimento, true);
                labelErroreProcedimento.setText(("I minuti non possono essere negativi"));
                System.out.println("riga 339");
                validazione = false;
            } else {
                tempoDiPreparazioneTotale += valoreMinuti;
                if (tipologiaSelezionata == TipologiaRicetta.VELOCE && tempoDiPreparazioneTotale > 30){
                    labelRicettaVeloce.setVisible(true);
                labelRicettaVeloce.setText("Hai scelto tipologia veloce +\n+ quindi il tempo deve essere +\n+ minore di 30 minuti");
                System.out.println("riga 346");
                validazione = false;}
            }




            int numeroOrdine = passi.size() + 1;
            String nome = nomePassaggio.getText().trim();
            String descrizione = procedimento.getText().trim();
            int minutiValore = Integer.parseInt(minuti.getText().trim());


            PassoDiPreparazione passo = new PassoDiPreparazione(numeroOrdine, nome, descrizione, minutiValore);

            passi.add(passo);
        }


        if (!validazione) {
            System.out.println("riga 364");
            return;
        }

        // Recupero dei valori selezionati
        categoria = categoriaSelezionata.get(0);
        difficoltaSelezionata = difficolta.get(0);

        // Creazione della lista dei passaggi
        // (usa la lista passi che hai riempito nel ciclo)
        if (tipologiaSelezionata == TipologiaRicetta.TRADIZIONALE) {

            RicettaTradizionale tradizionale = new RicettaTradizionale(
                    nomeRicetta,
                    ingredientiRicetta,
                    tempoDiPreparazioneTotale,
                    numeroPorzioni,
                    valutazione,
                    categoria,
                    difficoltaSelezionata,
                    passi,
                    tipologiaSelezionata,
                    regioneSelezionata.get(0).name()
            );

            ricetta = tradizionale;

        } else if (tipologiaSelezionata == TipologiaRicetta.VELOCE) {

            ricetta = new RicettaVeloce(
                    nomeRicetta,
                    ingredientiRicetta,
                    tempoDiPreparazioneTotale,
                    numeroPorzioni,
                    valutazione,
                    categoria,
                    difficoltaSelezionata,
                    passi,
                    tipologiaSelezionata
            );

        } else {

            ricetta = new RicettaSemplice(
                    nomeRicetta,
                    ingredientiRicetta,
                    tempoDiPreparazioneTotale,
                    numeroPorzioni,
                    valutazione,
                    categoria,
                    difficoltaSelezionata,
                    passi,
                    tipologiaSelezionata
            );
        }

        // Collegamento degli ingredienti alla ricetta
        for (IngredienteRicetta ingredienteRicetta : ingredientiRicetta) {
            ingredienteRicetta.setRicetta(ricetta);
        }

        // Salvataggio
        System.out.println("Ingredienti della ricetta: " + ricetta.getIngredienti().size());

        for (IngredienteRicetta ir : ricetta.getIngredienti()) {
            System.out.println(
                    ir.getIngrediente().getNomeIngrediente()
                            + " - "
                            + ir.getIngrediente().getAllergene()
            );
        }

        ricettaService.aggiungiRicetta(ricetta);
        System.out.println("Ricette salvate: " + ricettaService.getRicette().size());

        for (RicettaBase r : ricettaService.getRicette()) {
            System.out.println(r.getTitolo());
        }

        // Pulizia della lista degli ingredienti
      //  ingredientiRicetta.clear();

        // Ritorno all'elenco delle ricette
        ViewDispatcher.getInstance().renderView("ricetta", null);
    }

    private void mostraErrore(Label label, String messaggio) {
        label.setText(messaggio);
        MenuFiltroSingolo.mostra(label, true);
    }


    int passaggi = 1;

    @FXML
    void aggiungiPassaggio(ActionEvent event) {
        Label label = new Label();
        label.setText("Passaggio" + " " + passaggi);
        label.getStyleClass().add("label-secondaria");

        TextField nomePassaggio = new TextField();
        nomePassaggio.setPromptText("Scrivi il nome del passaggio");


        TextArea procedimento = new TextArea();
        procedimento.setWrapText(true);
        procedimento.setPromptText("Scrivi il procedimento");


        TextField minutiPerPassaggio = new TextField();
        minutiPerPassaggio.setPromptText("Scrivi i minuti per eseguire questo passaggio");

        Button bottoneElimina = new Button();
        bottoneElimina.setText("Elimina");
        bottoneElimina.getStyleClass().add("bottone-secondario");


        bottoneElimina.setOnAction(e -> {
            vboxContenitore.getChildren().removeAll(label, nomePassaggio, procedimento, minutiPerPassaggio, bottoneElimina);
            ;
        });

        vboxContenitore.getChildren().addAll(label, nomePassaggio, procedimento, minutiPerPassaggio, bottoneElimina);
        vboxContenitore.setSpacing(10);
        passaggi++;

    }


    @Override
    public void initializeData(RicettaBase ricettaBase) {
        DataInitializable.super.initializeData(ricettaBase);
    }
}
