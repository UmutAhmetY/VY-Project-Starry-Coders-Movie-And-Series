package view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;
import model.Dizi;
import model.Film;
import model.Icerik;
import model.IcerikTuru;
import model.IzlemeDurumu;
import model.Kullanici;
import persistence.DosyaIslemleri;
import persistence.KullaniciDosyaIslemleri;
import service.IcerikFiltre;
import service.IcerikFiltre.IcerikTipi;
import service.IzlemePlani;

public class KullaniciController {

    //sabitler
    private static final String ICERIK_DOSYASI = "icerikler.txt";

    private static final String BASARI_RENGI = "#2ecc71";
    private static final String HATA_RENGI = "#e12817";
    private static final String UYARI_RENGI = "#e69b00";

    private static final String MENU_NORMAL = "-fx-background-color: transparent; -fx-background-radius: 8; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: white;";
    private static final String MENU_HOVER = "-fx-background-color: #26004d; -fx-background-radius: 8; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: white;";
    private static final String MENU_SECILI = "-fx-background-color: #45008e; -fx-background-radius: 8; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: white;";

    private static final String KART_STIL = "-fx-background-color: #1f1f23; -fx-border-color: #7711d6; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 12;";
    private static final String COMBO_STIL = "-fx-background-color: #38323b; -fx-text-base-color: WHITE; -fx-border-color: #7711d6; -fx-border-width: 2px; -fx-border-radius: 10; -fx-background-radius: 10;";
    private static final String BUTON_STIL = "-fx-background-color: #7711d6; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-cursor: hand;";
    private static final String KUCUK_BUTON_STIL = "-fx-background-color: #45008e; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;";
    private static final String TEHLIKE_BUTON_STIL = "-fx-background-color: #b3261e; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-cursor: hand;";
    private static final String PASIF_YAZI_STIL = "-fx-text-fill: #a1a1aa; -fx-font-weight: bold;";

    private static final String TUM_TURLER = "Tüm Türler";
    private static final String TUMU = "Tümü";

    private enum Sayfa {
        ANA_SAYFA, PLANIM, ICERIK_ARA, KATALOG, ADMIN
    }

    private enum Karar {
        KAYDET, KAYDETME, IPTAL
    }

    private enum KartModu {
        PLAN, KATALOG, ADMIN_KATALOG
    }

    private Kullanici kullanici;
    private final DosyaIslemleri dosyaIslemleri = new DosyaIslemleri(ICERIK_DOSYASI);
    private Icerik[] katalog = new Icerik[0];
    private boolean planKaydedilebilir = true;
    private boolean katalogKaydedilebilir = true;

    // Ana sayfa yalnızca kayitloı planı gösterir plan üzerindeki değişiklikler kaydete basılana kadar bekler
    private Icerik[] kayitliPlan = new Icerik[0];
    private boolean degisiklikVar = false;

    private Sayfa aktifSayfa = Sayfa.ANA_SAYFA;
    private Button seciliButton;
    private SequentialTransition aktifBildirim;
    private final Random random = new Random();

    private final DoubleProperty izlemeOraniDegeri = new SimpleDoubleProperty(0);
    private final DoubleProperty diziOraniDegeri = new SimpleDoubleProperty(0);
    private final DoubleProperty filmOraniDegeri = new SimpleDoubleProperty(0);

    //FXML alanları
    @FXML private BorderPane anaBorderPane;
    @FXML private ScrollPane anaScrollPane;
    @FXML private Label merhabaLabel;

    // sol menü
    @FXML private Button anaSayfaBtn;
    @FXML private Button planimBtn;
    @FXML private Button icerikAraBtn;
    @FXML private Button katalogBtn;
    @FXML private Button adminPaneliBtn;
    @FXML private Button hesapBtn;
    @FXML private Button cikisYapBtn;
    @FXML private Label ilkHarfiIcerenLabel;
    @FXML private Label kullaniciAdiLabel;
    @FXML private Label rolLabel;

    // bildirim
    @FXML private HBox bildirimHBox;
    @FXML private Label bildirimLabel;

    // ana sayfa
    @FXML private HBox anaSayfaIcerikveDurumDagilimi;
    @FXML private VBox anaSayfaIzlemeyeDevamEt;
    @FXML private Label toplamIcerikLabel;
    @FXML private Label iceriklerinIzlenmeOraniLabel;
    @FXML private Label diziIzlemeOraniLabel;
    @FXML private Label filmIzlemeOraniLabel;
    @FXML private StackPane izlemeOraniArkaPlan;
    @FXML private StackPane diziOraniArkaPlan;
    @FXML private StackPane filmOraniArkaPlan;
    @FXML private Rectangle izlemeOraniRectangle;
    @FXML private Rectangle diziIzlemeOraniRectangle;
    @FXML private Rectangle filmIzlemeOraniRectangle;
    @FXML private PieChart durumPieChart;
    @FXML private ImageView izlemeyeDevamEt1;
    @FXML private ImageView izlemeyeDevamEt2;
    @FXML private ImageView izlemeyeDevamEt3;
    @FXML private ImageView izlemeyeDevamEt4;

    // planım
    @FXML private VBox planimFiltrelemeVBox;
    @FXML private VBox filtrelenenSonuclariIcerenVBox;
    @FXML private ComboBox<String> siralaComboBox;
    @FXML private ComboBox<String> izlemeDurumuComboBox;
    @FXML private ComboBox<String> icerikTuruComboBox;
    @FXML private Button planimKaydetBtn;

    // içerik ara
    @FXML private VBox aramaFiltreVBox;
    @FXML private VBox aramaSonuclariVBox;
    @FXML private TextField aramaTextField;
    @FXML private ComboBox<String> aramaTipiComboBox;
    @FXML private ComboBox<String> aramaTuruComboBox;
    @FXML private TextField aramaSureTextField;
    @FXML private Label aramaSonucBilgiLabel;
    @FXML private Button aramaKaydetBtn;

    // katalog
    @FXML private VBox katalogVBox;
    @FXML private VBox katalogListeVBox;
    @FXML private Button katalogKaydetBtn;

    // admin paneli
    @FXML private VBox adminPaneliVBox;
    @FXML private ComboBox<String> adminTurComboBox;
    @FXML private TextField adminAdTextField;
    @FXML private ComboBox<String> adminIcerikTuruComboBox;
    @FXML private TextField adminSureTextField;
    @FXML private TextField adminBolumSureTextField;
    @FXML private TextField adminBolumSayisiTextField;
    @FXML private Button adminEkleBtn;
    @FXML private VBox adminKatalogListeVBox;
    @FXML private VBox adminKullaniciListeVBox;

