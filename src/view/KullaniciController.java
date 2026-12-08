package view;


import java.io.IOException;
import javafx.util.Duration;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import model.Dizi;
import model.IcerikTuru;
import model.IzlemeDurumu;
import model.Kullanici;
import persistence.DosyaIslemleri;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KullaniciController {

    private Kullanici kullanici;
    private DosyaIslemleri dosyaIslemleri = new DosyaIslemleri("icerikler.txt");
    private final Dizi dizi1 = new Dizi(80, 100, "Breaking Bad", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 10,
            3, 10);

    @FXML
    private Pane izlemeOrani;
    @FXML
    private Pane izlemeOraniArkaPlan;
    @FXML
    private BorderPane anaBorderPane;
    @FXML
    private ScrollPane anaScrollPane;
    @FXML
    private Label merhabaLabel;
    @FXML
    private Label ilkHarfiIcerenLabel;
    @FXML
    private Button hesapBtn;
    @FXML
    private Label kullaniciAdiLabel;
    @FXML
    private Label rolLabel;
    @FXML
    private Button anaSayfaBtn;
    @FXML
    private Button icerikAraBtn;
    @FXML
    private Button planimBtn;
    @FXML
    private Button katalogBtn;
    @FXML
    private Button adminPaneliBtn;
    @FXML
    private Button cikisYapBtn;
    @FXML
    private Label bildirimLabel;
    @FXML
    private HBox bildirimHBox;
    @FXML
    private VBox solMenuVBox;
    private Button seciliButton;

    @FXML
    public void initialize() {
        seciliButton = anaSayfaBtn;
        anaScrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        Platform.runLater(() -> {
            Node viewport = anaScrollPane.lookup(".viewport");
            if (viewport != null)
                viewport.setStyle("-fx-background-color: transparent;");
        });

        solMenuVBox.widthProperty()
                .addListener((obs, eski, yeni) -> bildirimHBox.setTranslateX(-(yeni.doubleValue() / 2.0)));

        anaScrollPane.setFocusTraversable(false);

        butonEfektiEkle(icerikAraBtn);
        butonEfektiEkle(anaSayfaBtn);
        butonEfektiEkle(planimBtn);
        butonEfektiEkle(katalogBtn);
        butonEfektiEkle(adminPaneliBtn);
        cikisYapButonEfekti(cikisYapBtn);
    }

    public void setKullanici(Kullanici kullanici) {
        this.kullanici = kullanici;
        sahneyiAyarla();
    }

    private void sahneyiAyarla() {
        merhabaLabel.setText("Merhaba, " + kullanici.getIsim());
        kullaniciAdiLabel.setText(kullanici.getKullaniciAdi());
        ilkHarfiIcerenLabel.setText(kullanici.getIsim().substring(0, 1));
        if (kullanici.getRol().equals("ADMIN"))
            rolLabel.setText("Admin");
        else {
            rolLabel.setText("Üye");
            adminPaneliBtn.setVisible(false);
            adminPaneliBtn.setManaged(false);
        }

    }

    public void ekranDegistir(ActionEvent event, String fxmlYolu) {

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlYolu));
            Parent kok = loader.load();
            Stage pencere = (Stage) ((Node) event.getSource()).getScene().getWindow();

            pencere.setScene(new Scene(kok, 1280, 720));
            pencere.setResizable(true);
            pencere.centerOnScreen();
            pencere.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void bildirimGoster(String mesaj, String renk) {
        String normalStil = "-fx-text-fill: white; -fx-padding: 10 20; -fx-background-radius: 8; -fx-font-weight: bold;";
        bildirimLabel.setText(mesaj);
        bildirimLabel.setStyle(normalStil + " -fx-background-color: " + renk + ";");
        bildirimHBox.setManaged(true);
        bildirimHBox.setVisible(true);
        bildirimLabel.setVisible(true);
        bildirimLabel.setManaged(true);

        PauseTransition bekleme = new PauseTransition(Duration.seconds(4));
        FadeTransition kaybolma = new FadeTransition(Duration.seconds(0.6), bildirimLabel);
        FadeTransition ortayaCikma = new FadeTransition(Duration.seconds(0.3), bildirimLabel);

        ortayaCikma.setFromValue(0);
        ortayaCikma.setToValue(1);
        kaybolma.setFromValue(1);
        kaybolma.setToValue(0);

        SequentialTransition animasyon = new SequentialTransition(ortayaCikma, bekleme, kaybolma);
        animasyon.play();

        animasyon.setOnFinished(e -> {
            bildirimHBox.setManaged(false);
            bildirimHBox.setVisible(false);
            bildirimLabel.setVisible(false);
            bildirimLabel.setManaged(false);
        });

    }

    private void butonEfektiEkle(Button buton) {
        String normalStil = "-fx-background-color: transparent; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: WHITE;";
        String hoverStil = "-fx-background-color: #26004d; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: WHITE;";
        String basisStil = "-fx-background-color: #45008e; -fx-background-radius: 12; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: WHITE;";

        buton.setOnMouseEntered(e -> {
            if (seciliButton != buton)
                buton.setStyle(hoverStil + " -fx-background-radius: 8;");
            if (buton == hesapBtn)
                buton.setStyle(hoverStil + " -fx-background-radius: 12; -fx-font-size: 14px;");
        });

        buton.setOnMouseExited(e -> {
            if (seciliButton != buton)
                buton.setStyle(normalStil + " -fx-background-radius: 8;");
            if (buton == hesapBtn && seciliButton != buton)
                buton.setStyle(hoverStil + " -fx-background-radius: 12; -fx-font-size: 14px;");
        });

        buton.setOnMouseClicked(e -> {

            seciliButton.setStyle(normalStil);
            if (seciliButton == hesapBtn)
                seciliButton.setStyle(hoverStil + "-fx-background-radius: 12; -fx-font-size: 14px;");

            buton.setStyle(basisStil + " -fx-background-radius: 8;");
            if (buton == hesapBtn)
                buton.setStyle(basisStil + " -fx-background-radius: 18; -fx-font-size: 14px;");
            seciliButton = buton;
        });
    }

    private void cikisYapButonEfekti(Button buton) {
        String normalStil = "-fx-background-color: transparent; -fx-border-color: transparent; -fx-text-fill: #625194;";
        String hoverStil = "-fx-background-color: transparent; -fx-border-color: transparent; -fx-text-fill: #625194; -fx-underline: true;";
        buton.setOnMouseEntered(e -> buton.setStyle(hoverStil));
        buton.setOnMouseExited(e -> buton.setStyle(normalStil));
    }

    @FXML
    private void anaEkranListele() {

    }

    @FXML
    private void planimListele() {

    }

    @FXML
    private void icerikAra() {
        kullanici.getIzlemePlani().icerikEkle(dizi1);
        System.out.println(dosyaIslemleri.kayitYap(kullanici.getKullaniciAdi(), kullanici.getIzlemePlani().getAktifIcerikler()));
    }

    @FXML
    private void katalogListele() {

    }

    @FXML
    private void adminPaneliListele() {

    }

    @FXML
    private void cikisYapTiklandi(ActionEvent event) {
        bildirimGoster("Çıkış Yapılıyor...", "#0ee812");
        ekranDegistir(event, "/view/GirisEkrani.fxml");
    }

}