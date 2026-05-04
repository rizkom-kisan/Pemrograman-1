import java.util.Scanner;

public class Latihan2 {
     public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan pilihan: ");
        int pilihan = input.nextInt();

         if (pilihan == 1){
            System.out.print("Masukkan jumlah kehadiran: ");
            int kehadiran = input.nextInt();

            double batasMinimal = 21 * 0.75; 

            for (int a = 1; kehadiran < batasMinimal; a++){
                System.out.println("Peringatan ke-" + a + ": Kehadiran kamu di bawah 75%!");
                System.out.print("Input ulang kehadiran (atau masukkan nilai >= 16 untuk stop): ");

                kehadiran = input.nextInt();

                if(kehadiran >= batasMinimal) break;
            }
         } else{
            System.out.println("Anda memilih keluar atau S3 dijalankan.");
         }
         System.out.println("Proses S5: Cetak Kehadiran Selesai.");
         System.out.println("Selesai.");
     } 
}
