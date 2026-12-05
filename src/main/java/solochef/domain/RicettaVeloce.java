package solochef.domain;

import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;

import java.util.List;

public class RicettaVeloce extends RicettaBase {
    private int tempoDiminuito;

    public RicettaVeloce(String titolo, int tempoPreparazioneTotale, int tempoDiOgniPasso, int numeroPorzioni, int valutazione, CategoriaPasto categoriaPasto, Difficolta difficolta, List<PassoDiPreparazione> passi, List<IngredienteRicetta> ingredienti) {
        super(titolo, tempoPreparazioneTotale, tempoDiOgniPasso, numeroPorzioni, valutazione, categoriaPasto, difficolta, passi, ingredienti);
    }


    public int getTempoDiminuito() {
        return tempoDiminuito;
    }

    public void setTempoDiminuito(int tempoDiminuito) {
        this.tempoDiminuito = tempoDiminuito;
    }
}
