package model;

public class Film extends Icerik {

    public Film(int id, int sure, String ad, IcerikTuru tur) {
        super(id, sure, ad, tur, IzlemeDurumu.IZLENMEDI);
    }

    /*
     * - Metin karşılaştırıyor örneğin kullanıcı izlendi butonuna bastı metod
     * izlendi
     * - kelimesi ile
     * - izlenmeDurumu içindeki mesaj(kullanıcının bastığı buton) aynı ise %100
     * değeri
     * - döndürecektir
     */

    @Override
    public double tamamlanmaOraniHesapla() {
        if (this.izlemeDurumu == IzlemeDurumu.IZLENDI) {
            return 100.0;
        } else if (this.izlemeDurumu == IzlemeDurumu.IZLENIYOR) {
            return 50.0;
        } else {
            return 0.0;
        }
    }
}