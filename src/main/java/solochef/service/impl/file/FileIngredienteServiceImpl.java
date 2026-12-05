
package solochef.service.impl.file;

import solochef.domain.Ingrediente;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaMerceologica;
import solochef.exception.IngredienteException;
import solochef.exception.IngredienteNonTrovatoException;
import solochef.service.IngredienteService;
import solochef.util.JsonFileManager;
import solochef.util.Logger;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class FileIngredienteServiceImpl implements IngredienteService {

    private static final String FILE_PATH = "data/ingredienti.json";

    private final JsonFileManager fileManager = JsonFileManager.getInstance();

    private  List<Ingrediente> listaIngredienti;

    private Integer prossimoId = 1;

    public FileIngredienteServiceImpl() throws IOException {

        listaIngredienti = fileManager.caricaLista(FILE_PATH, Ingrediente.class);

        if (listaIngredienti == null) {listaIngredienti = new ArrayList<>();}

        for (Ingrediente ingrediente : listaIngredienti) {
            if (ingrediente.getId() != null && ingrediente.getId() >= prossimoId) {
                prossimoId = ingrediente.getId() + 1;
            }
        }
    }

    @Override
    public void aggiungiIngrediente(Ingrediente daAggiungere) throws IngredienteException {

        validaIngrediente(daAggiungere);

        String nome = daAggiungere.getNomeIngrediente().trim();

        boolean duplicato = listaIngredienti.stream().anyMatch(i -> i.getNomeIngrediente().equalsIgnoreCase(nome));

        if (duplicato) {
            throw new IngredienteException("Esiste già un ingrediente con questo nome");
        }

        daAggiungere.setNomeIngrediente(nome);
        daAggiungere.setId(prossimoId++);

        listaIngredienti.add(daAggiungere);
    }

    @Override
    public List<Ingrediente> getIngredienti() {
        return new ArrayList<>(listaIngredienti);
    }

    public List<Ingrediente> applicaFiltri(String nomeIngrediente, Set<CategoriaMerceologica> categorie, Set<Allergene> allergeni) {


        List<Ingrediente> risultati = new ArrayList<>();

        nomeIngrediente = nomeIngrediente.trim().toLowerCase();

        boolean nomeAttivo = !nomeIngrediente.isEmpty();
        boolean categoriaAttiva = categorie != null && !categorie.isEmpty();
        boolean allergeneAttivo = allergeni != null && !allergeni.isEmpty();

        boolean nessunFiltroAttivo = !nomeAttivo && !categoriaAttiva && !allergeneAttivo;

        for (Ingrediente ingrediente : listaIngredienti) {

            boolean nomeCorrisponde = nomeAttivo && ingrediente.getNomeIngrediente().toLowerCase().contains(nomeIngrediente);

            boolean categoriaCorrisponde = categoriaAttiva && categorie.contains(ingrediente.getCategoriaMerceologica());

            boolean allergeneCorrisponde = allergeneAttivo && !allergeni.contains(ingrediente.getAllergene());

            if (nessunFiltroAttivo || nomeCorrisponde || categoriaCorrisponde || allergeneCorrisponde) {
                risultati.add(ingrediente);
            }
        }

        return risultati;
    }




    @Override
    public void modificaIngrediente(Ingrediente ingrediente) throws IngredienteException {

        validaIngrediente(ingrediente);

        String nome = ingrediente.getNomeIngrediente().trim();

        boolean duplicato = listaIngredienti.stream().anyMatch(i -> i.getNomeIngrediente().equalsIgnoreCase(nome) && !i.getId().equals(ingrediente.getId())
        );

        if (duplicato) {
            throw new IngredienteException("Esiste già un ingrediente con questo nome");
        }

        for (Ingrediente daModificare : listaIngredienti) {
            if (daModificare.getId().equals(ingrediente.getId())) {

                daModificare.setNomeIngrediente(nome);
                daModificare.setUnitaDiMisura(ingrediente.getUnitaDiMisura());
                daModificare.setCaloriePerUnita(ingrediente.getCaloriePerUnita());
                daModificare.setCategoriaMerceologica(ingrediente.getCategoriaMerceologica());
                daModificare.setAllergene(ingrediente.getAllergene());

                return;
            }
        }

        throw new IngredienteNonTrovatoException("Ingrediente non trovato");
    }

    @Override
    public void rimuoviIngrediente(Integer id) throws IngredienteNonTrovatoException {
        Iterator<Ingrediente> iterator = listaIngredienti.iterator();
        while(iterator.hasNext()){
            Ingrediente ingrediente = iterator.next();
            if (ingrediente.getId().equals(id)) {
                iterator.remove();
                return;
            }
        }

        throw new IngredienteNonTrovatoException("Ingrediente non trovato");


    }

    @Override
    public boolean esisteNome(String nome) {
        return false ;
    }

    private void salvaSuFile() throws IngredienteException {

        try {
            fileManager.salva(listaIngredienti, FILE_PATH);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    private void validaIngrediente(Ingrediente ingrediente) throws IngredienteException {
        String nomeIngrediente = ingrediente.getNomeIngrediente();
        String unitaDiMisura = ingrediente.getUnitaDiMisura();
        Double caloriePerUnita = ingrediente.getCaloriePerUnita();
        CategoriaMerceologica categoriaMerceologica = ingrediente.getCategoriaMerceologica();
        Allergene allergene = ingrediente.getAllergene();

        if (ingrediente == null) {throw new IngredienteException("Ingrediente non valido");}

        if (nomeIngrediente == null || nomeIngrediente.trim().isEmpty()) {throw new IngredienteException("Il nome è obbligatorio e non può contenere numeri ");}

        //Ciclo per controllare che ci sia almeno una lettera perchè il nome non può essere composto da soli numeri
        boolean contieneLettere = false;

        for (int i = 0; i < nomeIngrediente.length(); i++) {
            if (Character.isLetter(nomeIngrediente.charAt(i))) {
                contieneLettere = true;
            }
        }
        if (!contieneLettere) {throw new IngredienteException("Il nome deve contenere almeno una lettera");}

        if (unitaDiMisura == null || unitaDiMisura.trim().isEmpty() || unitaDiMisura.matches(".*\\d.*")) {throw new IngredienteException("L'unità di misura è obbligatoria e non può contenere numeri");}

        if (caloriePerUnita <= 0) {throw new IngredienteException("Le calorie devono essere maggiori di zero");}

        if (categoriaMerceologica == null) {throw new IngredienteException("La categoria merceologica è obbligatoria");}

        if (allergene == null) {throw new IngredienteException("L'allergene è obbligatorio");}
    }
}
