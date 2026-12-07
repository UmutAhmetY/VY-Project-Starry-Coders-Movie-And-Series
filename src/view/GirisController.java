package view;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.Admin;
import model.Kullanici;
import model.NormalKullanici;
import persistence.KullaniciDosyaIslemleri;

public class GirisController {

    NormalKullanici k = new NormalKullanici();
    private final AudioClip uygulamaAcilisSesi = new AudioClip(getClass().getResource("/view/sounds/acilis.wav").toExternalForm());
    private final AudioClip ekranlarArasiGecisSesi = new AudioClip(getClass().getResource("/view/sounds/ekranlar_arasi_gecis.wav").toExternalForm());
    private final AudioClip bildirimBasariSesi = new AudioClip(getClass().getResource("/view/sounds/basarili.wav").toExternalForm());
    @FXML private TextField isimTextField;
    @FXML private VBox hesapOlusturVBox;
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
    @FXML private Button zatenHesabinVarMiBtn;


    public void initialize() {
        Scale olcek = new Scale(1, 1);
        anaAnchorPane.getTransforms().add(olcek);
        
        anaStackPane.widthProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(olcek));
        anaStackPane.heightProperty().addListener((obs, eskiDeger, yeniDeger) -> olcekGuncelle(olcek));

        Tooltip tooltip = new Tooltip(
            "Kayıt Şartları:\n"+
            "- Kullanıcı adı boşluk, türkçe karakter ve özel karakter içeremez.\n"+
            "- Kullanıcı adı benzersiz olmalıdır.\n"+
            "- Kullanıcı adı en az 4, en fazla 15 karakter olmalıdır.\n"+
            "- Şifre en az 6 karakter olmalıdır.\n"
        );

        tooltip.setShowDelay(Duration.millis(200));
        tooltip.setShowDuration(Duration.seconds(10));
        tooltip.setStyle(
                "-fx-background-color: #303030; " +
                        "-fx-text-fill: #f8f8f2; " +
                        "-fx-font-size: 15px; " +
                        "-fx-padding: 8 12; " +
                        "-fx-background-radius: 6; " +
                        "-fx-border-color: #7711d6;" +
                        "-fx-border-radius: 6;");

        kayitBilgileriBtn.setTooltip(tooltip);

        bildirimHBox.setManaged(false);
        acilisStackPane.setVisible(true);
        PauseTransition bekleme = new PauseTransition(Duration.seconds(3));
        FadeTransition kaybolma = new FadeTransition(Duration.seconds(1.5), acilisStackPane);

        kaybolma.setFromValue(1);
        kaybolma.setToValue(0);

        kaybolma.setOnFinished(e -> {
            acilisStackPane.setVisible(false);
            acilisStackPane.setManaged(false);
        });
        SequentialTransition animasyon = new SequentialTransition(bekleme, kaybolma);
        animasyon.play();
        uygulamaAcilisSesi.play();

        seritKaydir(altSeritHBox, -1779.6, -150, 20);
        seritKaydir(ustSeritHBox, -150, -1779.6, 20);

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

        double yatayBosluk = anaStackPane.getWidth() - (1280 * genelOran);
        double dikeyBosluk = anaStackPane.getHeight() - (720 * genelOran);

