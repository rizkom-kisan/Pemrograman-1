import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Variabel untuk menyimpan nilai
        Double presensi, tugas, uts, uas, total;
        
        System.out.println("=== Program Hitung Nilai ===");

        //Input nilai
        System.out.print("Input Nilai Presensi (0-14) : ");
        presensi = input.nextDouble();

        System.out.print("Input Nilai Tugas (0-100) : ");
        tugas = input.nextDouble();

        System.out.print("Input Nilai UTS (0-100) : ");
        uts = input.nextDouble();

        System.out.print("Input Nilai UAS (0-100) : ");
        uas = input.nextDouble();

        //Perhitungan dengan Bobot:
        //Presensi 10%, Tugas 20%, UTS 30%, UAS 40%
        total = (presensi * 0.10) + (tugas * 0.20) + (uts * 0.30) + (uas * 0.40);

        //OutPut Hasil
        System.out.println("\n-----------------");
        System.out.println("Total : " + total);
        System.out.println("-------------------");

        input.close();
    }
    
}