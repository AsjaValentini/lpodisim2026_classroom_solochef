
package solochef.service.impl.file;

import solochef.exception.RicettaException;
import solochef.service.ProfiloUtenteService;
import solochef.service.IngredienteService;
import solochef.service.RicettaService;
import solochef.service.SoloChefServiceFactory;

import java.io.IOException;

public class FileSoloChefServiceFactoryImpl extends SoloChefServiceFactory {

    private final ProfiloUtenteService profiloUtenteService;
    private final IngredienteService ingredienteService;
    private final RicettaService ricettaService;

    public FileSoloChefServiceFactoryImpl()  {


        profiloUtenteService = new FileProfiloUtenteServiceImpl();

        try {
            ingredienteService = new FileIngredienteServiceImpl();
        } catch (IOException e) {
            throw new RuntimeException("Errore nel caricamento degli ingredienti", e);
        }


        ricettaService = new FileRicettaServiceImpl();


    }


    @Override
    public RicettaService getRicettaService() {return ricettaService;}

    @Override
    public ProfiloUtenteService getProfiloUtenteService() {
        return profiloUtenteService;
    }

    @Override
    public IngredienteService getIngredienteService() {
        return ingredienteService;
    }
}
