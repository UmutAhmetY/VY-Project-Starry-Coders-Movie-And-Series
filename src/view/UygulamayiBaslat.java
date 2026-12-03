package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;

public class UygulamayiBaslat extends Application{
    //bu uygulama AppStarter.java dosyası üzerinden açılmaktadır.

    @Override 
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("GirisEkrani.fxml"));
        Scene scene = new Scene(root, 1280, 720);

        primaryStage.setTitle("Starry Movies and Series");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
