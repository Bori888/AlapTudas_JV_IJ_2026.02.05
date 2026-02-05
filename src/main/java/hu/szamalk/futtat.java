package hu.szamalk;

public class futtat {
    public static void main(String[] args) {
        Program p = new Program();
        p.beolvas();
        System.out.println("Autók száma: " + p.f1_getAutokDB());
        System.out.println("BNW száma: " + p.f2_bmwDb());
        System.out.println("Legdragabb BMW tulja: " + p.f3_bmwMaxArTulaj());
        System.out.println("Van e 2000 utáni bnw: " + p.f4_van2000utaniBMW());
        System.out.println("Minden auto ára 3 millio felett: " + p.f5_mindenAutoAra3Mfelett());
        System.out.println("Tipusok száma: " + p.f6_TipusokSzama());
        System.out.println("Tipusok száma: " + p.f6_TipusokSzamaHashSetel());
        System.out.println("Melyik típusbol mennyi:\n"+p.f7_melyikTipusbolMennyi());





    }
}
