package view;


import java.io.IOException;
import javafx.util.Duration;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import model.Dizi;
import model.Icerik;
import model.Film;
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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.chart.PieChart;

public class KullaniciController {

    private Kullanici kullanici;
    private DosyaIslemleri dosyaIslemleri = new DosyaIslemleri("icerikler.txt");
    private final Dizi dizi1 = new Dizi(80, 100, "Breaking Bad", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 10,
            3, 10);
    private final Film film1 = new Film(001, 120, "Interstellar", IcerikTuru.BILIM_KURGU);

    @FXML
    private Pane izlemeOrani;
    @FXML
    private Pane diziOraniArkaPlan;
    @FXML
    private StackPane filmOraniArkaPlan;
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
    @FXML
    private Button seciliButton;
    @FXML
    private PieChart durumPieChart;
    @FXML
    private Label iceriklerinIzlenmeOraniLabel;
    @FXML
    private Label toplamIcerikLabel;
    @FXML
    private Label diziIzlemeOraniLabel;
    @FXML
    private Label filmIzlemeOraniLabel;
    @FXML
    private Pane diziIzlemeOrani;
    @FXML
    private Pane filmIzlemeOrani;
    @FXML
    private Rectangle izlemeOraniRectangle;
    @FXML
    private Rectangle diziIzlemeOraniRectangle;
    @FXML
    private Rectangle filmIzlemeOraniRectangle;

    @FXML
    public void initialize() {

        seciliButton = anaSayfaBtn;
        anaScrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        Platform.runLater(() -> {
            Node viewport = anaScrollPane.lookup(".viewport");
            if (viewport != null)
                viewport.setStyle("-fx-background-color: transparent;");
        });

        solMenuVBox.widthProperty().addListener((obs, eski, yeni) -> bildirimHBox.setTranslateX(-(yeni.doubleValue() / 2.0)));

        izlemeOraniArkaPlan.widthProperty().addListener((obs, eski, yeni) -> {anaSayfadakiIcerikSayilariniGosterenBarlariGuncelle(yeni.doubleValue());});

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
        kullanicininIzlemeListesiniAyarla();
        sahneyiAyarla();
    }

    public void kullanicininIzlemeListesiniAyarla() {
        kullanici.getIzlemePlani().setIcerikListesi(dosyaIslemleri.okumaYap(kullanici.getKullaniciAdi()));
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

        daireGrafiginiAyarla();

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

    private void daireGrafiginiAyarla() {
        Icerik[] liste = kullanici.getIzlemePlani().getAktifIcerikler();

        int izlendi = 0, izleniyor = 0, izlenmedi = 0;

        for (Icerik icerik : liste) {
            
            if (icerik == null)
                continue;

            if (icerik.getIzlemeDurumu() == IzlemeDurumu.IZLENDI)
                izlendi++;
            else if (icerik.getIzlemeDurumu() == IzlemeDurumu.IZLENIYOR)
                izleniyor++;
            else if (icerik.getIzlemeDurumu() == IzlemeDurumu.IZLENMEDI)
                izlenmedi++;

        }

        ObservableList<PieChart.Data> veriler = FXCollections.observableArrayList(
            new PieChart.Data("İzlendi ("+izlendi+")", izlendi),
            new PieChart.Data("İzleniyor ("+izleniyor+")", izleniyor),
            new PieChart.Data("İzlenmedi ("+izlenmedi+")", izlenmedi)
        );

        durumPieChart.setData(veriler);
    }


    private void anaSayfadakiIcerikSayilariniGosterenBarlariGuncelle(double yeni) {
        double izlenenIcerik = 0;
        double izlenenDizi = 0;
        double izlenenFilm = 0;
        int toplamDizi = 0;
        int toplamIcerik = 0;
        int toplamFilm = 0;

        Icerik[] liste = kullanici.getIzlemePlani().getAktifIcerikler();
        for (Icerik icerik : liste) {
            toplamIcerik++;

            if (icerik instanceof Dizi)
                if (icerik.getIzlemeDurumu() == IzlemeDurumu.IZLENDI) {
                    izlenenDizi++;
                    izlenenIcerik++;
                }
                toplamDizi++;

            if (icerik instanceof Film)
                if (icerik.getIzlemeDurumu() == IzlemeDurumu.IZLENDI) {
                    izlenenFilm++;
                    izlenenIcerik++;
                }
                toplamFilm++;
        }


        double toplamIceriklerinIzlenmeOrani = (toplamIcerik == 0) ? 0 : (double)izlenenIcerik/(double)toplamIcerik;
        double dizilerinIzlenmeOrani = (toplamDizi == 0) ? 0 : (double) izlenenDizi/(double)toplamDizi;
        double filmlerinIzlenmeOrani = (toplamFilm == 0) ? 0 : (double) izlenenFilm/(double)toplamFilm;
        toplamIcerikLabel.setText("İzleme Listenizde "+toplamIcerik+" İçerik Var");
        iceriklerinIzlenmeOraniLabel.setText("İçeriklerin İzlenme Oranı: %"+(int)toplamIceriklerinIzlenmeOrani*100);
        diziIzlemeOraniLabel.setText("Dizilerin İzlenme Oranı: %"+(int)izlenenDizi*100);
        filmIzlemeOraniLabel.setText("Filmlerin İzlenme Oranı: %"+(int)izlenenFilm*100);
        izlemeOraniRectangle.setWidth(toplamIceriklerinIzlenmeOrani*yeni);
        diziIzlemeOraniRectangle.setWidth(dizilerinIzlenmeOrani*yeni);
        filmIzlemeOraniRectangle.setWidth(filmlerinIzlenmeOrani*yeni);
    }

    @FXML
    private void anaEkranListele() {

    }

    @FXML
    private void planimListele() {
        Icerik[] kullanicininIcerikListesi = kullanici.getIzlemePlani().getAktifIcerikler();
        for (Icerik icerik : kullanicininIcerikListesi) {
            System.out.println(icerik.getAd());
        }
    }

    @FXML
    private void icerikAra() {
        kullanici.getIzlemePlani().icerikEkle(dizi1);
        kullanici.getIzlemePlani().icerikEkle(film1);
        System.out.println(dosyaIslemleri.kayitYap(kullanici.getKullaniciAdi(), kullanici.getIzlemePlani().getAktifIcerikler()));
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