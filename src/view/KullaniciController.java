package view;

import javafx.fxml.FXML;
import model.Kullanici;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class KullaniciController {

    private Kullanici kullanici;

    @FXML private Label merhabaLabel;
    @FXML private Button ilkHarfiIcerenBtn;
    

    @FXML
    public void initialize() {

    }

    public void setKullanici(Kullanici kullanici) {
        this.kullanici = kullanici;
        sahneyiAyarla();
    }

    private void sahneyiAyarla() {
        merhabaLabel.setText("Merhaba, "+kullanici.getIsim());
        ilkHarfiIcerenBtn.setText(kullanici.getIsim().substring(0, 1));
    }

}
