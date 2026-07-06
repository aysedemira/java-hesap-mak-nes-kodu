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
        System.out.print("Seçiminiz (1-4): ");
        int secim = scanner.nextInt();

        

        if (secim == 1) {
            // kullanıcı 1 girdiyse toplaması gerekıyor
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
        } 
        else {
            // Kullanıcı olmayan bır sey gırdıyse uyarı mesajı
            System.out.println("\ngeçersiz bir seçim yaptınız.");
        }

        scanner.close();
    }
}