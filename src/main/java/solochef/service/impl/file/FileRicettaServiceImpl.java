package solochef.service.impl.file;

import solochef.domain.RicettaBase;
import solochef.exception.RicettaException;
import solochef.service.RicettaService;

import java.util.List;

public class FileRicettaServiceImpl implements RicettaService {
    @Override
    public void aggiungiRicetta(RicettaBase ricetta) throws RicettaException {

    }

    @Override
    public void rimuoviRicetta(int id) throws RicettaException {

    }

    @Override
    public void modificaRicetta(RicettaBase ricetta) {

    }

    @Override
    public List<RicettaBase> getRicette() {
        return null;
    }

    @Override
    public boolean esisteRicetta(String nomeRicetta) {
        return false;
    }

    @Override
    public double calcolaCalorieTotali(RicettaBase ricetta) {
        return 0;
    }
}
