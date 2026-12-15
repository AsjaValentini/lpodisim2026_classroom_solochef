
package solochef.controller;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.Duration;
import solochef.domain.Ingrediente;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaMerceologica;
import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.UnitaDiMisura;
import solochef.exception.IngredienteException;
import solochef.service.IngredienteService;
import solochef.service.SoloChefServiceFactory;
import solochef.util.LabelUtil;
import solochef.util.MenuFiltroSingolo;
import solochef.view.ViewDispatcher;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class AggiungiIngredienteController implements Initializable, DataInitializable<Ingrediente> {

    @FXML
    private TextField textFieldNome;
    @FXML
    private ComboBox<UnitaDiMisura> comboBoxUnitaDiMisura;
    @FXML
    private TextField textFieldCalorie;
    @FXML
    private MenuButton menuButtonCategorie;
    @FXML
    private MenuButton menuButtonAllergeni;
    @FXML
    private Button bottoneSalvaIngrediente;
    @FXML
    private Button bottoneAnnulla;
    @FXML
    private Label labelConfermaAllergene;
    @FXML
    private Label labelConfermaCategoria;
    @FXML
    private Label labelConfermaIngredienteAggiunto;
    @FXML
    private Label erroreNome;
    @FXML
    private Label erroreUnita;
    @FXML
    private Label erroreCalorie;
    @FXML
    private Label erroreAllergene;
    @FXML
    private Label erroreCategoria;
    private Ingrediente ingrediente;

    private IngredienteService ingredienteService;
    private Ingrediente ingredienteDaModificare;
    private List<CategoriaMerceologica> categorieScelte = new ArrayList<>();
    private List<Allergene> allergeniScelti = new ArrayList<>();
    private ViewDispatcher dispatcher;

    public AggiungiIngredienteController() {
        dispatcher = ViewDispatcher.getInstance();
        SoloChefServiceFactory factory = SoloChefServiceFactory.getInstance();
        ingredienteService = factory.getIngredienteService();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        MenuFiltroSingolo.popolaMenuSingolo(menuButtonCategorie, CategoriaMerceologica.values(), categorieScelte, labelConfermaCategoria, erroreCategoria);
        MenuFiltroSingolo.popolaMenuSingolo(menuButtonAllergeni, Allergene.values(), allergeniScelti, labelConfermaAllergene, erroreAllergene);
        comboBoxUnitaDiMisura.getItems().setAll(UnitaDiMisura.values());
    }

    @FXML
    public void salvaIngredienteAggiunto() throws IngredienteException {


        boolean valido = true;

        String nome = textFieldNome.getText().trim();
        UnitaDiMisura unitaDiMisura = comboBoxUnitaDiMisura.getValue();
        String controllocalorie = textFieldCalorie.getText().trim();


        //Controllo nome sia se è vuoto sia se contiene solo numeri
        boolean contieneLettere = false;

        if (nome.isEmpty()) {
            erroreNome.setText("Il nome non può essere vuoto");
            MenuFiltroSingolo.mostra(erroreNome, true);
            valido = false;
        } else {

            for (int i = 0; i < nome.length(); i++) {
                if (Character.isLetter(nome.charAt(i))) {
                    contieneLettere = true;
                }
            }

            if (!contieneLettere) {
                erroreNome.setText("Il nome non può contenere solo numeri");
                MenuFiltroSingolo.mostra(erroreNome, true);
                valido = false;
            } else if ((ingredienteDaModificare.getId() == null || !ingredienteDaModificare.getNomeIngrediente().equalsIgnoreCase(nome)) && ingredienteService.esisteNome(nome)) {
                erroreNome.setText("Questo nome esiste già, scegline un altro");
                MenuFiltroSingolo.mostra(erroreNome, true);
                valido = false;
            } else {
                MenuFiltroSingolo.mostra(erroreNome, false);
            }
        }


        //L'unità di misura può avere solo lettere,non numeri,e non deve essere vuota altrimenti comparirà una label indicando l'errore
        // Controllo unità
        if (unitaDiMisura ==null) {
            erroreUnita.setText("Seleziona l'unità di misura");
            erroreUnita.setVisible(true);
            erroreUnita.setManaged(true);
            valido = false;

        } else {
            erroreUnita.setText("");
            erroreUnita.setVisible(false);
            erroreUnita.setManaged(false);
        }


        // Conversione delle calorie
        // Controllo delle calorie
        double calorie = 0;
        if (controllocalorie.isEmpty()) {
            erroreCalorie.setText("Le calorie non possono essere vuote");
            erroreCalorie.setVisible(true);
            erroreCalorie.setManaged(true);
            valido = false;

        } else {

            try {
                calorie = Double.parseDouble(controllocalorie.replace(',', '.'));

                if (calorie <= 0) {
                    erroreCalorie.setText("Le calorie devono essere maggiori di zero");
                    erroreCalorie.setVisible(true);
                    erroreCalorie.setManaged(true);
                    valido = false;

                } else {
                    erroreCalorie.setText("");
                    erroreCalorie.setVisible(false);
                    erroreCalorie.setManaged(false);
                }

            } catch (NumberFormatException e) {
                erroreCalorie.setText("Inserisci un numero valido");
                erroreCalorie.setVisible(true);
                erroreCalorie.setManaged(true);
                valido = false;
            }
        }


        // Controllo della categoria
        // Categoria
        if (categorieScelte.isEmpty()) {
            erroreCategoria.setText("Devi selezionare una categoria");
            MenuFiltroSingolo.mostra(erroreCategoria, true);
            MenuFiltroSingolo.mostra(labelConfermaCategoria, false);
            valido = false;
        } else {
            MenuFiltroSingolo.mostra(erroreCategoria, false);
        }

// Allergene
        if (allergeniScelti.isEmpty()) {
            erroreAllergene.setText("Devi scegliere un allergene");
            MenuFiltroSingolo.mostra(erroreAllergene, true);
            MenuFiltroSingolo.mostra(labelConfermaAllergene, false);
            valido = false;
        } else {
            MenuFiltroSingolo.mostra(erroreAllergene, false);
        }

        if (!valido) {return;}
        CategoriaMerceologica categoriaSelezionata = categorieScelte.get(0);
        Allergene allergeneSelezionato = allergeniScelti.get(0);

        // Salvataggio dell'ingrediente
        if (ingredienteDaModificare.getId() == null) {
            // Modalità aggiunta
            Ingrediente daAggiungere = new Ingrediente(nome, unitaDiMisura, calorie, categoriaSelezionata, allergeneSelezionato);
            ingredienteService.aggiungiIngrediente(daAggiungere);
            labelConfermaIngredienteAggiunto.setText("Ingrediente aggiunto con successo " + nome);

        } else {

            // Modalità modifica
            ingredienteDaModificare.setNomeIngrediente(nome);
            ingredienteDaModificare.setUnitaDiMisura(unitaDiMisura);
            ingredienteDaModificare.setCaloriePerUnita(calorie);
            ingredienteDaModificare.setCategoriaMerceologica(categoriaSelezionata);
            ingredienteDaModificare.setAllergene(allergeneSelezionato);

            ingredienteService.modificaIngrediente(ingredienteDaModificare);

            labelConfermaIngredienteAggiunto.setText("Ingrediente modificato con successo " + nome);
        }

        // Ritorno alla vista principale
        PauseTransition pause = new PauseTransition(Duration.seconds(2));

        pause.setOnFinished(event -> {dispatcher.renderView("ingrediente", ingrediente);});

        pause.play();

    }




    @FXML
    public void annullaAggiunta(ActionEvent event) {
        dispatcher.renderView("ingrediente", ingrediente);

    }


    @Override
    public void initializeData(Ingrediente ingrediente) {

        this.ingredienteDaModificare = ingrediente;


        if (ingredienteDaModificare.getId() != null) {
            // Compilazione dei campi
            textFieldNome.setText(ingredienteDaModificare.getNomeIngrediente());
            UnitaDiMisura unitaDiMisuraEsistente = ingredienteDaModificare.getUnitaDiMisura();
            if (unitaDiMisuraEsistente != null) {comboBoxUnitaDiMisura.setValue(unitaDiMisuraEsistente);}

            textFieldCalorie.setText(String.valueOf(ingredienteDaModificare.getCaloriePerUnita()));
            categorieScelte.clear();
            allergeniScelti.clear();

            CategoriaMerceologica categoriaEsistente = ingredienteDaModificare.getCategoriaMerceologica();
            if (categoriaEsistente != null) {
                categorieScelte.add(categoriaEsistente);
                menuButtonCategorie.setText(categoriaEsistente.name());
                MenuFiltroSingolo.aggiornaCheckbox(menuButtonCategorie,categoriaEsistente);
            }

            Allergene allergeneEsistente = ingredienteDaModificare.getAllergene();
            if (allergeneEsistente != null) {
                allergeniScelti.add(allergeneEsistente);
                menuButtonAllergeni.setText(allergeneEsistente.name());
                MenuFiltroSingolo.aggiornaCheckbox(menuButtonAllergeni,allergeneEsistente);
            }
        }
    }
}
