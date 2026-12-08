package model;

public enum IzlemeDurumu {
    IZLENMEDI("İzlenmedi"),
    IZLENIYOR("İzleniyor"),
    IZLENDI("İzlendi");

    private final String gorunenAd;

    IzlemeDurumu(String gorunenAd) {
        this.gorunenAd = gorunenAd;
    }

    @Override
    public String toString() {
        return gorunenAd;
    }
}