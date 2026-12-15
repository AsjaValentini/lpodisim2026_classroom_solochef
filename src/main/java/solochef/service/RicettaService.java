package solochef.service;

import solochef.domain.RicettaBase;
import solochef.exception.RicettaException;

import java.util.List;

public interface RicettaService {

    public void aggiungiRicetta(RicettaBase ricetta) throws RicettaException;

    public void rimuoviRicetta(int id)throws RicettaException;

    public void modificaRicetta(RicettaBase ricetta);
    public List<RicettaBase> getRicette();

    public boolean esisteRicetta(String nomeRicetta);
    public double calcolaCalorieTotali(RicettaBase ricetta);

}
