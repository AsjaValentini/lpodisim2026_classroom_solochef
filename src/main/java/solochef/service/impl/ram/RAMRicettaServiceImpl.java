package solochef.service.impl.ram;

import solochef.domain.Ingrediente;
import solochef.domain.IngredienteRicetta;
import solochef.domain.PassoDiPreparazione;
import solochef.domain.RicettaBase;
import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;
import solochef.exception.IngredienteNonTrovatoException;
import solochef.exception.RicettaException;
import solochef.service.RicettaService;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RAMRicettaServiceImpl implements RicettaService {
    private final List<RicettaBase> listaRicette = new ArrayList<>();
    private Integer prossimoId = 1;

    @Override
    public void aggiungiRicetta(RicettaBase ricetta) throws RicettaException {
        validaRicetta(ricetta);
        ricetta.setTitolo(ricetta.getTitolo());
        ricetta.setId(prossimoId++);
        listaRicette.add(ricetta);



    }

    @Override
    public void rimuoviRicetta(int id) throws RicettaException {
        Iterator<RicettaBase> iterator = listaRicette.iterator();
        while(iterator.hasNext()){
            RicettaBase ricettaBase = iterator.next();
            if (ricettaBase.getId().equals(id)) {
                iterator.remove();
                return;
            }
        }

        throw new RicettaException("Ricetta non trovata");


    }


    private void validaRicetta(RicettaBase ricetta) throws RicettaException {
        String nomeIngrediente = ricetta.getTitolo();
        CategoriaPasto categoriaPasto = ricetta.getCategoriaPasto();
        Difficolta difficolta = ricetta.getDifficolta();
        int valutazione = ricetta.getValutazione();
        int tempoTotale = ricetta.getTempoPreparazioneTotale();
        List<PassoDiPreparazione> passi = ricetta.getPassi();
        int numeroPorzioni = ricetta.getNumeroPorzioni();
        List<IngredienteRicetta> listaIngredienti= ricetta.getIngredienti();


        if (nomeIngrediente.isEmpty()) {throw new RicettaException("Il nome non puo' essere vuoto");}
        if (esisteRicetta(nomeIngrediente.trim())) {throw new RicettaException("Esiste già una ricetta con questo titolo");}

        if(categoriaPasto==null){throw  new RicettaException("La categoria pasto non puo' essere vuota");}
        if(difficolta == null){throw  new RicettaException("La difficolta' non puo' essere vuota");}
        if(tempoTotale <= 0){throw  new RicettaException("Il tempo totale non puo' essere negativo");}
        if(valutazione<0){throw  new RicettaException("La valutazione non puo' essere negativa");}
        if(numeroPorzioni<0){throw new RicettaException("Il numero di porzioni non puo' essere negativo");}
        if(passi == null){throw  new RicettaException("I passi non possono essere nulli");}
        if(listaIngredienti == null){throw  new RicettaException("La lista degli ingredienti non puo' essere vuota");}




    }
    @Override
    public boolean esisteRicetta(String nomeRicetta) {
        for (RicettaBase ricettaBase : listaRicette) {
            if (ricettaBase.getTitolo().trim().equalsIgnoreCase(nomeRicetta.trim())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public double calcolaCalorieTotali(RicettaBase ricetta) {
        double totale = 0;

        if (ricetta != null && ricetta.getIngredienti() != null) {
            for (IngredienteRicetta ingredienteRicetta : ricetta.getIngredienti()) {
                totale += calcolaCalorieIngrediente(ingredienteRicetta);
            }
        }

        return totale;
    }

    private double calcolaCalorieIngrediente(IngredienteRicetta ingredienteRicetta) {
        double quantita = ingredienteRicetta.getQuantita();
        double quantitaInGrammi = 0;

        switch (ingredienteRicetta.getIngrediente().getUnitaDiMisura()) {
            case GRAMMI:
                quantitaInGrammi = quantita;
                break;

            case CHILOGRAMMI:
                quantitaInGrammi = quantita * 1000;
                break;

            case MILLILITRI:
                quantitaInGrammi = quantita;
                break;

            case LITRI:
                quantitaInGrammi = quantita * 1000;
                break;
        }

        return (quantitaInGrammi *
                ingredienteRicetta.getIngrediente().getCaloriePerUnita()) / 100;
    }


    @Override
    public void modificaRicetta(RicettaBase ricetta) {

    }

    @Override
    public List<RicettaBase> getRicette() {return new ArrayList<>(listaRicette) ;
    }
}
