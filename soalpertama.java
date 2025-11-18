import java.util.Scanner;

public class soalpertama {

   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    double jumlahProyek, tarifperProyek, bonusRevisi, bylangananAPKdesain,byInternet;
    System.out.println("masukkan jumlah proyek yang diselesaikan");
    jumlahProyek = sc.nextDouble();
    System.out.println("masukkan Tarif per proyek");
    tarifperProyek = sc.nextDouble();
    System.out.println("masukkan Bonus revisi");
    bonusRevisi = sc.nextDouble();
    System.out.println("masukkan Biaya langganan aplikasi desain");
    bylangananAPKdesain = sc.nextDouble();
    System.out.println("masukkan biaya internet");
    byInternet = sc.nextDouble();

    double biayaoperasional = ((jumlahProyek * tarifperProyek) + bylangananAPKdesain + byInternet);
    System.out.println("Biaya Operasioanal = " + biayaoperasional);
    double pendapatanKotor = (biayaoperasional) - 12/100;
    System.out.println("Pendapatan Kotor =" + pendapatanKotor);
    double pendapatanbersih = (pendapatanKotor - biayaoperasional) + bonusRevisi;
    System.out.println("Pendapatan bersih bulanan = " + pendapatanbersih);
   }
   
 }
