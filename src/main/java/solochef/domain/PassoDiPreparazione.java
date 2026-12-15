
package solochef.domain;

public class PassoDiPreparazione {

    private Integer id;
    private int numeroDordine;
    private String nomePassaggio;
    private String descrizione;
    private int minuti;

    public PassoDiPreparazione(int numeroDordine, String nomePassaggio, String descrizione, int minuti) {
        this.numeroDordine = numeroDordine;
        this.nomePassaggio = nomePassaggio;
        this.descrizione = descrizione;
        this.minuti = minuti;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumeroDordine() {
        return numeroDordine;
    }

    public void setNumeroDordine(int numeroDordine) {
        this.numeroDordine = numeroDordine;
    }

    public String getNomePassaggio() {
        return nomePassaggio;
    }

    public void setNomePassaggio(String nomePassaggio) {
        this.nomePassaggio = nomePassaggio;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public int getMinuti() {
        return minuti;
    }

    public void setMinuti(int minuti) {
        this.minuti = minuti;
    }
}
