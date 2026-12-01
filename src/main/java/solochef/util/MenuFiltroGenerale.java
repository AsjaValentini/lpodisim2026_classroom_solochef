package solochef.util;

import javafx.scene.control.*;
import org.jetbrains.annotations.NotNull;
import solochef.enumerazioni.Allergene;

import java.lang.annotation.ElementType;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;


public class MenuFiltroGenerale {


    public static <E extends Enum<E>> void popolaMenu(MenuButton menu, E[] valori, Collection<E> elementiSelezionati, Runnable aggiornaFiltro) {

        menu.getItems().clear();

        for (E elemento : valori) {

            CheckBox checkBox = new CheckBox(elemento.name());

            CustomMenuItem item = new CustomMenuItem(checkBox);
            item.setHideOnClick(false);

            checkBox.setSelected(elementiSelezionati.contains(elemento));

            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    elementiSelezionati.add(elemento);
                } else {
                    elementiSelezionati.remove(elemento);
                }

                aggiornaFiltro.run();
            });

            menu.getItems().add(item);
        }
    }

    public static void deselezionaTutti(MenuButton menuButton, Collection<?> elementiSelezionati){
        elementiSelezionati.clear();
        for (MenuItem valore : menuButton.getItems()) {
            CustomMenuItem valoriScelti = (CustomMenuItem) valore;
            CheckBox checkBoxSelezionate = (CheckBox) valoriScelti.getContent();
            checkBoxSelezionate.setSelected(false);
        }

    }
}

