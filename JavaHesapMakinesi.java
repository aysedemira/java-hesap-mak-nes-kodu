import java.util.Scanner;

public class hesapmakine {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("birinci sayıyı GİR: ");
        double sayi1 = scanner.nextDouble();

        System.out.print("ikinci sayıyı giR ");
        double sayi2 = scanner.nextDouble();

        System.out.println("\n işlemi seçiniz:");

        System.out.println("1 - oplama (+)");
        System.out.println("2 - cıkarma (-)");
        System.out.println("3 - carpma (*)");
        System.out.println("4 - bölme (/)");
        System.out.println("5 - Üs Alma (Sayı 1 ^ Sayı 2)");
        System.out.println("6 - Karekök Alma (Sayı 1'in karekökü)");
        System.out.print("Seçiminiz (1-6): ");
        int secim = scanner.nextInt();

        

        if (secim == 1) {
            // kullanıcı 1 girdiyse toplaması gerekıyo
            double sonuc = sayi1 + sayi2;
            System.out.println("\nSonuç: " + sayi1 + " + " + sayi2 + " = " + sonuc);

        } 
        else if (secim == 2) {
            // kullanıcı 2 girdiyse çıkarma islemi
            double sonuc = sayi1 - sayi2;
            System.out.println("\nSonuç: " + sayi1 + " - " + sayi2 + " = " + sonuc);
        } 

        else if (secim == 3) {
            // kullanıcı 3 girdiyse çarp
            double sonuc = sayi1 * sayi2;
            System.out.println("\nSonuç: " + sayi1 + " * " + sayi2 + " = " + sonuc);

        } 
        else if (secim == 4) {
            // Kullanıcı 4 girdiyse böl
            // 0 kontrolunu untma
            if (sayi2 != 0) {
                double sonuc = sayi1 / sayi2;
                System.out.println("\nSonuç: " + sayi1 + " / " + sayi2 + " = " + sonuc);

            } else {
                System.out.println("\nsıfıra bölünme işlemi yapamayız");
            }

       else if (secim == 5) {
            // Kullanıcı 5 girdiyse üs alma işlemi (Sayı 1 taban, Sayı 2 üs)
            double sonuc = Math.pow(sayi1, sayi2);
            System.out.println("\nSonuç: " + sayi1 + " üzeri " + sayi2 + " = " + sonuc);
            
        } 
        else if (secim == 6) {
            // Kullanıcı 6 girdiyse karekök alma işlemi (Negatif sayı kontrolü ile)
            if (sayi1 >= 0) {
                double sonuc = Math.sqrt(sayi1);
                System.out.println("\nSonuç: √" + sayi1 + " = " + sonuc);
            } else {
                System.out.println("\nHata: Negatif sayıların karekökü reel sayılarda hesaplanamaz.");
            }
        } 
        else {
            // Kullanıcı listede olmayan bir şey girdiyse uyarı mesajı
            System.out.println("\nGeçersiz bir seçim yaptınız.");
        }

        scanner.close();
    }
}
