package view;

import javafx.application.Platform;
import javafx.fxml.FXML;
import model.Kullanici;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;


public class KullaniciController {

    private Kullanici kullanici;
    private Button seciliButton = null;

    @FXML private ScrollPane anaScrollPane;
    @FXML private Label merhabaLabel;
    @FXML private Button ilkHarfiIcerenBtn;
    @FXML private Button hesapBtn;
    @FXML private Button anaSayfaBtn;
    @FXML private Button icerikAraBtn;
    @FXML private Button planimBtn;
    @FXML private Button katalogBtn;
    @FXML private Button kullanicilarBtn;
    

    @FXML
    public void initialize() {

        anaScrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        Platform.runLater(() -> {
            Node viewport = anaScrollPane.lookup(".viewport");
            if (viewport != null)
                viewport.setStyle("-fx-background-color: transparent;");
        });

        butonEfektiEkle(hesapBtn);
        butonEfektiEkle(icerikAraBtn);
        butonEfektiEkle(anaSayfaBtn);
        butonEfektiEkle(planimBtn);
        butonEfektiEkle(katalogBtn);
        butonEfektiEkle(kullanicilarBtn);
    }

    public void setKullanici(Kullanici kullanici) {
        this.kullanici = kullanici;
        sahneyiAyarla();
    }

    private void sahneyiAyarla() {
        merhabaLabel.setText("Merhaba, "+kullanici.getIsim());
        hesapBtn.setText(kullanici.getKullaniciAdi());
        ilkHarfiIcerenBtn.setText(kullanici.getIsim().substring(0, 1));
    }


    private void butonEfektiEkle(Button buton) {
        String normalStil = "-fx-background-color: transparent; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: WHITE;";
        String hoverStil = "-fx-background-color: #26004d; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: WHITE;";
        String basisStil = "-fx-background-color: #45008e; -fx-background-radius: 12; -fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: WHITE;";

        buton.setOnMouseEntered(e -> {
            if (seciliButton != buton)
                buton.setStyle(hoverStil+" -fx-background-radius: 8;");
            if (buton == hesapBtn)
                buton.setStyle(hoverStil+" -fx-background-radius: 12; -fx-font-size: 14px;");
        });

        buton.setOnMouseExited(e -> {
            if (seciliButton != buton)
                buton.setStyle(normalStil+" -fx-background-radius: 8;");
            if (buton == hesapBtn && seciliButton != buton)
                buton.setStyle(hoverStil+" -fx-background-radius: 12; -fx-font-size: 14px;");
        }
        );


        buton.setOnMouseClicked(e -> 
            {
                if (seciliButton != null) {
                    seciliButton.setStyle(normalStil);
                    if (seciliButton == hesapBtn)
                        seciliButton.setStyle(hoverStil+ "-fx-background-radius: 12; -fx-font-size: 14px;");
                }
                buton.setStyle(basisStil+" -fx-background-radius: 8;");
                if (buton == hesapBtn)
                    buton.setStyle(basisStil+" -fx-background-radius: 18; -fx-font-size: 14px;");
                seciliButton = buton;
        });
    }
}
