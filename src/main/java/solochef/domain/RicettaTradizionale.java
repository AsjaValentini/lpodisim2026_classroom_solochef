package solochef.domain;

import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;

import java.util.List;

public class RicettaTradizionale extends RicettaBase{
    private String regioneOrigine;

    public RicettaTradizionale(String titolo, int tempoPreparazioneTotale, int tempoDiOgniPasso, int numeroPorzioni, int valutazione, CategoriaPasto categoriaPasto, Difficolta difficolta, List<PassoDiPreparazione> passi, List<IngredienteRicetta> ingredienti) {
        super(titolo, tempoPreparazioneTotale, tempoDiOgniPasso, numeroPorzioni, valutazione, categoriaPasto, difficolta, passi, ingredienti);
    }


    public String getRegioneOrigine() {
        return regioneOrigine;
    }

    public void setRegioneOrigine(String regioneOrigine) {
        this.regioneOrigine = regioneOrigine;
    }

}
