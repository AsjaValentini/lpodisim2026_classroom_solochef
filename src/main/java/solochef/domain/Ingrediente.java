package solochef.domain;

import org.jetbrains.annotations.NotNull;
import solochef.enumerazioni.Allergene;
import solochef.enumerazioni.CategoriaMerceologica;
import solochef.enumerazioni.UnitaDiMisura;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Ingrediente implements Comparable<Ingrediente> {

    private Integer id;
    private String nomeIngrediente;
    private UnitaDiMisura unitaDiMisura;
    private double caloriePerUnita;
    private CategoriaMerceologica categoriaMerceologica;
    private Allergene allergene;

    public Ingrediente() {
    }

    public Ingrediente(String nomeIngrediente, UnitaDiMisura unitaDiMisura, double caloriePerUnita, CategoriaMerceologica categoriaMerceologica, Allergene allergene) {
        this.nomeIngrediente = nomeIngrediente;
        this.unitaDiMisura = unitaDiMisura;
        this.caloriePerUnita = caloriePerUnita;
        this.categoriaMerceologica = categoriaMerceologica;
        this.allergene = allergene;
    }

    public String getNomeIngrediente() {
        return nomeIngrediente;
    }

    public void setNomeIngrediente(String nomeIngrediente) {
        this.nomeIngrediente = nomeIngrediente;
    }

    public UnitaDiMisura getUnitaDiMisura() {
        return unitaDiMisura;
    }

    public void setUnitaDiMisura(UnitaDiMisura unitaDiMisura) {
        this.unitaDiMisura = unitaDiMisura;
    }

    public double getCaloriePerUnita() {
        return caloriePerUnita;
    }

    public void setCaloriePerUnita(double caloriePerUnita) {
        this.caloriePerUnita = caloriePerUnita;
    }

    public CategoriaMerceologica getCategoriaMerceologica() {
        return categoriaMerceologica;
    }

    public void setCategoriaMerceologica(CategoriaMerceologica categoriaMerceologica) {
        this.categoriaMerceologica = categoriaMerceologica;
    }

    public  Allergene getAllergene() {
        return allergene;
    }

    public void setAllergene(Allergene allergene) {
        this.allergene = allergene;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Ingrediente)) return false;

        Ingrediente altroIngrediente = (Ingrediente) object;
        return Objects.equals(this.getNomeIngrediente(), altroIngrediente.getNomeIngrediente());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNomeIngrediente());
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return id;
    }


    @Override
    public int compareTo( Ingrediente ingrediente) {
        return String.CASE_INSENSITIVE_ORDER.compare(this.getNomeIngrediente(),ingrediente.getNomeIngrediente());
    }

    @Override
    public String toString() {return "Ingrediente:"+" "+nomeIngrediente;}
}