    //başlatma
    @FXML
    public void initialize() {
        // Barların genişliği arka plan genişliği x oran olarak bağlı (pencere boyutu değişse de doğru kalır)
        izlemeOraniRectangle.widthProperty().bind(izlemeOraniArkaPlan.widthProperty().multiply(izlemeOraniDegeri));
        diziIzlemeOraniRectangle.widthProperty().bind(diziOraniArkaPlan.widthProperty().multiply(diziOraniDegeri));
        filmIzlemeOraniRectangle.widthProperty().bind(filmOraniArkaPlan.widthProperty().multiply(filmOraniDegeri));

        durumPieChart.setAnimated(false);

        // Pencere X ile kapatılırken kaydedilmemiş değişiklik varsa sor
        anaBorderPane.sceneProperty().addListener((obs, eskiSahne, yeniSahne) -> {
            if (yeniSahne != null) {
                yeniSahne.windowProperty().addListener((o, eskiPencere, yeniPencere) -> {
                    if (yeniPencere != null) {
                        pencereKapanisKontroluEkle(yeniPencere);
                    }
                });
                if (yeniSahne.getWindow() != null) {
                    pencereKapanisKontroluEkle(yeniSahne.getWindow());
                }
            }
        });

        planimFiltreleriniHazirla();
        aramaFiltreleriniHazirla();
        adminFormunuHazirla();

        menuEfektiEkle(anaSayfaBtn);
        menuEfektiEkle(planimBtn);
        menuEfektiEkle(icerikAraBtn);
        menuEfektiEkle(katalogBtn);
        menuEfektiEkle(adminPaneliBtn);
        cikisYapButonEfekti(cikisYapBtn);

        seciliButton = anaSayfaBtn;
        anaSayfaBtn.setStyle(MENU_SECILI);
        anaScrollPane.setFocusTraversable(false);
    }

    private void planimFiltreleriniHazirla() {
        siralaComboBox.getItems().addAll("Sırala", "İsme Göre (A-Z)", "Süreye Göre", "Tamamlanma Oranına Göre");
        siralaComboBox.setValue("Sırala");

        izlemeDurumuComboBox.getItems().add("İzleme Durumu");
        for (IzlemeDurumu durum : IzlemeDurumu.values()) {
            izlemeDurumuComboBox.getItems().add(durum.toString());
        }
        izlemeDurumuComboBox.setValue("İzleme Durumu");

        icerikTuruComboBox.getItems().add("İçerik Türü");
        for (IcerikTuru tur : IcerikTuru.values()) {
            icerikTuruComboBox.getItems().add(tur.toString());
        }
        icerikTuruComboBox.setValue("İçerik Türü");

        siralaComboBox.setOnAction(e -> planimListesiniGuncelle());
        izlemeDurumuComboBox.setOnAction(e -> planimListesiniGuncelle());
        icerikTuruComboBox.setOnAction(e -> planimListesiniGuncelle());
    }

    private void aramaFiltreleriniHazirla() {
        aramaTipiComboBox.getItems().add(TUMU);
        for (IcerikTipi tip : IcerikTipi.values()) {
            aramaTipiComboBox.getItems().add(tip.toString());
        }
        aramaTipiComboBox.setValue(TUMU);

        aramaTuruComboBox.getItems().add(TUM_TURLER);
        for (IcerikTuru tur : IcerikTuru.values()) {
            aramaTuruComboBox.getItems().add(tur.toString());
        }
        aramaTuruComboBox.setValue(TUM_TURLER);

        sadeceRakamGirilsin(aramaSureTextField);

        aramaTextField.textProperty().addListener((obs, eski, yeni) -> aramaSonuclariniGuncelle());
        aramaSureTextField.textProperty().addListener((obs, eski, yeni) -> aramaSonuclariniGuncelle());
        aramaTipiComboBox.setOnAction(e -> aramaSonuclariniGuncelle());
        aramaTuruComboBox.setOnAction(e -> aramaSonuclariniGuncelle());
    }

    private void adminFormunuHazirla() {
        adminTurComboBox.getItems().addAll("Film", "Dizi");
        adminTurComboBox.setValue("Film");

        for (IcerikTuru tur : IcerikTuru.values()) {
            adminIcerikTuruComboBox.getItems().add(tur.toString());
        }

        sadeceRakamGirilsin(adminSureTextField);
        sadeceRakamGirilsin(adminBolumSureTextField);
        sadeceRakamGirilsin(adminBolumSayisiTextField);

        adminTurComboBox.setOnAction(e -> adminFormAlanlariniAyarla());
        adminFormAlanlariniAyarla();
    }

    private void adminFormAlanlariniAyarla() {
        boolean dizi = "Dizi".equals(adminTurComboBox.getValue());
        adminSureTextField.setDisable(dizi);
        adminBolumSureTextField.setDisable(!dizi);
        adminBolumSayisiTextField.setDisable(!dizi);
    }

    private void sadeceRakamGirilsin(TextField alan) {
        alan.setTextFormatter(new TextFormatter<String>(degisim -> degisim.getControlNewText().matches("\\d{0,4}") ? degisim : null));
    }

    // Giriş ekranından çağrılır
    public void setKullanici(Kullanici kullanici) {
        this.kullanici = kullanici;
        planiDosyadanYukle();
        katalogYukle();
        sahneyiAyarla();
        sayfaGoster(Sayfa.ANA_SAYFA, anaSayfaBtn);
    }

    private boolean adminMi() {
        return kullanici != null && "ADMIN".equalsIgnoreCase(kullanici.getRol());
    }

    private void sahneyiAyarla() {
        String isim = (kullanici.getIsim() == null) ? "" : kullanici.getIsim().trim();
        String kullaniciAdi = (kullanici.getKullaniciAdi() == null) ? "" : kullanici.getKullaniciAdi();
        String gorunenAd = isim.isEmpty() ? kullaniciAdi : isim;

        merhabaLabel.setText("Merhaba, " + gorunenAd);
        kullaniciAdiLabel.setText(kullaniciAdi);
        ilkHarfiIcerenLabel.setText(gorunenAd.isEmpty() ? "?" : gorunenAd.substring(0, 1).toUpperCase(Locale.forLanguageTag("tr-TR")));

        boolean admin = adminMi();
        rolLabel.setText(admin ? "Admin" : "Üye");
        adminPaneliBtn.setVisible(admin);
        adminPaneliBtn.setManaged(admin);
    }

    //veri yükleme
    private void planiDosyadanYukle() {
        Icerik[] okunan = dosyaIslemleri.okumaYap(kullanici.getKullaniciAdi());
        if (okunan == null) {
            // Okuma hatası: boş planı dosyaya yazıp mevcut verinin üzerine yazmamak için kaydı kapatıyoruz.
            planKaydedilebilir = false;
            okunan = new Icerik[0];
            bildirimGoster("İzleme planı okunamadı. Değişiklikler kaydedilmeyecek.", HATA_RENGI);
        } else {
            planKaydedilebilir = true;
        }

        // IzlemePlani boş (uzunluğu 0) bir diziyle kapasite artıramıyor; bu yüzden her zaman payı olan bir dizi veriyoruz.
        Icerik[] genisDizi = new Icerik[Math.max(10, okunan.length * 2)];
        for (int i = 0; i < okunan.length; i++) {
            genisDizi[i] = okunan[i];
        }
        kullanici.getIzlemePlani().setIcerikListesi(genisDizi);

        kayitliPlan = kayitliKopyaOlustur(okunan);
        degisiklikVar = false;
        kaydetButonlariniGuncelle();
    }

    private void katalogYukle() {
        Icerik[] okunan = dosyaIslemleri.katalogOku();
        if (okunan == null) {
            katalogKaydedilebilir = false;
            katalog = new Icerik[0];
            bildirimGoster("Katalog okunamadı.", HATA_RENGI);
            return;
        }

        katalogKaydedilebilir = true;
        if (okunan.length == 0) {
            // Katalog hiç yoksa varsayılan içerikleri yükle
            okunan = varsayilanKatalog();
            dosyaIslemleri.katalogKaydet(okunan);
        }
        katalog = okunan;
    }

