package model;

public enum IcerikTuru {

    AKSIYON("Aksiyon"),
    KOMEDI("Komedi"),
    DRAM("Dram"),
    KORKU("Korku"),
    GERILIM("Gerilim"),
    BILIM_KURGU("Bilim Kurgu");

    private final String gorunenTur;

    IcerikTuru(String gorunenTur) {
        this.gorunenTur = gorunenTur;
    }

    @Override // enum sabitini ekranda düzgün göstermek için Stringe çeviriyor
    public String toString() {
        return gorunenTur;
    }
}