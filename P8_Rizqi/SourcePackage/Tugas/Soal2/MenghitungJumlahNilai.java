import java.util.Scanner;

public class MenghitungJumlahNilai {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
        double totalNilai = 0; // Variabel untuk menjumlahkan nilai
        char ulang;

        do {
            // 1. Menginput nilai mahasiswa
            System.out.print("Masukkan nilai mahasiswa: ");
            double nilai = input.nextDouble();

            // 3. Menjumlahkan semua nilai yang diinput
            totalNilai += nilai; // Sama dengan: totalNilai = totalNilai + nilai

            System.out.print("Tambah nilai lagi? (y/t): ");
            ulang = input.next().charAt(0);
            
            System.out.println("---");

        // 2. Menggunakan do-while untuk pengulangan
        } while (ulang == 'y' || ulang == 'Y');

        // 4. Menampilkan total nilai di akhir
        System.out.println("JUMLAH TOTAL NILAI: " + totalNilai);
        
        input.close();
    }
}