    private Icerik[] varsayilanKatalog() {
        return new Icerik[] {
                new Dizi(1, 100, "Breaking Bad", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 10, 0, 10),
                new Film(2, 120, "Interstellar", IcerikTuru.BILIM_KURGU),
                new Dizi(3, 160, "12 Maymun", IcerikTuru.BILIM_KURGU, IzlemeDurumu.IZLENMEDI, 40, 0, 4),
                new Film(4, 200, "Esaretin Bedeli", IcerikTuru.DRAM),
                new Film(5, 200, "Fight Club", IcerikTuru.AKSIYON),
                new Dizi(6, 180, "Game of Thrones", IcerikTuru.DRAM, IzlemeDurumu.IZLENMEDI, 15, 0, 12),
                new Film(7, 300, "The Godfather", IcerikTuru.AKSIYON),
                new Film(8, 120, "Inception", IcerikTuru.AKSIYON),
                new Dizi(9, 500, "Prison Break", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 10, 0, 50),
                new Dizi(10, 360, "Stranger Things", IcerikTuru.AKSIYON, IzlemeDurumu.IZLENMEDI, 20, 0, 18),
                new Dizi(11, 600, "The Office", IcerikTuru.KOMEDI, IzlemeDurumu.IZLENMEDI, 10, 0, 60),
                new Film(12, 200, "Your Name", IcerikTuru.BILIM_KURGU)
        };
    }

    private boolean planiKaydet() {
        if (!planKaydedilebilir) {
            bildirimGoster("Plan dosyası okunamadığı için kaydedilemedi.", HATA_RENGI);
            return false;
        }
        Icerik[] guncelPlan = kullanici.getIzlemePlani().getAktifIcerikler();
        boolean basarili = dosyaIslemleri.kayitYap(kullanici.getKullaniciAdi(), guncelPlan);
        if (!basarili) {
            bildirimGoster("Değişiklikler dosyaya kaydedilemedi.", HATA_RENGI);
            return false;
        }

        kayitliPlan = kayitliKopyaOlustur(guncelPlan);
        degisiklikVar = false;
        kaydetButonlariniGuncelle();
        anaSayfayiYenile();
        return true;
    }

    @FXML
    private void kaydetTiklandi() {
        if (!degisiklikVar) {
            return;
        }
        if (planiKaydet()) {
            bildirimGoster("Plan kaydedildi.", BASARI_RENGI);
        }
    }

    private void degisiklikIsaretle() {
        degisiklikVar = true;
        kaydetButonlariniGuncelle();
    }

    private void kaydetButonlariniGuncelle() {
        Button[] butonlar = { planimKaydetBtn, aramaKaydetBtn, katalogKaydetBtn };
        for (Button buton : butonlar) {
            if (buton != null) {
                buton.setDisable(!degisiklikVar);
                buton.setText(degisiklikVar ? "Kaydet ●" : "Kaydet");
            }
        }
    }

    // Kaydedilmiş plan için sonradan yapılacak değişikliklerden etkilenmeyen tam kopya dizisi (durum ve bölüm dahil).
    private Icerik[] kayitliKopyaOlustur(Icerik[] kaynak) {
        int adet = 0;
        for (Icerik icerik : kaynak) {
            if (icerik != null) {
                adet++;
            }
        }
        Icerik[] kopya = new Icerik[adet];
        int sira = 0;
        for (Icerik icerik : kaynak) {
            if (icerik != null) {
                kopya[sira] = tamKopya(icerik);
                sira++;
            }
        }
        return kopya;
    }

    private Icerik tamKopya(Icerik kaynak) {
        if (kaynak instanceof Dizi dizi) {
            return new Dizi(dizi.getId(), dizi.getSure(), dizi.getAd(), dizi.getTur(), dizi.getIzlemeDurumu(),
                    dizi.getBolumBasiSure(), dizi.getIzlenenBolumSayisi(), dizi.getToplamBolumSayisi());
        }
        Film film = new Film(kaynak.getId(), kaynak.getSure(), kaynak.getAd(), kaynak.getTur());
        film.setIzlemeDurumu(kaynak.getIzlemeDurumu());
        return film;
    }

