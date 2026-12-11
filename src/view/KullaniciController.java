package view;

import java.io.IOException;
import java.util.Random;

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
import service.IcerikFiltre;
import service.IcerikFiltre.IcerikTipi;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    private final Dizi dizi1 = new Dizi(1, 100, "Breaking Bad", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 10,
            0, 10);
    private final Film film1 = new Film(2, 120, "Interstellar", IcerikTuru.BILIM_KURGU);
    @SuppressWarnings("unused")
    private final Dizi dizi2 = new Dizi(3, 160, "12 Maymun", IcerikTuru.BILIM_KURGU, IzlemeDurumu.IZLENMEDI, 40, 0, 4);
    @SuppressWarnings("unused")
    private final Film film2 = new Film(4, 200, "Esaretin Bedeli", IcerikTuru.DRAM);
    @SuppressWarnings("unused")
    private final Film film3 = new Film(5, 200, "Fight Club", IcerikTuru.AKSIYON);
    @SuppressWarnings("unused")
    private final Dizi dizi3 = new Dizi(6, 180, "Game of Thrones", IcerikTuru.DRAM, IzlemeDurumu.IZLENMEDI, 15, 0, 12);
    @SuppressWarnings("unused")
    private final Film film4 = new Film(7, 300, "The Godfather", IcerikTuru.AKSIYON);
    @SuppressWarnings("unused")
    private final Film film5 = new Film(8, 120, "Inception", IcerikTuru.AKSIYON);
    @SuppressWarnings("unused")
    private final Dizi dizi4 = new Dizi(9, 500, "Prison Break", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 10, 0, 50);
    @SuppressWarnings("unused")
    private final Dizi dizi5 = new Dizi(10, 360, "Stranger Things", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 20, 0,
            18);
    @SuppressWarnings("unused")
    private final Dizi dizi6 = new Dizi(11, 600, "The Office", IcerikTuru.KOMEDI, IzlemeDurumu.IZLENMEDI, 10, 0, 60);
    @SuppressWarnings("unused")
    private final Film film6 = new Film(12, 200, "Your Name", IcerikTuru.BILIM_KURGU);

    @FXML
    private VBox planimFiltrelemeVBox;
    @FXML
    private ImageView izlemeyeDevamEt1;
    @FXML
    private ImageView izlemeyeDevamEt2;
    @FXML
    private ImageView izlemeyeDevamEt3;
    @FXML
    private ImageView izlemeyeDevamEt4;
    @FXML
    private HBox anaSayfaIcerikveDurumDagilimi;
    @FXML
    private VBox anaSayfaIzlemeyeDevamEt;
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
    private VBox filtrelenenSonuclariIcerenVBox;
    @FXML
    private ComboBox<String> siralaComboBox;
    @FXML
    private ComboBox<String> izlemeDurumuComboBox;
    @FXML
    private ComboBox<String> icerikTuruComboBox;

    @FXML
    public void initialize() {

        siralaComboBox.getItems().addAll("Sırala", "İsme Göre (A-Z)", "Süreye Göre");
        izlemeDurumuComboBox.getItems().addAll("İzleme Durumu", "İzlendi", "İzleniyor", "İzlenmedi");
        icerikTuruComboBox.getItems().addAll("İçerik Türü", "Aksiyon", "Bilim Kurgu", "Dram", "Komedi", "Korku",
                "Gerilim");

        seciliButton = anaSayfaBtn;
        anaScrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        anaSayfaGorunurlugunuAyarla(true);
        planimGorunurlugunuAyarla(false);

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

        kullanicininIzlemeListesiniAyarla();
        daireGrafiginiAyarla();
        anaSayfadakiIcerikSayilariniGosterenBarlariGuncelle();
        izlemeyeDevamEtAyarla();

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

        int aksiyon = 0;
        int bilim_kurgu = 0;
        int dram = 0;
        int komedi = 0;
        int korku = 0;
        int gerilim = 0;

        for (Icerik icerik : liste) {

            if (icerik == null)
                continue;

            if (icerik.getTur() == IcerikTuru.AKSIYON)
                aksiyon++;
            else if (icerik.getTur() == IcerikTuru.BILIM_KURGU)
                bilim_kurgu++;
            else if (icerik.getTur() == IcerikTuru.KOMEDI)
                komedi++;
            else if (icerik.getTur() == IcerikTuru.KORKU)
                korku++;
            else if (icerik.getTur() == IcerikTuru.DRAM)
                dram++;
            else if (icerik.getTur() == IcerikTuru.GERILIM)
                gerilim++;

        }

        ObservableList<PieChart.Data> veriler = FXCollections.observableArrayList(
                new PieChart.Data("Aksiyon " + aksiyon, aksiyon),
                new PieChart.Data("Bilim Kurgu " + bilim_kurgu, bilim_kurgu),
                new PieChart.Data("Komedi " + komedi, komedi),
                new PieChart.Data("Korku " + korku, korku),
                new PieChart.Data("Dram " + dram, dram),
                new PieChart.Data("Gerilim " + gerilim, gerilim));

        durumPieChart.setData(veriler);
    }

    private void anaSayfadakiIcerikSayilariniGosterenBarlariGuncelle() {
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

        double toplamIceriklerinIzlenmeOrani = (toplamIcerik == 0) ? 0 : (double) izlenenIcerik / (double) toplamIcerik;
        double dizilerinIzlenmeOrani = (toplamDizi == 0) ? 0 : (double) izlenenDizi / (double) toplamDizi;
        double filmlerinIzlenmeOrani = (toplamFilm == 0) ? 0 : (double) izlenenFilm / (double) toplamFilm;
        toplamIcerikLabel.setText("İzleme Listenizde " + toplamIcerik + " İçerik Var");
        iceriklerinIzlenmeOraniLabel
                .setText("İçeriklerin İzlenme Oranı: %" + (int) toplamIceriklerinIzlenmeOrani * 100);
        diziIzlemeOraniLabel.setText("Dizilerin İzlenme Oranı: %" + (int) izlenenDizi * 100);
        filmIzlemeOraniLabel.setText("Filmlerin İzlenme Oranı: %" + (int) izlenenFilm * 100);

        Platform.runLater(() -> {

            izlemeOraniRectangle.setWidth(toplamIceriklerinIzlenmeOrani * izlemeOraniArkaPlan.getWidth());
            diziIzlemeOraniRectangle.setWidth(dizilerinIzlenmeOrani * diziIzlemeOrani.getWidth());
            filmIzlemeOraniRectangle.setWidth(filmlerinIzlenmeOrani * filmIzlemeOrani.getWidth());

        });
    }

    private void gorselAyarla(ImageView imageView, Icerik icerik) {

        if (icerik == null) {
            imageView.setImage(null);
            return;
        }

        String formatId = String.format("%03d", icerik.getId());
        String gorselYolu = "/view/images/" + formatId + ".jpg";
        var stream = getClass().getResourceAsStream(gorselYolu);

        if (stream != null) {
            imageView.setImage(new Image(stream));
        } else {
            var varsayilan = getClass().getResourceAsStream("/view/images/varsayilan.jpg");
            if (varsayilan != null) {
                imageView.setImage(new Image(varsayilan));
            }
        }

    }

    private void izlemeyeDevamEtAyarla() {
        Icerik[] devamEdilenDiziler2 = IcerikFiltre.filtrele(kullanici.getIzlemePlani().getAktifIcerikler(),
                IcerikTipi.DIZI, IzlemeDurumu.IZLENIYOR, null, null, 0);

        int dizidekiElemanSayisi = 0;
        for (Icerik icerik : devamEdilenDiziler2) {

            if (icerik == null)
                continue;

            dizidekiElemanSayisi++;
        }
        Icerik[] devamEdilenDiziler = new Icerik[dizidekiElemanSayisi];
        int sayac = 0;

        for (int i = 0; i < devamEdilenDiziler2.length; i++) {
            if (devamEdilenDiziler2[i] == null)
                continue;
            devamEdilenDiziler[sayac] = devamEdilenDiziler2[i];
            sayac++;
        }

        if (dizidekiElemanSayisi <= 4) {

            if (dizidekiElemanSayisi > 0)
                gorselAyarla(izlemeyeDevamEt1, devamEdilenDiziler[0]);
            if (dizidekiElemanSayisi > 1)
                gorselAyarla(izlemeyeDevamEt2, devamEdilenDiziler[1]);
            if (dizidekiElemanSayisi > 2)
                gorselAyarla(izlemeyeDevamEt3, devamEdilenDiziler[2]);
            if (dizidekiElemanSayisi > 3)
                gorselAyarla(izlemeyeDevamEt4, devamEdilenDiziler[3]);
            return;
        }

        int sayi1 = randomSayiSec(dizidekiElemanSayisi);
        int sayi2, sayi3, sayi4;

        while (true) {
            sayi2 = randomSayiSec(dizidekiElemanSayisi);
            if (sayi2 == sayi1)
                continue;
            break;
        }
        while (true) {
            sayi3 = randomSayiSec(dizidekiElemanSayisi);
            if (sayi3 == sayi2 || sayi3 == sayi1)
                continue;
            break;
        }
        while (true) {
            sayi4 = randomSayiSec(dizidekiElemanSayisi);
            if (sayi4 == sayi3 || sayi4 == sayi2 || sayi4 == sayi1 || devamEdilenDiziler[sayi4] == null)
                continue;
            break;
        }

        gorselAyarla(izlemeyeDevamEt1, devamEdilenDiziler[sayi1]);
        gorselAyarla(izlemeyeDevamEt2, devamEdilenDiziler[sayi2]);
        gorselAyarla(izlemeyeDevamEt3, devamEdilenDiziler[sayi3]);
        gorselAyarla(izlemeyeDevamEt4, devamEdilenDiziler[sayi4]);

    }

    private int randomSayiSec(int dizidekiElemanSayisi) {

        Random random = new Random();
        int sayi = random.nextInt(dizidekiElemanSayisi);
        return sayi;

    }

    private void anaSayfaGorunurlugunuAyarla(boolean bool) {
        anaSayfaIcerikveDurumDagilimi.setVisible(bool);
        anaSayfaIcerikveDurumDagilimi.setManaged(bool);
        anaSayfaIzlemeyeDevamEt.setVisible(bool);
        anaSayfaIzlemeyeDevamEt.setManaged(bool);
    }

    private void planimGorunurlugunuAyarla(boolean bool) {
        planimFiltrelemeVBox.setManaged(bool);
        planimFiltrelemeVBox.setVisible(bool);
        filtrelenenSonuclariIcerenVBox.setManaged(bool);
        filtrelenenSonuclariIcerenVBox.setVisible(bool);
    }

    @FXML
    private void anaEkranListele() {
        anaSayfaGorunurlugunuAyarla(true);
        planimGorunurlugunuAyarla(false);
    }

    @FXML
    private void planimListele() {
        planimGorunurlugunuAyarla(true);
        anaSayfaGorunurlugunuAyarla(false);

        /*
         * Icerik[] kullanicininIcerikListesi =
         * kullanici.getIzlemePlani().getAktifIcerikler();
         * for (Icerik icerik : kullanicininIcerikListesi) {
         * System.out.println(icerik.getAd());
         * }
         */

    }

    @FXML
    private void icerikAra() {
        anaSayfaGorunurlugunuAyarla(false);
        planimGorunurlugunuAyarla(false);

        /*
         * kullanici.getIzlemePlani().icerikEkle(dizi1);
         * kullanici.getIzlemePlani().icerikEkle(film1);
         * System.out.println(dosyaIslemleri.kayitYap(kullanici.getKullaniciAdi(),
         * kullanici.getIzlemePlani().getAktifIcerikler()));
         * System.out.println(dosyaIslemleri.kayitYap(kullanici.getKullaniciAdi(),
         * kullanici.getIzlemePlani().getAktifIcerikler()));
         */
    }

    @FXML
    private void katalogListele() {
        anaSayfaGorunurlugunuAyarla(false);
        planimGorunurlugunuAyarla(false);
        /*
         * kullanici.getIzlemePlani().icerikGuncelle(dizi1.getId(),
         * IzlemeDurumu.IZLENIYOR);
         * izlemeyeDevamEtAyarla();
         */
    }

    @FXML
    private void adminPaneliListele() {
        anaSayfaGorunurlugunuAyarla(false);
        planimGorunurlugunuAyarla(false);
    }

    @FXML
    private void cikisYapTiklandi(ActionEvent event) {
        bildirimGoster("Çıkış Yapılıyor...", "#0ee812");
        ekranDegistir(event, "/view/GirisEkrani.fxml");
    }

}