package solochef.util;

import javafx.scene.Node;
import javafx.scene.control.*;
import java.util.Collection;

public class MenuFiltroSingolo {

    public static <E extends Enum<E>> void popolaMenuSingolo(MenuButton menu, E[] valori, Collection<E> selezionati, Label conferma, Label errore) {

        String testoDefault = menu.getText();
        menu.getItems().clear();   // evita voci duplicate se richiamato più volte

        for (E valore : valori) {
            CheckBox checkBox = new CheckBox(valore.name());
            CustomMenuItem item = new CustomMenuItem(checkBox);
            item.setHideOnClick(true);

            checkBox.setOnAction(event -> {
                if (checkBox.isSelected()) {
                    for (MenuItem mi : menu.getItems()) {
                        if (mi instanceof CustomMenuItem c
                                && c.getContent() instanceof CheckBox altra
                                && altra != checkBox) {
                            altra.setSelected(false);
                        }
                    }
                    selezionati.clear();
                    selezionati.add(valore);
                    menu.setText(valore.name());
                    conferma.setText("Selezionato: " + valore.name());
                    mostra(conferma, true);
                    mostra(errore, false);
                } else {
                    selezionati.clear();
                    menu.setText(testoDefault);
                    conferma.setText("");
                    mostra(conferma, false);
                    mostra(errore, false);
                }
            });

            menu.getItems().add(item);
        }
    }

    public static void mostra(Node node, boolean visibile) {
        node.setVisible(visibile);
        node.setManaged(visibile);
    }

    public static <E extends Enum<E>> void aggiornaCheckbox(MenuButton menu, E valoreSelezionato) {

        for (MenuItem item : menu.getItems()) {

            if (item instanceof CustomMenuItem custom) {
                if (custom.getContent() instanceof CheckBox checkBox) {

                    checkBox.setSelected(checkBox.getText().equals(valoreSelezionato.name())
                    );
                }
            }
        }
    }
}