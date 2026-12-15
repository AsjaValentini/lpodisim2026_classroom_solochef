package solochef.domain;

import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;
import solochef.enumerazioni.TipologiaRicetta;

import java.util.List;
import java.util.Objects;

public abstract class RicettaBase {
    private Integer id;
    private String titolo;

    private List<IngredienteRicetta> ingredienti;
    private int tempoPreparazioneTotale;

    private int numeroPorzioni;

    private int valutazione;
    private CategoriaPasto categoriaPasto;
    private Difficolta difficolta;
    private List<PassoDiPreparazione> passi;
    private TipologiaRicetta tipologiaRicetta;
    public RicettaBase() {
    }

    public RicettaBase(String titolo, List<IngredienteRicetta> ingredienti, int tempoPreparazioneTotale, int numeroPorzioni, int valutazione, CategoriaPasto categoriaPasto, Difficolta difficolta, List<PassoDiPreparazione> passi, TipologiaRicetta tipologiaRicetta) {
        this.titolo = titolo;
        this.ingredienti = ingredienti;
        this.tempoPreparazioneTotale = tempoPreparazioneTotale;
        this.numeroPorzioni = numeroPorzioni;
        this.valutazione = valutazione;
        this.categoriaPasto = categoriaPasto;
        this.difficolta = difficolta;
        this.passi = passi;
        this.tipologiaRicetta = tipologiaRicetta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }


    public int getTempoPreparazioneTotale() {
        return tempoPreparazioneTotale;
    }

    public void setTempoPreparazioneTotale(int tempoPreparazioneTotale) {
        this.tempoPreparazioneTotale = tempoPreparazioneTotale;
    }



    public int getNumeroPorzioni() {
        return numeroPorzioni;
    }

    public void setNumeroPorzioni(int numeroPorzioni) {
        this.numeroPorzioni = numeroPorzioni;
    }

    public int getValutazione() {
        return valutazione;
    }

    public void setValutazione(int valutazione) {
        this.valutazione = valutazione;
    }

    public CategoriaPasto getCategoriaPasto() {
        return categoriaPasto;
    }

    public void setCategoriaPasto(CategoriaPasto categoriaPasto) {
        this.categoriaPasto = categoriaPasto;
    }

    public Difficolta getDifficolta() {
        return difficolta;
    }

    public void setDifficolta(Difficolta difficolta) {
        this.difficolta = difficolta;
    }

    public List<PassoDiPreparazione> getPassi() {
        return passi;
    }

    public void setPassi(List<PassoDiPreparazione> passi) {
        this.passi = passi;
    }

    public List<IngredienteRicetta> getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(List<IngredienteRicetta> ingredienti) {
        this.ingredienti = ingredienti;
    }

    public TipologiaRicetta getTipologiaRicetta() {
        return tipologiaRicetta;
    }

    public void setTipologiaRicetta(TipologiaRicetta tipologiaRicetta) {
        this.tipologiaRicetta = tipologiaRicetta;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof RicettaBase)) return false;

        RicettaBase altraRicetta = (RicettaBase) object;
        return Objects.equals(this.getTitolo(), altraRicetta.getTitolo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(titolo);
    }

}
