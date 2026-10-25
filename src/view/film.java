package src.view;

class Film extends icerik {
    Film(int id, int sure, String ad, String tur) {
        super(id, sure, ad, tur, tur);
    }

    /*
     * Metin karşlaştıryor örneğin kullanıcı izlendi botununa bastı metod izlendi
     * kelimesi ile
     * izlenmeDurumu içindeki mesaj(kullanıcının bastığı botun) aynı ise %100 değeri
     * dönderecektir
     */

    @Override
    public double tamamlanmaOraniHesapla() {
        if ("İzlendi".equalsIgnoreCase(this.izlemeDurumu)) {
            return 100.0;
        } else if ("İzleniyor".equalsIgnoreCase(this.izlemeDurumu)) {
            return 50.0;
        } else {
            return 0.0;
        }
    }
}
