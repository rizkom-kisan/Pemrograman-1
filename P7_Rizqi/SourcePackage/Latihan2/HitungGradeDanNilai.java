import java.util.Scanner;

public class HitungGradeDanNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double N, K, V;
        String grade = "";
        double persentaseKehadiran; // Tambah variabel kehadiran
        
        V = (21 * 75.0) / 100; // Hasilnya 15.75
        
        // Tambah input kehadiran
        System.out.print("Masukkan persentase kehadiran (%): ");
        persentaseKehadiran = input.nextDouble();
        
        System.out.print("Masukkan nilai N: ");
        N = input.nextDouble();
        
        System.out.print("Masukkan nilai K: ");
        K = input.nextDouble();
        
        // Validasi input sederhana
        if (persentaseKehadiran < 0 || persentaseKehadiran > 100 || N < 0 || K < 0) {
            System.out.println("Input tidak valid! Angka harus sesuai aturan.");
        } else {
            // Logika kehadiran < 75%
            if (persentaseKehadiran < 75) {
                System.out.println("\n Kehadiran < 75%");
                if (N >= 55) {
                    grade = "D";
                    N = 55;
                } else {
                    grade = "E";
                }
            } else {
                // Logika awal grade A jika N >=80
                grade = (N >= 80) ? "A" : "Tidak memenuhi syarat grade A";
            }
            
            // Tampilkan hasil
            System.out.println("\nNilai V = " + V);
            System.out.println("Nilai N = " + N + " | Grade = " + grade);
            if (K >= V) {
                System.out.println("Nilai K = " + K + " (memenuhi syarat K >= V)");
            } else {
                System.out.println("Nilai K = " + K + " (tidak memenuhi syarat K >= V)");
            }
        }
        
        input.close();
    }
}
