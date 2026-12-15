package solochef.domain;

import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;
import solochef.enumerazioni.TipologiaRicetta;

import java.util.List;

public class RicettaTradizionale extends RicettaBase{
    private String regioneOrigine;

    public RicettaTradizionale(String titolo, List<IngredienteRicetta> ingredienti, int tempoPreparazioneTotale, int numeroPorzioni, int valutazione, CategoriaPasto categoriaPasto, Difficolta difficolta, List<PassoDiPreparazione> passi, TipologiaRicetta tipologiaRicetta, String regioneOrigine) {
        super(titolo, ingredienti, tempoPreparazioneTotale, numeroPorzioni, valutazione, categoriaPasto, difficolta, passi, tipologiaRicetta);
        this.regioneOrigine = regioneOrigine;
    }

    public String getRegioneOrigine() {
        return regioneOrigine;
    }

    public void setRegioneOrigine(String regioneOrigine) {
        this.regioneOrigine = regioneOrigine;
    }

}
