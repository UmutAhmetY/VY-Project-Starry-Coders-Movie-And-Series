package view;

import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.transform.Scale;
import javafx.util.Duration;

public class GirisController {
    
    @FXML private StackPane anaStackPane;
    @FXML private Pane anaAnchorPane;
    @FXML private HBox ustSeritHBox;
    @FXML private HBox altSeritHBox;
    @FXML private TextField kullaniciAdiTextField;
    @FXML private PasswordField sifrePasswordField;
    @FXML private Button girisYapBtn;
    @FXML private Button kayitOlBtn;


    public void initialize() {
        Scale olcek = new Scale(1, 1);
        anaAnchorPane.getTransforms().add(olcek);


        seritKaydir(altSeritHBox, -1779.6, -150, 20);
        seritKaydir(ustSeritHBox, -150, -1779.6, 20);
        anaStackPane.widthProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(olcek));
        anaStackPane.heightProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(olcek));

        butonEfekti(girisYapBtn);
        butonEfekti(kayitOlBtn);

    }

    private void seritKaydir(HBox serit, double baslangicX, double bitisX, double sureSaniye) { 
        TranslateTransition transition = new TranslateTransition(Duration.seconds(sureSaniye), serit);

        transition.setFromX(baslangicX);
        transition.setToX(bitisX);

        transition.setInterpolator(Interpolator.LINEAR);
        transition.setCycleCount(Animation.INDEFINITE);

        transition.play();
    }


    private void olcekGuncelle(Scale olcek) {
        double yeniGenislikOrani = anaStackPane.getWidth() / 1280;
        double yeniYukseklikOrani = anaStackPane.getHeight() / 720;

        double genelOran = Math.min(yeniGenislikOrani, yeniYukseklikOrani);
        olcek.setX(genelOran);
        olcek.setY(genelOran);

        double yatayBosluk = anaStackPane.getWidth() - (1280*genelOran);
        double dikeyBosluk = anaStackPane.getHeight() - (720*genelOran);

        anaAnchorPane.setTranslateX(yatayBosluk / 2);
        anaAnchorPane.setTranslateY(dikeyBosluk / 2);

    }

    private void butonEfekti(Button buton) {
        String normalStil = "-fx-background-color: #d4af37; -fx-text-fill: #121212; -fx-background-radius: 15; -fx-padding: 8 20 8 20;";
        String hoverStil = "-fx-background-color: #b59224; -fx-text-fill: #121212; -fx-background-radius: 20; -fx-padding: 8 20 8 20; -fx-cursor: hand;";
        String basmaStil = "-fx-background-color: #8f7118; -fx-text-fill: #121212; -fx-background-radius: 20; -fx-padding: 8 20 8 20; -fx-cursor: hand;";

        buton.setOnMouseEntered(e -> buton.setStyle(hoverStil));
        buton.setOnMouseExited(e -> buton.setStyle(normalStil));
        buton.setOnMousePressed(e -> buton.setStyle(basmaStil));
        buton.setOnMouseReleased(e -> buton.setStyle(hoverStil));

    }

    

}
