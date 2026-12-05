
package solochef.service.impl.ram;

import solochef.service.IngredienteService;
import solochef.service.ProfiloUtenteService;
import solochef.service.RicettaService;
import solochef.service.SoloChefServiceFactory;

public class RAMSoloChefServiceFactoryImpl extends SoloChefServiceFactory {

    private final IngredienteService ingredienteService;
    private final ProfiloUtenteService profiloUtenteService;
    private final RicettaService ricettaService;

    public RAMSoloChefServiceFactoryImpl() {

        ingredienteService = new RAMIngredienteServiceImpl();
        profiloUtenteService = new RAMProfiloUtenteServiceImpl();
        ricettaService=new RAMRicettaServiceImpl();
    }

    @Override
    public IngredienteService getIngredienteService() {
        return ingredienteService;
    }

    @Override
    public RicettaService getRicettaService() {return ricettaService;}

    @Override
    public ProfiloUtenteService getProfiloUtenteService() {
        return profiloUtenteService;
    }
}
