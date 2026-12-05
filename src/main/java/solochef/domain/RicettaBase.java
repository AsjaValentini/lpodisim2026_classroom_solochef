package solochef.domain;

import solochef.enumerazioni.CategoriaPasto;
import solochef.enumerazioni.Difficolta;

import java.util.List;
import java.util.Objects;

public abstract class RicettaBase {
    private Integer id;
    private String titolo;

    private List<IngredienteRicetta> ingredienti;
    private int tempoPreparazioneTotale;

    private int tempoDiOgniPasso;

    private int numeroPorzioni;

    private int valutazione;
    private CategoriaPasto categoriaPasto;
    private Difficolta difficolta;
    private List<PassoDiPreparazione> passi;

    public RicettaBase(String titolo,  int tempoPreparazioneTotale, int tempoDiOgniPasso, int numeroPorzioni, int valutazione, CategoriaPasto categoriaPasto, Difficolta difficolta, List<PassoDiPreparazione> passi,List<IngredienteRicetta> ingredienti) {
        this.titolo = titolo;
        this.tempoPreparazioneTotale = tempoPreparazioneTotale;
        this.tempoDiOgniPasso = tempoDiOgniPasso;
        this.numeroPorzioni = numeroPorzioni;
        this.valutazione = valutazione;
        this.categoriaPasto = categoriaPasto;
        this.difficolta = difficolta;
        this.passi = passi;
        this.ingredienti=ingredienti;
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

    public int getTempoDiOgniPasso() {
        return tempoDiOgniPasso;
    }

    public void setTempoDiOgniPasso(int tempoCottura) {
        this.tempoDiOgniPasso = tempoCottura;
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