        anaAnchorPane.setTranslateX(yatayBosluk / 2);
        anaAnchorPane.setTranslateY(dikeyBosluk / 2);

    }

    private void butonEfekti(Button buton) {
        String normalStil = "-fx-background-color: #7711d6; -fx-text-fill: #121212; -fx-background-radius: 15; -fx-font-weight: bold; -fx-padding: 8 20 8 20;";
        String hoverStil = "-fx-background-color: #4f0a8f; -fx-text-fill: #121212; -fx-background-radius: 20; -fx-font-weight: bold; -fx-padding: 8 20 8 20; -fx-cursor: hand;";
        String basmaStil = "-fx-background-color: #300757; -fx-text-fill: #121212; -fx-background-radius: 20; -fx-font-weight: bold; -fx-padding: 8 20 8 20; -fx-cursor: hand;";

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
        hesapOlusturVBox.setManaged(true);
        hesapOlusturVBox.setVisible(true);
        isimTextField.setVisible(true);
        isimTextField.setManaged(true);
        sifreDogrulamaPasswordField.setManaged(true);
        sifreDogrulamaPasswordField.setVisible(true);

        girisYapBtn.setVisible(false);
        girisYapBtn.setManaged(false);
        kayitOlBtn.setVisible(false);
        kayitOlBtn.setManaged(false);
        hesapOlusturBtn.setVisible(true);
        hesapOlusturBtn.setManaged(true);
        zatenHesabinVarMiBtn.setVisible(true);
        zatenHesabinVarMiBtn.setManaged(true);
    }

    @FXML
    private void zatenHesabinVarMiTiklandi() {
        girisEkraniAnaLabel.setText("Giriş Yap");
        kullaniciAdiTextField.clear();
        sifrePasswordField.clear();
        hesapOlusturVBox.setVisible(false);
        hesapOlusturVBox.setManaged(false);
        isimTextField.setVisible(false);
        isimTextField.setManaged(false);
        sifreDogrulamaPasswordField.setManaged(false);
        sifreDogrulamaPasswordField.setVisible(false);

        girisYapBtn.setVisible(true);
        girisYapBtn.setManaged(true);
        kayitOlBtn.setVisible(true);
        kayitOlBtn.setManaged(true);
        hesapOlusturBtn.setVisible(false);
        hesapOlusturBtn.setManaged(false);
        zatenHesabinVarMiBtn.setVisible(false);
        zatenHesabinVarMiBtn.setManaged(false);
    }

    @FXML
    private void hesapOlusturTiklandi() {
        

        if (k.setKullaniciAdi(kullaniciAdiTextField.getText()) == true && k.setKullaniciAdi(sifrePasswordField.getText()) == true && sifreDogrulamaPasswordField.getText().equals(sifrePasswordField.getText()) && KullaniciDosyaIslemleri.buKullaniciAdindaBiriVarMi(kullaniciAdiTextField.getText()) == false && kullaniciAdiTextField.getText().matches("^[a-zA-Z0-9_]+$")) {
            KullaniciDosyaIslemleri.txtDosyasinaNormalKullaniciKaydet(isimTextField.getText().trim(), kullaniciAdiTextField.getText(), sifrePasswordField.getText());

            bildirimGoster("Hesap Oluşturma Başarılı!", "#2ecc71");
            bildirimBasariSesi.play();
            kullaniciAdiTextField.clear();
            sifrePasswordField.clear();
            isimTextField.setVisible(false);
            isimTextField.setManaged(false);
            hesapOlusturVBox.setManaged(false);
            hesapOlusturVBox.setVisible(false);
            girisYapBtn.setVisible(true);
            girisYapBtn.setManaged(true);
            kayitOlBtn.setVisible(true);
            kayitOlBtn.setManaged(true);
            hesapOlusturBtn.setVisible(false);
            hesapOlusturBtn.setManaged(false);
            sifreDogrulamaPasswordField.setVisible(false);
            sifreDogrulamaPasswordField.setManaged(false);
            zatenHesabinVarMiBtn.setVisible(false);
            zatenHesabinVarMiBtn.setManaged(false);
            girisEkraniAnaLabel.setText("Giriş Yap");
        } else {
            bildirimGoster(
                    "Hesap Oluşturma Başarısız. Daha Fazla Bilgi İçin\nKullanıcı Adı Kurallarımızı (\"?\") İnceleyin.",
                    "#d24133;");
            kullaniciAdiTextField.clear();
            sifrePasswordField.clear();
            sifreDogrulamaPasswordField.clear();
        }
    }

    @FXML
    private void girisYapTiklandi(ActionEvent event) {

        File dosya = new File(KullaniciDosyaIslemleri.getDOSYA_YOLU());

        if (!(dosya.exists())) {
            bildirimGoster("Sunucularda bir sorun var. Daha sonra tekrar deneyiniz.", "#ec2b21");
            return;
        }

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya))) {

            String satir;
            while ((satir = okuyucu.readLine()) != null) {

                if (satir.trim().isEmpty())
                    continue;

                String[] parcalar = satir.split(";");

                String rol = parcalar[0].trim();
                String isim = parcalar[1].trim();
                String kullaniciAdi = parcalar[2].trim();
                String sifre = parcalar[3].trim();

                if ((kullaniciAdi.equals(kullaniciAdiTextField.getText())) && sifre.equals(sifrePasswordField.getText())) {

                    ekranlarArasiGecisSesi.play();
                    bildirimGoster("Giriş başarılı, yönlendiriliyorsunuz...", "#2be02e");

                    
                    acilisStackPane.setManaged(true);
                    acilisStackPane.setVisible(true);
                    FadeTransition ortayaCikis = new FadeTransition(Duration.seconds(1.5), acilisStackPane);
                    PauseTransition bekleme = new PauseTransition(Duration.seconds(3));

                    ortayaCikis.setFromValue(0);
                    ortayaCikis.setToValue(1);

                    SequentialTransition animasyon = new SequentialTransition(ortayaCikis, bekleme);
                    animasyon.play();

                    animasyon.setOnFinished( e -> {
                        if (rol.equals("ADMIN")) {
                            Admin admin = new Admin(rol, isim, kullaniciAdi, sifre);
                            ekranDegistir(event, "/view/KullaniciPaneli.fxml", admin);
                        }
                        else {
                            NormalKullanici normalKullanici = new NormalKullanici(rol, isim, kullaniciAdi, sifre);
                            ekranDegistir(event, "/view/KullaniciPaneli.fxml", normalKullanici);
                        }
                    });
                    return;
                }

                
            }
            
            bildirimGoster("Kullanıcı adı veya şifre yanlış.", "#e51b1b");
            return;
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void ekranDegistir(ActionEvent event, String fxmlYolu, Kullanici kullanici) {

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlYolu));
            Parent kok = loader.load();
            KullaniciController hedefController = loader.getController();
            
            
            Stage pencere = (Stage) ((Node) event.getSource()).getScene().getWindow();
            hedefController.setKullanici(kullanici);
            pencere.setScene(new Scene(kok));
            pencere.centerOnScreen();
            pencere.show();
            

        } catch (IOException e) {
            e.printStackTrace();
            bildirimGoster("Ekran yüklenirken bir hata oluştu.", "#ec1212");
        }

    }

    private void bildirimGoster(String mesaj, String renk) {
        String normalStil = "-fx-text-fill: white; -fx-padding: 10 20; -fx-background-radius: 8; -fx-font-weight: bold;";
        basariBildirimiLabel.setText(mesaj);
        basariBildirimiLabel.setStyle(normalStil + " -fx-background-color: " + renk + ";");
        basariBildirimiLabel.setLayoutX(anaAnchorPane.getWidth() / 2 - (basariBildirimiLabel.getWidth() / 2));
        bildirimHBox.setManaged(true);
        basariBildirimiLabel.setVisible(true);

        PauseTransition bekleme = new PauseTransition(Duration.seconds(3));
        FadeTransition kaybolma = new FadeTransition(Duration.seconds(0.6), basariBildirimiLabel);

        kaybolma.setFromValue(1);
        kaybolma.setToValue(0);

        SequentialTransition animasyon = new SequentialTransition(bekleme, kaybolma);
        animasyon.play();

        animasyon.setOnFinished(e -> {
            bildirimHBox.setManaged(false);
            basariBildirimiLabel.setVisible(false);
        });

    }

}
