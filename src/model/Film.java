package model;

public class Film extends Icerik {

    public Film(int id, int sure, String ad, IcerikTuru tur) {
        super(id, sure, ad, tur, IzlemeDurumu.IZLENMEDI);
    }

    // İzleme durumuna göre tamamlanma yüzdesi: IZLENDI ise %100, IZLENIYOR ise %50,
    // IZLENMEDI ise %0 döner.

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