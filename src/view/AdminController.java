package view;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.transform.Scale;


public class AdminController {

    @FXML private AnchorPane anaAnchorPane;
    @FXML private StackPane anaStackPane;
    

    @FXML
    public void initialize() {

        Scale scale = new Scale(1, 1);
        anaAnchorPane.getTransforms().add(scale);

        anaStackPane.widthProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(scale));
    }


    private void olcekGuncelle(Scale scale) {

        double yeniGenislikOrani = anaStackPane.getWidth() / 1280;
        double yeniYukseklikOrani = anaStackPane.getHeight() / 720;

        double genelOran = Math.min(yeniGenislikOrani, yeniYukseklikOrani);

        scale.setX(genelOran);
        scale.setY(genelOran);

        double yatayBosluk = anaStackPane.getWidth() - (1280 * genelOran);
        double dikeyBosluk = anaStackPane.getHeight() - (720 * genelOran);

        anaAnchorPane.setTranslateX(yatayBosluk / 2);
        anaAnchorPane.setTranslateY(dikeyBosluk / 2);
    }
}
