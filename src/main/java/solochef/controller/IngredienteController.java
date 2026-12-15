package solochef.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import solochef.domain.Ingrediente;
import javafx.event.ActionEvent;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaMerceologica;
import solochef.exception.IngredienteException;
import solochef.service.IngredienteService;
import solochef.util.MenuFiltroGenerale;
import solochef.util.TabellaUtil;
import solochef.view.ViewDispatcher;
import solochef.service.SoloChefServiceFactory;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ResourceBundle;


public class IngredienteController implements Initializable, DataInitializable<Ingrediente> {

    @FXML
    private Button bottoneAggiungiIngrediente;
    @FXML
    private Button bottoneCercaIngrediente;
    @FXML
    private Button bottoneResetFiltri;
    @FXML
    private MenuButton bottoneCategoria;
    @FXML
    private MenuButton bottoneAllergeni;
    @FXML
    private TextField ricercaIngredientiNome;
    @FXML
    private TableView<Ingrediente> tabellaIngredienti;
    @FXML
    private TableColumn<Ingrediente, String> colonnaNomeIngrediente;
    @FXML
    private TableColumn<Ingrediente, String> colonnaUnitaDiMisura;
    @FXML
    private TableColumn<Ingrediente, Double> colonnaCalorie;
    @FXML
    private TableColumn<Ingrediente, CategoriaMerceologica> colonnaCategoriaMerceologica;
    @FXML
    private TableColumn<Ingrediente, Allergene> colonnaAllergene;
    @FXML
    private TableColumn<Ingrediente, Button> colonnaElimina;
    @FXML
    private TableColumn<Ingrediente, Button> colonnaModifica;


    private ObservableList<Ingrediente> listaIngredienti = FXCollections.observableArrayList();
    private IngredienteService ingredienteService;
    private List<CategoriaMerceologica> categorieSelezionate = new ArrayList<>();
    private List<Allergene> allergeniSelezionati = new ArrayList<>();
    private Ingrediente ingrediente;
    private ViewDispatcher dispatcher;



    public IngredienteController() {
        dispatcher = ViewDispatcher.getInstance();

        SoloChefServiceFactory factory = SoloChefServiceFactory.getInstance();

        ingredienteService = factory.getIngredienteService();
    }


    @FXML
    void aggiungiIngrediente(ActionEvent event) {
        Ingrediente nuovoIngrediente = new Ingrediente();
        dispatcher.renderView("aggiuntaIngrediente", nuovoIngrediente);
    }

    @FXML
    void cercaIngrediente(ActionEvent event) {
        filtraIngredienti();
    }

    @FXML
    void resetDeiFiltri(ActionEvent event) {

        // Svuota la ricerca per nome
        ricercaIngredientiNome.clear();
        //Deseleziona le checkbox selezionate per gli allergeni
        MenuFiltroGenerale.deselezionaTutti(bottoneAllergeni, allergeniSelezionati);
        MenuFiltroGenerale.deselezionaTutti(bottoneCategoria, categorieSelezionate);
        // La tabella mostrerà di nuovo tutti gli ingredienti
        filtraIngredienti();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        //riempire le colonne
        tabellaIngredienti.setItems(listaIngredienti);

        // Collegamento delle colonne ai getter di Ingrediente
        colonnaNomeIngrediente.setCellValueFactory(new PropertyValueFactory<>("nomeIngrediente"));
        colonnaUnitaDiMisura.setCellValueFactory(new PropertyValueFactory<>("unitaDiMisura"));
        colonnaCalorie.setCellValueFactory(new PropertyValueFactory<>("caloriePerUnita"));
        colonnaCategoriaMerceologica.setCellValueFactory(new PropertyValueFactory<>("categoriaMerceologica"));
        colonnaAllergene.setCellValueFactory(new PropertyValueFactory<>("allergene"));
        TabellaUtil.configuraColonnaElimina(colonnaElimina, ingrediente -> {
                    try {
                        ingredienteService.rimuoviIngrediente(ingrediente.getId());
                        listaIngredienti.remove(ingrediente);
                    } catch (IngredienteException e) {
                        e.printStackTrace();
                    }
                }
        );
        TabellaUtil.configuraColonnaModifica(colonnaModifica, riga -> ViewDispatcher.getInstance().renderView("aggiuntaIngrediente", riga));


        MenuFiltroGenerale.popolaMenu(bottoneAllergeni, Allergene.values(), allergeniSelezionati, () -> filtraIngredienti());
        MenuFiltroGenerale.popolaMenu(bottoneCategoria, CategoriaMerceologica.values(), categorieSelezionate, () -> filtraIngredienti());


    }

    public List<Ingrediente> getIngredienti() {
        return listaIngredienti;
    }



    private void filtraIngredienti() {

        String nome = ricercaIngredientiNome.getText();
        List<Ingrediente> risultati = ingredienteService.applicaFiltri(nome, new HashSet<>(categorieSelezionate), new HashSet<>(allergeniSelezionati));
        listaIngredienti.setAll(risultati);
    }


    @Override
    public void initializeData(Ingrediente ingrediente) {
        listaIngredienti.setAll(ingredienteService.getIngredienti());
    }

}




