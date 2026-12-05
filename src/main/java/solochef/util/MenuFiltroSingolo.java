package solochef.util;

import javafx.scene.control.*;
import solochef.enumerazioni.CategoriaMerceologica;

import java.util.Collection;


public class MenuFiltroSingolo {
    public static <E extends Enum<E>> void popolaMenuSingolo(MenuButton menu, E[] valori, Collection<E> elementiSelezionati, Label conferma, Label errore) {

        // Visualizzazione delle categorie merceologiche
        for (E elementi : valori) {

            CheckBox checkBox = new CheckBox(elementi.name());
            CustomMenuItem sceltaElemento = new CustomMenuItem(checkBox);
            sceltaElemento.setHideOnClick(true);
            checkBox.setOnAction(event -> {

                if (checkBox.isSelected()) {

                    // Deseleziona tutte le altre categorie
                    for (MenuItem menuItem : menu.getItems()) {
                        if (menuItem instanceof CustomMenuItem altroElemento && altroElemento.getContent() instanceof CheckBox altraCheckBox && altraCheckBox != checkBox) {
                            altraCheckBox.setSelected(false);
                        }
                    }
                    LabelUtil.seleziona(elementi, valore -> elementiSelezionati.add(valore), menu, conferma, errore, elementi.name());

                } else {
                    LabelUtil.deseleziona(valore -> elementiSelezionati.clear(), menu, conferma, errore, elementi.getDeclaringClass().getSimpleName(), " ");
                }
            });

            menu.getItems().add(sceltaElemento);
        }


    }
}


