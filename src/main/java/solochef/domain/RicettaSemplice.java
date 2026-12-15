package solochef.domain;

import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;
import solochef.enumerazioni.TipologiaRicetta;

import java.util.List;

public class RicettaSemplice extends RicettaBase{
    public RicettaSemplice() {
    }

    public RicettaSemplice(String titolo, List<IngredienteRicetta> ingredienti, int tempoPreparazioneTotale, int numeroPorzioni, int valutazione, CategoriaPasto categoriaPasto, Difficolta difficolta, List<PassoDiPreparazione> passi, TipologiaRicetta tipologiaRicetta) {
        super(titolo, ingredienti, tempoPreparazioneTotale, numeroPorzioni, valutazione, categoriaPasto, difficolta, passi, tipologiaRicetta);




    }
}
