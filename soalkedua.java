import java.util.Scanner;

public class soalkedua {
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

        switch (pendapatanbersih) {
            case 1. :
            if (bylangananAPKdesain <= pendapatanbersih){
                System.out.println("Peringatan");
            }else {
                System.out.println("Aman");
            }
                
                break;
            case 2. :
            if (byInternet <= pendapatanbersih){
                System.out.println("Peringatan");
            }else {
                System.out.println("Aman");
            }
                
                break;
        
            default:
                break;

        }{
            System.out.println("pendapatan anda tidak aman");
        }
        double pendapatansatuTahun = (pendapatanbersih * 12);
        System.out.println("Pendapatan bersih satu tahun= " + pendapatansatuTahun);

        

    }
    
}
