enum YakitTuru{
    BENZIN,
    DIZEL,
    ELEKTRIK
}
class Arac{
    protected String marka;
    protected String model;
    protected int yil;
    protected int tekerlekSayisi;

    public Arac(String marka, String model, int yil){
        this.marka = marka;
        this.model = model;
        this.yil = yil;
    }
    public void calistir() {
        System.out.println(marka+ " "+ model +" "+ "çalıştırılıyor...");
    }
    public void durdur(){
        System.out.println(marka+" "+ model + " "+ "durduruldu");
    }
    public void bilgiYazdir(){
        System.out.println("Marka: "+marka);
        System.out.println("Model: "+model);
        System.out.println("Yil: "+yil);
    }
}
class KaraAraci extends Arac{
   protected int tekerlekSayisi;
   protected YakitTuru yakitTuru;

   public KaraAraci(String marka,String model,int yil,int tekerlekSayisi,YakitTuru yakitTuru){
       super(marka,model,yil);
       this.tekerlekSayisi = tekerlekSayisi;
       this.yakitTuru = yakitTuru;
   }
   @Override
    public void bilgiYazdir(){
       System.out.println("Marka: "+marka);
       System.out.println("Model: "+model);
       System.out.println("Yil: "+yil);
       System.out.println("Tekerlek Sayisi: "+tekerlekSayisi);
       System.out.println("Yakit Turu: "+yakitTuru);
    }
}
class Otomobil extends KaraAraci{
    private int kapiSayisi;

    public Otomobil(String marka,String model,int yil, int tekerlekSayisi,YakitTuru yakitTuru,int kapiSayisi){
        super(marka,model,yil,tekerlekSayisi,yakitTuru);
        this.kapiSayisi=kapiSayisi;
    }
    public void klimaAc(){
        System.out.println(marka + " " + model + " otomobilinde klima açıldı.");
    }
    @Override
    public void bilgiYazdir(){
        super.bilgiYazdir();
        System.out.println("Kapı Sayısı: " + kapiSayisi);
    }
}
public class AracTest{
    public static void main(String[] args) {
        Arac arac = new Arac("Toyota", "Corolla", 2020);
        KaraAraci karaAraci = new KaraAraci("Ford", "Transit", 2018, 4, YakitTuru.DIZEL);
        Otomobil otomobil = new Otomobil("Tesla", "Model 3", 2022, 4, YakitTuru.ELEKTRIK, 4);

        System.out.println(" Arac Test ");
        arac.calistir();
        arac.bilgiYazdir();
        arac.durdur();

        System.out.println("\n KaraAraci Test ");
        karaAraci.calistir();
        karaAraci.bilgiYazdir();
        karaAraci.durdur();

        System.out.println("\n Otomobil Test ");
        otomobil.calistir();
        otomobil.bilgiYazdir();
        otomobil.klimaAc();
        otomobil.durdur();

    }
}