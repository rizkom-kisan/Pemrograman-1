import java.util.Scanner;

public class MenghitungRataRataNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalNilai = 0;
        int jumlahData = 0; // Counter untuk menghitung berapa kali input
        char ulang;

        do {
            // 1. Menginput nilai mahasiswa berulang kali
            System.out.print("Masukkan nilai mahasiswa: ");
            double nilai = input.nextDouble();

            totalNilai += nilai; 
            jumlahData++; // Menambah hitungan setiap kali input berhasil

            System.out.print("Input lagi? (y/t): ");
            ulang = input.next().charAt(0);
            
            System.out.println("---");

        // 2. Menggunakan do-while
        } while (ulang == 'y' || ulang == 'Y');

        // 3. Menghitung dan menampilkan rata-rata nilai
        if (jumlahData > 0) {
            double rataRata = totalNilai / jumlahData;
            System.out.println("Total Nilai: " + totalNilai);
            System.out.println("Jumlah Data: " + jumlahData);
            System.out.println("RATA-RATA   : " + rataRata);
        } else {
            System.out.println("Tidak ada data yang dimasukkan.");
        }

        input.close();
    }
}