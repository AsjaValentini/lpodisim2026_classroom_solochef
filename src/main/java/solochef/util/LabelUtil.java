package solochef.util;

import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;

public class LabelUtil {

    public static <E extends Enum<E>> void seleziona(E elemento, AggiornaSelezione<E> aggiornaVariabile, MenuButton menu, Label labelConferma, Label labelErrore, String testoConferma) {

            aggiornaVariabile.aggiorna(elemento);
            menu.setText(elemento.name());
            labelConferma.setText(testoConferma + elemento.name());
            labelConferma.setVisible(true);
            labelErrore.setVisible(false);
            labelErrore.setManaged(false);
        }


        // METODO GENERICO PER DESELEZIONARE
        public static <E extends Enum<E>> void deseleziona(AggiornaSelezione<E> aggiornaVariabile, MenuButton menu, Label labelConferma, Label labelErrore, String testoDefault, String messaggioErrore) {

            aggiornaVariabile.aggiorna(null);
            menu.setText(testoDefault);
            labelConferma.setText("");
            labelConferma.setVisible(false);
            labelErrore.setText(messaggioErrore);
            labelErrore.setVisible(true);
            labelErrore.setManaged(true);
        }
    }




