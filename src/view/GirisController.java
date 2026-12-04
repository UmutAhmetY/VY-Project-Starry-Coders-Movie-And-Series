package view;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.AudioClip;
import javafx.scene.transform.Scale;
import javafx.util.Duration;
import model.NormalKullanici;
import persistence.KullaniciDosyaIslemleri;

public class GirisController {

    NormalKullanici k = new NormalKullanici();
    private final AudioClip uygulamaAcilisSesi = new AudioClip(getClass().getResource("/view/sounds/acilis.wav").toExternalForm());
    private final AudioClip girisYapmaSesi = new AudioClip(getClass().getResource("/view/sounds/giris_yap.wav").toExternalForm());
    private final AudioClip bildirimBasariSesi = new AudioClip(getClass().getResource("/view/sounds/basarili.wav").toExternalForm());
    @FXML private StackPane acilisStackPane;
    @FXML private Label basariBildirimiLabel;
    @FXML private StackPane anaStackPane;
    @FXML private Pane anaAnchorPane;
    @FXML private HBox ustSeritHBox;
    @FXML private HBox altSeritHBox;
    @FXML private TextField kullaniciAdiTextField;
    @FXML private PasswordField sifrePasswordField;
    @FXML private Button girisYapBtn;
    @FXML private Button kayitOlBtn;
    @FXML private Label girisEkraniAnaLabel;
    @FXML private Button hesapOlusturBtn;
    @FXML private HBox bildirimHBox;
    @FXML private PasswordField sifreDogrulamaPasswordField;
    @FXML private Button kayitBilgileriBtn;


    public void initialize() {
        Scale olcek = new Scale(1, 1);
        anaAnchorPane.getTransforms().add(olcek);


        bildirimHBox.setManaged(false);
        acilisStackPane.setVisible(true);
        PauseTransition bekleme = new PauseTransition(Duration.seconds(3));
        FadeTransition kaybolma = new FadeTransition(Duration.seconds(1.3), acilisStackPane);

        kaybolma.setFromValue(1);
        kaybolma.setToValue(0);

        kaybolma.setOnFinished(e -> {acilisStackPane.setVisible(false);acilisStackPane.setManaged(false);});
        SequentialTransition animasyon = new SequentialTransition(bekleme, kaybolma);
        animasyon.play();
        uygulamaAcilisSesi.play();

        seritKaydir(altSeritHBox, -1779.6, -150, 20);
        seritKaydir(ustSeritHBox, -150, -1779.6, 20);
        anaStackPane.widthProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(olcek));
        anaStackPane.heightProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(olcek));

        butonEfekti(girisYapBtn);
        butonEfekti(kayitOlBtn);
        butonEfekti(hesapOlusturBtn);
        hesapOlusturBtn.setManaged(false);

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

    @FXML
    private void kayıtOlTiklandi() {
        girisEkraniAnaLabel.setText(" Kayıt Ol");
        kullaniciAdiTextField.clear();
        sifrePasswordField.clear();
        sifreDogrulamaPasswordField.setManaged(true);

        girisYapBtn.setVisible(false);
        girisYapBtn.setManaged(false);
        kayitOlBtn.setVisible(false);
        kayitOlBtn.setManaged(false);
        hesapOlusturBtn.setVisible(true);
        hesapOlusturBtn.setManaged(true);
        kayitBilgileriBtn.setVisible(true);
        kayitBilgileriBtn.setManaged(true);
    }

    @FXML
    private void hesapOlusturTiklandi() {
        

        if (k.setKullaniciAdi(kullaniciAdiTextField.getText()) == true && k.setKullaniciAdi(sifrePasswordField.getText()) == true && sifreDogrulamaPasswordField.getText().equals(sifrePasswordField.getText())) {
            KullaniciDosyaIslemleri.txtDosyasinaNormalKullaniciKaydet(kullaniciAdiTextField.getText(), sifrePasswordField.getText());

            bildirimGoster("Hesap Oluşturma Başarılı!", "#2ecc71");
            bildirimBasariSesi.play();
            kullaniciAdiTextField.clear();
            sifrePasswordField.clear();
            girisYapBtn.setVisible(true);
            girisYapBtn.setManaged(true);
            kayitOlBtn.setVisible(true);
            kayitOlBtn.setManaged(true);
            hesapOlusturBtn.setVisible(false);
            hesapOlusturBtn.setManaged(false);
            sifreDogrulamaPasswordField.setVisible(false);
            sifreDogrulamaPasswordField.setManaged(false);
            girisEkraniAnaLabel.setText("Giriş Yap");
        }
        else {
            bildirimGoster("Hesap Oluşturma Başarısız. Daha Fazla Bilgi İçin\nKullanıcı Adı Kurallarımızı İnceleyin.", "#d24133;");
            kullaniciAdiTextField.clear();
            sifrePasswordField.clear();
            sifreDogrulamaPasswordField.clear();
        }
    }

    @FXML
    private void girisYapTiklandi() {
        girisYapmaSesi.play();
    }

    private void bildirimGoster(String mesaj, String renk) {
        String normalStil = "-fx-text-fill: white; -fx-padding: 10 20; -fx-background-radius: 8; -fx-font-weight: bold;";
        basariBildirimiLabel.setText(mesaj);
        basariBildirimiLabel.setStyle(normalStil+" -fx-background-color: "+renk+";");
        basariBildirimiLabel.setLayoutX(anaAnchorPane.getWidth()/2 - (basariBildirimiLabel.getWidth()/2));
        bildirimHBox.setManaged(true);
        basariBildirimiLabel.setVisible(true);

        PauseTransition bekleme = new PauseTransition(Duration.seconds(3));
        FadeTransition kaybolma = new FadeTransition(Duration.seconds(0.6), basariBildirimiLabel);

        kaybolma.setFromValue(1);
        kaybolma.setToValue(0);

        SequentialTransition animasyon = new SequentialTransition(bekleme, kaybolma);
        animasyon.play();

        animasyon.setOnFinished(e -> {bildirimHBox.setManaged(false);basariBildirimiLabel.setVisible(false);});

    }


    

}
