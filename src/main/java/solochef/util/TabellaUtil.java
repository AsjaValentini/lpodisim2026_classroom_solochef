package solochef.util;

import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;


public class TabellaUtil {


    public static <T> void configuraColonnaElimina(TableColumn<T, Button> colonna, AzioneRiga<T> azioneElimina) {

        colonna.setCellFactory(colonnaElimina -> {
            return new TableCell<T, Button>() {
                Button elimina = new Button("Elimina");

                {
                    elimina.getStyleClass().add("bottone-elimina");

                    elimina.setOnAction(event -> {
                        T elemento = getTableRow().getItem();
                        if (elemento != null) {
                            azioneElimina.esegui(elemento);
                        }
                    });
                }


                protected void updateItem(Button item, boolean empty) {
                    super.updateItem(item, empty);

                    if (empty) {
                        setGraphic(null);
                    } else {
                        setGraphic(elimina);
                    }
                }
            };
        });
    }

    public static <T> void configuraColonnaModifica(TableColumn<T, Button> colonna, AzioneRiga<T> azioneElimina) {

        colonna.setCellFactory(colonnaElimina -> {
            return new TableCell<T, Button>() {
                Button elimina = new Button("Modifica");

                {
                    elimina.getStyleClass().add("bottone-modifica");

                    elimina.setOnAction(event -> {
                        T elemento = getTableRow().getItem();
                        if (elemento != null) {
                            azioneElimina.esegui(elemento);
                        }
                    });
                }


                protected void updateItem(Button item, boolean empty) {
                    super.updateItem(item, empty);

                    if (empty) {
                        setGraphic(null);
                    } else {
                        setGraphic(elimina);
                    }
                }
            };
        });
    }
}







