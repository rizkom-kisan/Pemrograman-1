import java.util.Scanner;

public class InputNilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;

        do {
            // 1. Menginput nilai mahasiswa
            System.out.print("Masukkan nilai mahasiswa: ");
            double nilai = input.nextDouble();

            // 2. Menampilkan nilai yang diinput
            System.out.println("Nilai yang dimasukkan adalah: " + nilai);

            // Meminta persetujuan user untuk mengulang
            System.out.print("Ulangi input nilai? (y/t): ");
            ulang = input.next().charAt(0);
            
            System.out.println("-------------------------");

        // 3. Mengulang input menggunakan do-while
        // 4. Berhenti jika user memilih 't' (perulangan hanya berjalan jika memilih 'y')
        } while (ulang == 'y' || ulang == 'Y'); 
        
        System.out.println("Program selesai.");
        input.close();
    }
}