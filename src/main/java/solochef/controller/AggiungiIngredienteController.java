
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
import solochef.exception.IngredienteException;
import solochef.service.IngredienteService;
import solochef.service.SoloChefServiceFactory;
import solochef.util.LabelUtil;
import solochef.view.ViewDispatcher;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AggiungiIngredienteController implements Initializable, DataInitializable<Ingrediente> {

    @FXML
    private TextField textFieldNome;
    @FXML
    private TextField textFieldUnita;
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

    private CategoriaMerceologica categoriaSelezionata;
    private Allergene allergeneSelezionato;
    private IngredienteService ingredienteService;
    private Ingrediente ingredienteDaModificare;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ingredienteService = SoloChefServiceFactory.getInstance().getIngredienteService();

        // Visualizzazione delle categorie merceologiche
        for (CategoriaMerceologica categoria : CategoriaMerceologica.values()) {

            CheckBox checkBox = new CheckBox(categoria.name());
            CustomMenuItem sceltaCategoria = new CustomMenuItem(checkBox);
            sceltaCategoria.setHideOnClick(true);

            checkBox.setOnAction(event -> {

                if (checkBox.isSelected()) {

                    // Deseleziona tutte le altre categorie
                    for (MenuItem menuItem : menuButtonCategorie.getItems()) {
                        if (menuItem instanceof CustomMenuItem altraCategoria && altraCategoria.getContent() instanceof CheckBox altraCheckBox && altraCheckBox != checkBox) {
                            altraCheckBox.setSelected(false);
                        }
                    }

                    LabelUtil.seleziona(categoria, valore -> categoriaSelezionata = valore, menuButtonCategorie, labelConfermaCategoria, erroreCategoria, "Categoria selezionata: ");

                } else {
                    LabelUtil.deseleziona(valore -> categoriaSelezionata = (CategoriaMerceologica) valore, menuButtonCategorie, labelConfermaCategoria, erroreCategoria, "Seleziona categoria", "Devi selezionare una categoria");
                }
            });

            menuButtonCategorie.getItems().add(sceltaCategoria);
        }


        // Visualizzazione degli allergeni
        for (Allergene allergene : Allergene.values()) {

            CheckBox checkBox = new CheckBox(allergene.name());
            CustomMenuItem sceltaAllergene = new CustomMenuItem(checkBox);
            sceltaAllergene.setHideOnClick(true);

            checkBox.setOnAction(event -> {

                if (checkBox.isSelected()) {

                    // Deseleziona tutti gli altri allergeni
                    for (MenuItem menuItem : menuButtonAllergeni.getItems()) {
                        if (menuItem instanceof CustomMenuItem altroAllergene && altroAllergene.getContent() instanceof CheckBox altraCheckBox && altraCheckBox != checkBox) {
                            altraCheckBox.setSelected(false);
                        }
                    }
                    LabelUtil.seleziona(allergene, valore -> allergeneSelezionato = valore, menuButtonAllergeni, labelConfermaAllergene, erroreAllergene, "Allergene selezionato: ");
                } else {
                    LabelUtil.deseleziona(valore -> allergeneSelezionato = (Allergene) valore, menuButtonAllergeni, labelConfermaAllergene, erroreAllergene, "Seleziona allergene", "Devi selezionare un allergene");
                }
            });

            menuButtonAllergeni.getItems().add(sceltaAllergene);
        }
    }

    @FXML
    public void salvaIngredienteAggiunto() throws IngredienteException {


        boolean valido = true;

        String nome = textFieldNome.getText().trim();
        String unita = textFieldUnita.getText().trim();
        String controllocalorie = textFieldCalorie.getText().trim();


        //Controllo nome sia se è vuoto sia se contiene solo numeri
        boolean contieneLettere = false;

        if (nome.isEmpty()) {

            erroreNome.setVisible(true);
            erroreNome.setText("Il nome non può essere vuoto");
            valido = false;

        } else {

            for (int i = 0; i < nome.length(); i++) {
                if (Character.isLetter(nome.charAt(i))) {
                    contieneLettere = true;
                }
            }

            if (!contieneLettere) {
                erroreNome.setVisible(true);
                erroreNome.setText("Il nome non può contenere solo numeri");
                valido = false;
            } else {
                erroreNome.setVisible(false);
            }
            if(ingredienteService.esisteNome(nome)){
                erroreNome.setVisible(true);
                erroreNome.setManaged(true);
                erroreNome.setText("Questo nome esiste gia',scegline un altro");
                valido= false;}else{
                erroreNome.setVisible(false);
            }
        }


        //L'unità di misura può avere solo lettere,non numeri,e non deve essere vuota altrimenti comparirà una label indicando l'errore
        // Controllo unità
        if (unita.isEmpty()) {
            erroreUnita.setText("L'unità non può essere vuota");
            erroreUnita.setVisible(true);
            erroreUnita.setManaged(true);
            valido = false;

        } else if (unita.matches(".*\\d.*")) {
            erroreUnita.setText("L'unità non può contenere numeri");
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
        if (categoriaSelezionata == null) {
            erroreCategoria.setText("Devi selezionare una categoria");
            erroreCategoria.setVisible(true);
            erroreCategoria.setManaged(true);
            labelConfermaCategoria.setVisible(false);
            valido = false;
        } else {
            erroreCategoria.setText("");
            erroreCategoria.setVisible(false);
            erroreCategoria.setManaged(false);
            labelConfermaCategoria.setVisible(true);
            labelConfermaCategoria.setText("Categoria scelta:" + categoriaSelezionata.name());
        }
        // Controllo dell'allergene
        if (allergeneSelezionato == null) {
            erroreAllergene.setText("Devi scegliere un allergene");
            erroreAllergene.setVisible(true);
            erroreAllergene.setManaged(true);
            valido = false;
        } else {
            erroreAllergene.setText("");
            erroreAllergene.setVisible(false);
            erroreAllergene.setManaged(false);
            labelConfermaAllergene.setVisible(true);
            labelConfermaAllergene.setText("Allergene scelto:" + allergeneSelezionato.name());
        }

        if (!valido) {return;}

        // Salvataggio dell'ingrediente
        if (ingredienteDaModificare == null) {
            // Modalità aggiunta
            Ingrediente daAggiungere = new Ingrediente(nome, unita, calorie, categoriaSelezionata, allergeneSelezionato);
            ingredienteService.aggiungiIngrediente(daAggiungere);
            labelConfermaIngredienteAggiunto.setText("Ingrediente aggiunto con successo " + nome);

        } else {

            // Modalità modifica
            ingredienteDaModificare.setNomeIngrediente(nome);
            ingredienteDaModificare.setUnitaDiMisura(unita);
            ingredienteDaModificare.setCaloriePerUnita(calorie);
            ingredienteDaModificare.setCategoriaMerceologica(categoriaSelezionata);
            ingredienteDaModificare.setAllergene(allergeneSelezionato);

            ingredienteService.modificaIngrediente(ingredienteDaModificare);

            labelConfermaIngredienteAggiunto.setText("Ingrediente modificato con successo " + nome);
        }

        // Ritorno alla vista principale
        PauseTransition pause = new PauseTransition(Duration.seconds(2));

        pause.setOnFinished(event -> ViewDispatcher.getInstance().renderView("ingrediente", null));

        pause.play();

    }


    @FXML
    public void annullaAggiunta(ActionEvent event) {
        ViewDispatcher.getInstance().renderView("ingrediente", null);
    }


    @Override
    public void initializeData(Ingrediente ingrediente) {
        this.ingredienteDaModificare = ingrediente;

        if (ingredienteDaModificare != null) {
            // Compilazione dei campi
            textFieldNome.setText(ingredienteDaModificare.getNomeIngrediente());
            textFieldUnita.setText(ingredienteDaModificare.getUnitaDiMisura());

            textFieldCalorie.setText(String.valueOf(ingredienteDaModificare.getCaloriePerUnita()));
            CategoriaMerceologica categoria = ingredienteDaModificare.getCategoriaMerceologica();
            if (categoria != null) {
                LabelUtil.seleziona(categoria, valore -> categoriaSelezionata = valore, menuButtonCategorie, labelConfermaCategoria, erroreCategoria, "Categoria selezionata: ");

            }
            // Selezione dell'allergene
            Allergene allergene = ingredienteDaModificare.getAllergene();
            if (allergene != null) {
                LabelUtil.seleziona(allergene, valore -> allergeneSelezionato = valore, menuButtonAllergeni, labelConfermaAllergene, erroreAllergene, "Allergene selezionato: ");
            }
        }
    }
}
