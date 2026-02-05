package hu.szamalk;

public class Auto {

    private String marka;
    private String rsz;
    private int gyartEv;
    private int ar;
    private String tulaj;

    public Auto(String marka, String rsz, int gyartEv, int ar, String tulaj) {
        this.marka = marka;
        this.rsz = rsz;
        this.gyartEv = gyartEv;
        this.ar = ar;
        this.tulaj = tulaj;
    }

    public String getMarka() {
        return marka;
    }

    public String getRsz() {
        return rsz;
    }

    public int getGyartEv() {
        return gyartEv;
    }

    public int getAr() {
        return ar;
    }

    public String getTulaj() {
        return tulaj;
    }

    @Override
    public String toString() {
        return marka + " (" + rsz + "), " + gyartEv +
                ", ár: " + ar + ", tulaj: " + tulaj;
    }
}
