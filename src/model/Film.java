package model;

public class Film extends Icerik {

    public Film(int id, int sure, String ad, String tur) {
        super(id, sure, ad, tur,"İzlenmedi");
    }

    /*
     * Metin karşılaştırıyor örneğin kullanıcı izlendi butonuna bastı metod izlendi
     * kelimesi ile
     * izlenmeDurumu içindeki mesaj(kullanıcının bastığı buton) aynı ise %100 değeri
     * döndürecektir
     */

    @Override
    public double tamamlanmaOraniHesapla() {
        if ("izlendi".equalsIgnoreCase(this.izlemeDurumu)) {
            return 100.0;
        } else if ("izleniyor".equalsIgnoreCase(this.izlemeDurumu)) {
            return 50.0;
        } else {
            return 0.0;
        }
    }
}