    private Karar kaydedilmemisDegisiklikSor() {
        ButtonType kaydet = new ButtonType("Kaydet", ButtonBar.ButtonData.YES);
        ButtonType kaydetme = new ButtonType("Kaydetme", ButtonBar.ButtonData.NO);
        ButtonType iptal = new ButtonType("İptal", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert soru = new Alert(Alert.AlertType.CONFIRMATION, "Planında kaydedilmemiş değişiklikler var.", kaydet, kaydetme, iptal);
        soru.setTitle("Kaydedilmemiş Değişiklikler");
        soru.setHeaderText(null);
        if (anaBorderPane.getScene() != null && anaBorderPane.getScene().getWindow() != null) {
            soru.initOwner(anaBorderPane.getScene().getWindow());
        }

        Optional<ButtonType> cevap = soru.showAndWait();
        if (cevap.isEmpty() || cevap.get() == iptal) {
            return Karar.IPTAL;
        }
        return (cevap.get() == kaydet) ? Karar.KAYDET : Karar.KAYDETME;
    }

    private void pencereKapanisKontroluEkle(Window pencere) {
        pencere.setOnCloseRequest(olay -> {
            if (!degisiklikVar) {
                return;
            }
            Karar karar = kaydedilmemisDegisiklikSor();
            if (karar == Karar.IPTAL || (karar == Karar.KAYDET && !planiKaydet())) {
                olay.consume();
            }
        });
    }

    //sayfa geçişi
    private void sayfaGoster(Sayfa sayfa, Button menuButonu) {
        if (sayfa == Sayfa.ADMIN && !adminMi()) {
            bildirimGoster("Bu sayfaya erişim yetkiniz yok.", HATA_RENGI);
            return;
        }

        aktifSayfa = sayfa;

        gorunurlukAyarla(anaSayfaIcerikveDurumDagilimi, sayfa == Sayfa.ANA_SAYFA);
        gorunurlukAyarla(anaSayfaIzlemeyeDevamEt, sayfa == Sayfa.ANA_SAYFA);
        gorunurlukAyarla(planimFiltrelemeVBox, sayfa == Sayfa.PLANIM);
        gorunurlukAyarla(filtrelenenSonuclariIcerenVBox, sayfa == Sayfa.PLANIM);
        gorunurlukAyarla(aramaFiltreVBox, sayfa == Sayfa.ICERIK_ARA);
        gorunurlukAyarla(aramaSonuclariVBox, sayfa == Sayfa.ICERIK_ARA);
        gorunurlukAyarla(katalogVBox, sayfa == Sayfa.KATALOG);
        gorunurlukAyarla(adminPaneliVBox, sayfa == Sayfa.ADMIN);

        menuSecimiAyarla(menuButonu);
        anaScrollPane.setVvalue(0);

        anaSayfayiYenile();
        gorunenSayfayiYenile();
    }

    private void gorunurlukAyarla(Node dugum, boolean gorunur) {
        dugum.setVisible(gorunur);
        dugum.setManaged(gorunur);
    }

    private void gorunenSayfayiYenile() {
        if (kullanici == null) {
            return;
        }
        switch (aktifSayfa) {
            case PLANIM -> planimListesiniGuncelle();
            case ICERIK_ARA -> aramaSonuclariniGuncelle();
            case KATALOG -> katalogListesiniCiz();
            case ADMIN -> adminPaneliniYenile();
            default -> {
            }
        }
    }

    // Plan veya katalog değiştiğinde çağrılır.
    private void tumunuYenile() {
        anaSayfayiYenile();
        gorunenSayfayiYenile();
    }

    @FXML
    private void anaEkranListele() {
        sayfaGoster(Sayfa.ANA_SAYFA, anaSayfaBtn);
    }

    @FXML
    private void planimListele() {
        sayfaGoster(Sayfa.PLANIM, planimBtn);
    }

    @FXML
    private void icerikAra() {
        sayfaGoster(Sayfa.ICERIK_ARA, icerikAraBtn);
    }

    @FXML
    private void katalogListele() {
        sayfaGoster(Sayfa.KATALOG, katalogBtn);
    }

    @FXML
    private void adminPaneliListele() {
        sayfaGoster(Sayfa.ADMIN, adminPaneliBtn);
    }

    @FXML
    private void cikisYapTiklandi(ActionEvent event) {
        if (degisiklikVar) {
            Karar karar = kaydedilmemisDegisiklikSor();
            if (karar == Karar.IPTAL || (karar == Karar.KAYDET && !planiKaydet())) {
                return;
            }
            degisiklikVar = false;
        }
        ((Node) event.getSource()).getScene().getWindow().setOnCloseRequest(null);
        ekranDegistir(event, "/view/GirisEkrani.fxml");
    }

    public void ekranDegistir(ActionEvent event, String fxmlYolu) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlYolu));
            Parent kok = loader.load();
            Scene eskiSahne = ((Node) event.getSource()).getScene();
            Stage pencere = (Stage) eskiSahne.getWindow();

            pencere.setScene(new Scene(kok, eskiSahne.getWidth(), eskiSahne.getHeight()));
            pencere.show();
        } catch (IOException e) {
            e.printStackTrace();
            bildirimGoster("Ekran yüklenirken bir hata oluştu.", HATA_RENGI);
        }
    }

    //menü efektleri
    private void menuEfektiEkle(Button buton) {
        buton.setOnMouseEntered(e -> {
            if (seciliButton != buton) {
                buton.setStyle(MENU_HOVER);
            }
        });
        buton.setOnMouseExited(e -> {
            if (seciliButton != buton) {
                buton.setStyle(MENU_NORMAL);
            }
        });
    }

    private void menuSecimiAyarla(Button yeniSecili) {
        if (seciliButton != null && seciliButton != yeniSecili) {
            seciliButton.setStyle(MENU_NORMAL);
        }
        seciliButton = yeniSecili;
        seciliButton.setStyle(MENU_SECILI);
    }

    private void cikisYapButonEfekti(Button buton) {
        String normalStil = "-fx-background-color: transparent; -fx-border-color: transparent; -fx-text-fill: #625194;";
        String hoverStil = normalStil + " -fx-underline: true;";
        buton.setOnMouseEntered(e -> buton.setStyle(hoverStil));
        buton.setOnMouseExited(e -> buton.setStyle(normalStil));
    }

    //bildirim
    private void bildirimGoster(String mesaj, String renk) {
        if (aktifBildirim != null) {
            aktifBildirim.stop();
        }

        bildirimLabel.setText(mesaj);
        bildirimLabel.setStyle("-fx-text-fill: white; -fx-font-size: 15px; -fx-padding: 10 24; -fx-background-radius: 8; -fx-font-weight: bold; -fx-background-color: " + renk + ";");
        bildirimLabel.setOpacity(0);
        bildirimHBox.setVisible(true);

        FadeTransition ortayaCikma = new FadeTransition(Duration.seconds(0.3), bildirimLabel);
        ortayaCikma.setFromValue(0);
        ortayaCikma.setToValue(1);

        PauseTransition bekleme = new PauseTransition(Duration.seconds(3));

        FadeTransition kaybolma = new FadeTransition(Duration.seconds(0.6), bildirimLabel);
        kaybolma.setFromValue(1);
        kaybolma.setToValue(0);

        aktifBildirim = new SequentialTransition(ortayaCikma, bekleme, kaybolma);
        aktifBildirim.setOnFinished(e -> bildirimHBox.setVisible(false));
        aktifBildirim.play();
    }

    //ana sayfa
    private void anaSayfayiYenile() {
        if (kullanici == null) {
            return;
        }
        daireGrafiginiAyarla();
        barlariGuncelle();
        izlemeyeDevamEtAyarla();
    }

    private void daireGrafiginiAyarla() {
        Icerik[] liste = kayitliPlan;
        IcerikTuru[] sira = { IcerikTuru.AKSIYON, IcerikTuru.BILIM_KURGU, IcerikTuru.KOMEDI, IcerikTuru.KORKU,
                IcerikTuru.DRAM, IcerikTuru.GERILIM };

        int[] adetler = new int[sira.length];
        for (int i = 0; i < sira.length; i++) {
            for (Icerik icerik : liste) {
                if (icerik != null && icerik.getTur() == sira[i]) {
                    adetler[i]++;
                }
            }
        }

        // Grafik daha önce çizildiyse yeni liste vermek yerine mevcut dilimleri güncelliyoruz;
        // böylece renkler ve dilim sırası sabit kalıyor, yeniden çizim olmuyor.
        if (durumPieChart.getData().size() == sira.length) {
            for (int i = 0; i < sira.length; i++) {
                PieChart.Data dilim = durumPieChart.getData().get(i);
                dilim.setName(sira[i] + " " + adetler[i]);
                dilim.setPieValue(adetler[i]);
            }
            return;
        }

        ObservableList<PieChart.Data> veriler = FXCollections.observableArrayList();
        for (int i = 0; i < sira.length; i++) {
            veriler.add(new PieChart.Data(sira[i] + " " + adetler[i], adetler[i]));
        }
        durumPieChart.setData(veriler);
    }

    // İzlenme oranı bölüm ilerlemesine göre hesaplanır: 10 bölümlük dizide 1 bölüm = %10.
    private double tamamlanmaOrani(Icerik icerik) {
        if (icerik.getIzlemeDurumu() == IzlemeDurumu.IZLENDI) {
            return 1.0;
        }
        double yuzde = icerik.tamamlanmaOraniHesapla();
        return Math.max(0.0, Math.min(100.0, yuzde)) / 100.0;
    }

    private void barlariGuncelle() {
        int toplamIcerik = 0;
        int toplamDizi = 0;
        int toplamFilm = 0;
        double ilerlemeIcerik = 0;
        double ilerlemeDizi = 0;
        double ilerlemeFilm = 0;

        for (Icerik icerik : kayitliPlan) {
            if (icerik == null) {
                continue;
            }

            double ilerleme = tamamlanmaOrani(icerik);
            toplamIcerik++;
            ilerlemeIcerik += ilerleme;

            if (icerik instanceof Dizi) {
                toplamDizi++;
                ilerlemeDizi += ilerleme;
            } else {
                toplamFilm++;
                ilerlemeFilm += ilerleme;
            }
        }

        double icerikOrani = (toplamIcerik == 0) ? 0 : ilerlemeIcerik / toplamIcerik;
        double diziOrani = (toplamDizi == 0) ? 0 : ilerlemeDizi / toplamDizi;
        double filmOrani = (toplamFilm == 0) ? 0 : ilerlemeFilm / toplamFilm;

        toplamIcerikLabel.setText("İzleme Listenizde " + toplamIcerik + " İçerik Var");
        iceriklerinIzlenmeOraniLabel.setText("İçeriklerin İzlenme Oranı: %" + Math.round(icerikOrani * 100));
        diziIzlemeOraniLabel.setText("Dizilerin İzlenme Oranı: %" + Math.round(diziOrani * 100));
        filmIzlemeOraniLabel.setText("Filmlerin İzlenme Oranı: %" + Math.round(filmOrani * 100));

        izlemeOraniDegeri.set(icerikOrani);
        diziOraniDegeri.set(diziOrani);
        filmOraniDegeri.set(filmOrani);
    }

    private void izlemeyeDevamEtAyarla() {
        ImageView[] gorseller = { izlemeyeDevamEt1, izlemeyeDevamEt2, izlemeyeDevamEt3, izlemeyeDevamEt4 };
        for (ImageView gorsel : gorseller) {
            gorsel.setImage(null);
        }

        // filtrele() her çağrıda yeni bir dizi döndürür karıştırmak plandaki sırayı etkilemez
        Icerik[] devamEdilenler = IcerikFiltre.filtrele(kayitliPlan,
                IcerikTipi.DIZI, IzlemeDurumu.IZLENIYOR, null, null, 0);

        if (devamEdilenler.length > gorseller.length) {
            // Rastgele 4 tanesini öne al (kısmi karıştırma)
            for (int i = 0; i < gorseller.length; i++) {
                int j = i + random.nextInt(devamEdilenler.length - i);
                Icerik gecici = devamEdilenler[i];
                devamEdilenler[i] = devamEdilenler[j];
                devamEdilenler[j] = gecici;
            }
        }

        int gosterilecek = Math.min(gorseller.length, devamEdilenler.length);
        for (int i = 0; i < gosterilecek; i++) {
            gorselAyarla(gorseller[i], devamEdilenler[i], 400, 300);
        }
    }

    //görseller
    private void gorselAyarla(ImageView imageView, Icerik icerik, double genislik, double yukseklik) {
        if (icerik == null) {
            imageView.setImage(null);
            return;
        }

        Image gorsel = gorselYukle("/view/images/" + String.format("%03d", icerik.getId()) + ".jpg", genislik, yukseklik);
        if (gorsel == null) {
            gorsel = gorselYukle("/view/images/varsayilan.jpg", genislik, yukseklik);
        }
        imageView.setImage(gorsel);
    }

    private Image gorselYukle(String yol, double genislik, double yukseklik) {
        try (InputStream akis = getClass().getResourceAsStream(yol)) {
            if (akis == null) {
                return null;
            }
            return new Image(akis, genislik, yukseklik, true, true);
        } catch (IOException e) {
            return null;
        }
    }

    //polanım
    private void planimListesiniGuncelle() {
        if (kullanici == null) {
            return;
        }

        IzlemePlani plan = kullanici.getIzlemePlani();
        String siralama = siralaComboBox.getValue();
        Icerik[] liste;

        if ("İsme Göre (A-Z)".equals(siralama)) {
            liste = plan.sirala("ad");
        } else if ("Süreye Göre".equals(siralama)) {
            liste = plan.sirala("sure");
        } else if ("Tamamlanma Oranına Göre".equals(siralama)) {
            liste = plan.sirala("tamamlanma");
        } else {
            liste = plan.getAktifIcerikler();
        }

        IzlemeDurumu durum = durumBul(izlemeDurumuComboBox.getValue());
        IcerikTuru tur = turBul(icerikTuruComboBox.getValue());

        Icerik[] sonuc = IcerikFiltre.filtrele(liste, null, durum, tur, null, 0);
        listeyiCiz(filtrelenenSonuclariIcerenVBox, sonuc, KartModu.PLAN,
                "Gösterilecek içerik yok. Katalog veya İçerik Ara sayfasından plana içerik ekleyebilirsin.");
    }

    private IzlemeDurumu durumBul(String metin) {
        for (IzlemeDurumu durum : IzlemeDurumu.values()) {
            if (durum.toString().equals(metin)) {
                return durum;
            }
        }
        return null;
    }

    private IcerikTuru turBul(String metin) {
        for (IcerikTuru tur : IcerikTuru.values()) {
            if (tur.toString().equals(metin)) {
                return tur;
            }
        }
        return null;
    }

    private IcerikTipi tipBul(String metin) {
        for (IcerikTipi tip : IcerikTipi.values()) {
            if (tip.toString().equals(metin)) {
                return tip;
            }
        }
        return null;
    }

    //icerik Ara
    private void aramaSonuclariniGuncelle() {
        if (kullanici == null) {
            return;
        }

        Icerik[] sonuc = IcerikFiltre.filtrele(katalog, tipBul(aramaTipiComboBox.getValue()), null,
                turBul(aramaTuruComboBox.getValue()), aramaTextField.getText(), sayiOku(aramaSureTextField.getText()));

        aramaSonucBilgiLabel.setText(sonuc.length + " içerik bulundu. Süre filtresinde filmlerde toplam süre, dizilerde bölüm süresi karşılaştırılır.");
        listeyiCiz(aramaSonuclariVBox, sonuc, KartModu.KATALOG, "Aramanla eşleşen içerik bulunamadı.");
    }

    @FXML
    private void aramayiTemizle() {
        aramaTextField.clear();
        aramaSureTextField.clear();
        aramaTipiComboBox.setValue(TUMU);
        aramaTuruComboBox.setValue(TUM_TURLER);
        aramaSonuclariniGuncelle();
    }

    private int sayiOku(String metin) {
        if (metin == null || metin.trim().isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(metin.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    //katalog şeysi
    private void katalogListesiniCiz() {
        listeyiCiz(katalogListeVBox, katalog, KartModu.KATALOG, "Katalogda içerik yok.");
    }

    // ---------------------------------------------------------------- Admin paneli
    private void adminPaneliniYenile() {
        if (!adminMi()) {
            return;
        }

        listeyiCiz(adminKatalogListeVBox, katalog, KartModu.ADMIN_KATALOG, "Katalogda içerik yok.");

        adminKullaniciListeVBox.getChildren().clear();
        Kullanici[] kullanicilar = KullaniciDosyaIslemleri.tumKullanicilariDiziOlarakDondur();
        if (kullanicilar.length == 0) {
            adminKullaniciListeVBox.getChildren().add(bilgiYazisi("Kayıtlı kullanıcı yok."));
            return;
        }

        for (Kullanici k : kullanicilar) {
            if (k == null) {
                continue;
            }
            String isim = (k.getIsim() == null) ? "-" : k.getIsim();
            String ad = (k.getKullaniciAdi() == null) ? "-" : k.getKullaniciAdi();
            boolean adminKullanici = "ADMIN".equalsIgnoreCase(k.getRol());
            String rol = adminKullanici ? "Admin" : "Üye";

            HBox satir = new HBox(15);
            satir.setAlignment(Pos.CENTER_LEFT);
            satir.setStyle("-fx-background-color: #1f1f23; -fx-border-color: #7711d6; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 8 12;");

            Label isimLabel = new Label(isim);
            isimLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
            Label adLabel = new Label("@" + ad);
            adLabel.setStyle("-fx-text-fill: #a1a1aa;");
            Region bosluk = new Region();
            HBox.setHgrow(bosluk, Priority.ALWAYS);
            Label rolEtiketi = new Label(rol);
            rolEtiketi.setStyle("-fx-text-fill: #c9a7f5; -fx-font-weight: bold;");

            satir.getChildren().addAll(isimLabel, adLabel, bosluk, rolEtiketi);

            if (!adminKullanici && k.getKullaniciAdi() != null) {
                Button adminYapBtn = new Button("Admin Yap");
                adminYapBtn.setStyle(BUTON_STIL);
                adminYapBtn.setOnAction(e -> adminYap(k.getKullaniciAdi(), isim));
                satir.getChildren().add(adminYapBtn);
            } else if (adminKullanici && k.getKullaniciAdi() != null
                    && !k.getKullaniciAdi().equalsIgnoreCase(kullanici.getKullaniciAdi())) {
                Button yetkiAlBtn = new Button("Yetkiyi Al");
                yetkiAlBtn.setStyle(TEHLIKE_BUTON_STIL);
                yetkiAlBtn.setOnAction(e -> adminYetkisiniAl(k.getKullaniciAdi(), isim));
                satir.getChildren().add(yetkiAlBtn);
            }
            adminKullaniciListeVBox.getChildren().add(satir);
        }
    }

    @FXML
    private void adminIcerikEkle() {
        if (!adminMi()) {
            bildirimGoster("Bu işlem için yetkiniz yok.", HATA_RENGI);
            return;
        }
        if (!katalogKaydedilebilir) {
            bildirimGoster("Katalog dosyası okunamadığı için ekleme yapılamaz.", HATA_RENGI);
            return;
        }

        boolean dizi = "Dizi".equals(adminTurComboBox.getValue());
        String ad = (adminAdTextField.getText() == null) ? "" : adminAdTextField.getText().trim().replaceAll("\\s+", " ");
        IcerikTuru tur = turBul(adminIcerikTuruComboBox.getValue());

        if (ad.isEmpty()) {
            bildirimGoster("İçerik adı boş olamaz.", HATA_RENGI);
            return;
        }
        if (ad.contains(";")) {
            bildirimGoster("İçerik adı ';' karakteri içeremez.", HATA_RENGI);
            return;
        }
        if (tur == null) {
            bildirimGoster("Lütfen bir içerik türü seçin.", HATA_RENGI);
            return;
        }

        int sure;
        int bolumSure = 0;
        int bolumSayisi = 0;
        int icerikAdiKarakterSayisi = 0;
        if (dizi) {
            bolumSure = sayiOku(adminBolumSureTextField.getText());
            bolumSayisi = sayiOku(adminBolumSayisiTextField.getText());
            icerikAdiKarakterSayisi = adminAdTextField.getText().trim().length();
            if (bolumSure <= 0 || bolumSayisi <= 0) {
                bildirimGoster("Bölüm süresi ve bölüm sayısı 0'dan büyük olmalı.", HATA_RENGI);
                return;
            }
            if (icerikAdiKarakterSayisi > 50) {
                bildirimGoster("İçerik adı çok uzun (Sınır 50 karakter).", HATA_RENGI);
                return;
            }
            sure = bolumSure * bolumSayisi;
        } else {
            sure = sayiOku(adminSureTextField.getText());
            icerikAdiKarakterSayisi = adminAdTextField.getText().trim().length();
            if (sure <= 0) {
                bildirimGoster("Film süresi 0'dan büyük olmalı.", HATA_RENGI);
                return;
            }
            if (icerikAdiKarakterSayisi > 50) {
                bildirimGoster("İçerik adı çok uzun (Sınır 50 karakter).", HATA_RENGI);
                return;
            }
        }

        for (Icerik mevcut : katalog) {
            if (mevcut != null && mevcut.getAd().equalsIgnoreCase(ad) && (mevcut instanceof Dizi) == dizi) {
                bildirimGoster("Bu içerik katalogda zaten var.", UYARI_RENGI);
                return;
            }
        }

        int yeniId = 1;
        for (Icerik mevcut : katalog) {
            if (mevcut != null && mevcut.getId() >= yeniId) {
                yeniId = mevcut.getId() + 1;
            }
        }

        Icerik yeni;
        if (dizi) {
            yeni = new Dizi(yeniId, sure, ad, tur, IzlemeDurumu.IZLENMEDI, bolumSure, 0, bolumSayisi);
        } else {
            yeni = new Film(yeniId, sure, ad, tur);
        }

        Icerik[] eskiKatalog = katalog;
        Icerik[] yeniKatalog = new Icerik[eskiKatalog.length + 1];
        for (int i = 0; i < eskiKatalog.length; i++) {
            yeniKatalog[i] = eskiKatalog[i];
        }
        yeniKatalog[eskiKatalog.length] = yeni;
        katalog = yeniKatalog;

        if (!dosyaIslemleri.katalogKaydet(katalog)) {
            katalog = eskiKatalog;
            bildirimGoster("Katalog dosyaya kaydedilemedi.", HATA_RENGI);
            return;
        }

        adminAdTextField.clear();
        adminSureTextField.clear();
        adminBolumSureTextField.clear();
        adminBolumSayisiTextField.clear();
        adminIcerikTuruComboBox.setValue(null);

        bildirimGoster("\"" + ad + "\" kataloğa eklendi.", BASARI_RENGI);
        tumunuYenile();
    }

    private void adminYap(String kullaniciAdi, String isim) {
        if (!adminMi()) {
            bildirimGoster("Bu işlem için yetkiniz yok.", HATA_RENGI);
            return;
        }

        Alert onay = new Alert(Alert.AlertType.CONFIRMATION,
                "\"" + isim + "\" (@" + kullaniciAdi + ") admin yapılsın mı?\nAdmin; kataloğu yönetebilir ve diğer kullanıcıları admin yapabilir.",
                ButtonType.YES, ButtonType.NO);
        onay.setTitle("Admin Yetkisi");
        onay.setHeaderText(null);
        if (anaBorderPane.getScene() != null) {
            onay.initOwner(anaBorderPane.getScene().getWindow());
        }
        Optional<ButtonType> cevap = onay.showAndWait();
        if (cevap.isEmpty() || cevap.get() != ButtonType.YES) {
            return;
        }

        try {
            if (rolDegistir(kullaniciAdi, "ADMIN")) {
                bildirimGoster("@" + kullaniciAdi + " artık admin. (Bir sonraki girişinde geçerli olur.)", BASARI_RENGI);
            } else {
                bildirimGoster("Kullanıcı dosyada bulunamadı.", HATA_RENGI);
            }
        } catch (IOException e) {
            e.printStackTrace();
            bildirimGoster("Kullanıcı dosyası güncellenemedi.", HATA_RENGI);
        }
        adminPaneliniYenile();
    }

    // kullanicilar.txt içinde ilgili satırın rolünü değiştirir; diğer satırlar aynen korunur.
    // Önce geçici dosyaya yazılıp sonra asıl dosyanın yerine konur, yarım yazma riski olmaz.
    private boolean rolDegistir(String kullaniciAdi, String yeniRol) throws IOException {
        Path dosya = Path.of(KullaniciDosyaIslemleri.getDOSYA_YOLU());
        if (!Files.exists(dosya)) {
            return false;
        }

        List<String> satirlar = Files.readAllLines(dosya, StandardCharsets.UTF_8);
        boolean bulundu = false;
        for (int i = 0; i < satirlar.size(); i++) {
            String[] parcalar = satirlar.get(i).split(";", -1);
            if (parcalar.length >= 4 && parcalar[2].trim().equalsIgnoreCase(kullaniciAdi)) {
                parcalar[0] = yeniRol;
                satirlar.set(i, String.join(";", parcalar));
                bulundu = true;
                break;
            }
        }
        if (!bulundu) {
            return false;
        }

        Path gecici = Path.of(dosya.toString() + ".tmp");
        Files.write(gecici, satirlar, StandardCharsets.UTF_8);
        Files.move(gecici, dosya, StandardCopyOption.REPLACE_EXISTING);
        return true;
    }

    private void adminYetkisiniAl(String kullaniciAdi, String isim) {
        if (!adminMi()) {
            bildirimGoster("Bu işlem için yetkiniz yok.", HATA_RENGI);
            return;
        }
        if (kullaniciAdi.equalsIgnoreCase(kullanici.getKullaniciAdi())) {
            bildirimGoster("Kendi admin yetkini alamazsın.", HATA_RENGI);
            return;
        }

        int adminSayisi = 0;
        for (Kullanici k : KullaniciDosyaIslemleri.tumKullanicilariDiziOlarakDondur()) {
            if (k != null && "ADMIN".equalsIgnoreCase(k.getRol())) {
                adminSayisi++;
            }
        }
        if (adminSayisi <= 1) {
            bildirimGoster("Son adminin yetkisi alınamaz.", HATA_RENGI);
            return;
        }

        Alert onay = new Alert(Alert.AlertType.CONFIRMATION,
                "\"" + isim + "\" (@" + kullaniciAdi + ") kullanıcısının admin yetkisi alınsın mı?",
                ButtonType.YES, ButtonType.NO);
        onay.setTitle("Admin Yetkisini Al");
        onay.setHeaderText(null);
        if (anaBorderPane.getScene() != null) {
            onay.initOwner(anaBorderPane.getScene().getWindow());
        }
        Optional<ButtonType> cevap = onay.showAndWait();
        if (cevap.isEmpty() || cevap.get() != ButtonType.YES) {
            return;
        }

        try {
            if (rolDegistir(kullaniciAdi, "NORMAL")) {
                bildirimGoster("@" + kullaniciAdi + " artık admin değil. (Bir sonraki girişinde geçerli olur.)", BASARI_RENGI);
            } else {
                bildirimGoster("Kullanıcı dosyada bulunamadı.", HATA_RENGI);
            }
        } catch (IOException e) {
            e.printStackTrace();
            bildirimGoster("Kullanıcı dosyası güncellenemedi.", HATA_RENGI);
        }
        adminPaneliniYenile();
    }

    private void katalogdanSil(Icerik icerik) {
        if (!adminMi() || !katalogKaydedilebilir) {
            bildirimGoster("Bu işlem yapılamaz.", HATA_RENGI);
            return;
        }

        Alert onay = new Alert(Alert.AlertType.CONFIRMATION,
                "\"" + icerik.getAd() + "\" kataloğdan silinsin mi?\nBu içerik bütün kullanıcıların planlarından da silinecek.",
                ButtonType.YES, ButtonType.NO);
        onay.setTitle("Silme Onayı");
        onay.setHeaderText(null);
        if (anaBorderPane.getScene() != null) {
            onay.initOwner(anaBorderPane.getScene().getWindow());
        }
        Optional<ButtonType> cevap = onay.showAndWait();
        if (cevap.isEmpty() || cevap.get() != ButtonType.YES) {
            return;
        }

        Icerik[] eskiKatalog = katalog;
        Icerik[] yeniKatalog = new Icerik[Math.max(0, eskiKatalog.length - 1)];
        int sira = 0;
        for (Icerik mevcut : eskiKatalog) {
            if (mevcut == null || mevcut.getId() == icerik.getId()) {
                continue;
            }
            if (sira < yeniKatalog.length) {
                yeniKatalog[sira] = mevcut;
                sira++;
            }
        }
        katalog = yeniKatalog;

        if (!dosyaIslemleri.katalogKaydet(katalog)) {
            katalog = eskiKatalog;
            bildirimGoster("Katalog dosyaya kaydedilemedi.", HATA_RENGI);
            return;
        }

        // İçerik bütün kullanıcıların planlarından da silinsin
        boolean planlardanSilindi = dosyaIslemleri.icerigiPlanlardanSil(icerik.getId());

        // Admin'in bellekteki planından da çıkar, yoksa Kaydet'e basınca dosyaya geri yazılır
        kullanici.getIzlemePlani().icerikSil(icerik.getId());

        // Ana sayfa kayıtlı planı gösterdiği için onu da dosyadan tazele
        Icerik[] guncelKayitliPlan = dosyaIslemleri.okumaYap(kullanici.getKullaniciAdi());
        if (guncelKayitliPlan != null) {
            kayitliPlan = kayitliKopyaOlustur(guncelKayitliPlan);
        }

        if (!planlardanSilindi) {
            bildirimGoster("\"" + icerik.getAd() + "\" kataloğdan silindi ama planlardan silinemedi.", UYARI_RENGI);
            tumunuYenile();
            return;
        }

        bildirimGoster("\"" + icerik.getAd() + "\" kataloğdan ve planlardan silindi.", BASARI_RENGI);
        tumunuYenile();
    }

    //plan işlemleri
    private boolean planindaMi(Icerik katalogIcerigi) {
        for (Icerik icerik : kullanici.getIzlemePlani().getAktifIcerikler()) {
            if (icerik != null && icerik.getAd().equalsIgnoreCase(katalogIcerigi.getAd())
                    && icerik.getClass() == katalogIcerigi.getClass()) {
                return true;
            }
        }
        return false;
    }

    // Katalogdaki nesne paylaşılmasın diye her kullanıcıya kopyasını veriyoruz.
    private Icerik kopyala(Icerik kaynak) {
        if (kaynak instanceof Dizi dizi) {
            return new Dizi(dizi.getId(), dizi.getSure(), dizi.getAd(), dizi.getTur(), IzlemeDurumu.IZLENMEDI,
                    dizi.getBolumBasiSure(), 0, dizi.getToplamBolumSayisi());
        }
        return new Film(kaynak.getId(), kaynak.getSure(), kaynak.getAd(), kaynak.getTur());
    }

    private void planaEkle(Icerik katalogIcerigi) {
        if (kullanici.getIzlemePlani().icerikEkle(kopyala(katalogIcerigi))) {
            degisiklikIsaretle();
            bildirimGoster("\"" + katalogIcerigi.getAd() + "\" plana eklendi. Kaydet'e basmayı unutma.", BASARI_RENGI);
        } else {
            bildirimGoster("\"" + katalogIcerigi.getAd() + "\" zaten planında.", UYARI_RENGI);
        }
        tumunuYenile();
    }

    private void plandanCikar(Icerik icerik) {
        if (kullanici.getIzlemePlani().icerikSil(icerik.getId())) {
            degisiklikIsaretle();
            bildirimGoster("\"" + icerik.getAd() + "\" plandan çıkarıldı. Kaydet'e basmayı unutma.", BASARI_RENGI);
        }
        tumunuYenile();
    }

    private void durumDegistir(Icerik icerik, IzlemeDurumu yeniDurum) {
        if (yeniDurum == null) {
            return;
        }

        IzlemePlani plan = kullanici.getIzlemePlani();
        plan.icerikGuncelle(icerik.getId(), yeniDurum);

        // Dizilerde bölüm sayısı durumla tutarlı kalsın
        if (icerik instanceof Dizi dizi) {
            int toplam = dizi.getToplamBolumSayisi();
            if (yeniDurum == IzlemeDurumu.IZLENDI) {
                plan.bolumIlerlemeKaydet(dizi.getId(), toplam);
            } else if (yeniDurum == IzlemeDurumu.IZLENMEDI) {
                plan.bolumIlerlemeKaydet(dizi.getId(), 0);
            } else if (dizi.getIzlenenBolumSayisi() >= toplam) {
                plan.bolumIlerlemeKaydet(dizi.getId(), Math.max(0, toplam - 1));
            } else if (dizi.getIzlenenBolumSayisi() == 0 && toplam > 1) {
                // "İzleniyor" demek en az 1. bölümü izlemiş olmak demek
                plan.bolumIlerlemeKaydet(dizi.getId(), 1);
            }
        }

        degisiklikIsaretle();
        tumunuYenile();
    }

    private void bolumDegistir(Dizi dizi, int fark) {
        int toplam = dizi.getToplamBolumSayisi();
        int yeni = Math.max(0, Math.min(toplam, dizi.getIzlenenBolumSayisi() + fark));
        if (yeni == dizi.getIzlenenBolumSayisi()) {
            return;
        }

        IzlemePlani plan = kullanici.getIzlemePlani();
        plan.bolumIlerlemeKaydet(dizi.getId(), yeni);

        IzlemeDurumu durum;
        if (yeni == 0) {
            durum = IzlemeDurumu.IZLENMEDI;
        } else if (yeni >= toplam) {
            durum = IzlemeDurumu.IZLENDI;
        } else {
            durum = IzlemeDurumu.IZLENIYOR;
        }
        plan.icerikGuncelle(dizi.getId(), durum);

        degisiklikIsaretle();
        tumunuYenile();
    }

    //kart çizimi
    private void listeyiCiz(VBox kap, Icerik[] icerikler, KartModu mod, String bosMesaj) {
        kap.getChildren().clear();
        kap.setSpacing(12);

        boolean varMi = false;
        if (icerikler != null) {
            for (Icerik icerik : icerikler) {
                if (icerik == null) {
                    continue;
                }
                kap.getChildren().add(icerikKartiOlustur(icerik, mod));
                varMi = true;
            }
        }

        if (!varMi) {
            kap.getChildren().add(bilgiYazisi(bosMesaj));
        }
    }

    private Label bilgiYazisi(String metin) {
        Label etiket = new Label(metin);
        etiket.setWrapText(true);
        etiket.setStyle("-fx-text-fill: #a1a1aa; -fx-font-size: 14px;");
        return etiket;
    }

    private HBox icerikKartiOlustur(Icerik icerik, KartModu mod) {
        HBox kart = new HBox(15);
        kart.setAlignment(Pos.CENTER_LEFT);
        kart.setStyle(KART_STIL);

        ImageView afis = new ImageView();
        afis.setFitWidth(80);
        afis.setFitHeight(80);
        afis.setPreserveRatio(true);
        gorselAyarla(afis, icerik, 160, 160);

        VBox metinKutusu = new VBox(5);
        metinKutusu.setAlignment(Pos.CENTER_LEFT);
        Label baslik = new Label(icerik.getAd());
        baslik.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

        String detay = ((icerik instanceof Dizi) ? "Dizi" : "Film") + " • " + icerik.getTur() + " • " + icerik.getSure() + " dk";
        if (icerik instanceof Dizi dizi) {
            detay += " • Bölüm: " + dizi.getIzlenenBolumSayisi() + "/" + dizi.getToplamBolumSayisi();
        }
        Label detayLabel = new Label(detay);
        detayLabel.setStyle("-fx-text-fill: #a1a1aa; -fx-font-size: 13px;");
        metinKutusu.getChildren().addAll(baslik, detayLabel);

        Region bosluk = new Region();
        HBox.setHgrow(bosluk, Priority.ALWAYS);

        kart.getChildren().addAll(afis, metinKutusu, bosluk);

        switch (mod) {
            case PLAN -> planKartiKontrolleriniEkle(kart, icerik);
            case KATALOG -> {
                if (planindaMi(icerik)) {
                    Label planinda = new Label("Planında");
                    planinda.setStyle(PASIF_YAZI_STIL);
                    kart.getChildren().add(planinda);
                } else {
                    Button ekleBtn = new Button("Plana Ekle");
                    ekleBtn.setStyle(BUTON_STIL);
                    ekleBtn.setOnAction(e -> planaEkle(icerik));
                    kart.getChildren().add(ekleBtn);
                }
            }
            case ADMIN_KATALOG -> {
                Button silBtn = new Button("Sil");
                silBtn.setStyle(TEHLIKE_BUTON_STIL);
                silBtn.setOnAction(e -> katalogdanSil(icerik));
                kart.getChildren().add(silBtn);
            }
        }

        return kart;
    }

    private void planKartiKontrolleriniEkle(HBox kart, Icerik icerik) {
        if (icerik instanceof Dizi dizi) {
            Button geriBtn = new Button("−");
            geriBtn.setStyle(KUCUK_BUTON_STIL);
            geriBtn.setOnAction(e -> bolumDegistir(dizi, -1));

            Label bolumLabel = new Label("Bölüm");
            bolumLabel.setStyle("-fx-text-fill: #a1a1aa;");

            Button ileriBtn = new Button("+");
            ileriBtn.setStyle(KUCUK_BUTON_STIL);
            ileriBtn.setOnAction(e -> bolumDegistir(dizi, 1));

            HBox bolumKutusu = new HBox(6, geriBtn, bolumLabel, ileriBtn);
            bolumKutusu.setAlignment(Pos.CENTER);
            kart.getChildren().add(bolumKutusu);
        }

        ComboBox<IzlemeDurumu> durumKutusu = new ComboBox<>();
        durumKutusu.setStyle(COMBO_STIL);
        durumKutusu.getItems().addAll(IzlemeDurumu.values());
        durumKutusu.setValue(icerik.getIzlemeDurumu());
        durumKutusu.setOnAction(e -> durumDegistir(icerik, durumKutusu.getValue()));

        Button cikarBtn = new Button("Çıkar");
        cikarBtn.setStyle(TEHLIKE_BUTON_STIL);
        cikarBtn.setOnAction(e -> plandanCikar(icerik));

        kart.getChildren().addAll(durumKutusu, cikarBtn);
    }
}
