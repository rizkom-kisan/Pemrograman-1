import java.util.Scanner;

public class Latihan1 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        double N, K, V;
        String grade = "";

        V = (21 * 75.0) / 100; 
        System.out.print("Masukkan nilai N:");
        N = input.nextDouble();

        System.out.print("Masukkan nilai K: ");
        K = input.nextDouble();

        if (N >= 80) {
            grade = "A";
        } else {
            grade = "Tidak memenuhi syarat grade A";
        }

        if (K >= V) {
            System.out.println("\nNilai V = " + V);
            System.out.println("Nilai N = " + N + " | Grade = " + grade);
            System.out.println("Nilai K = " + K + " (memenuhi syarat K >= V)");
        } else {
            System.out.println("\nNilai V = " + V);
            System.out.println("Nilai K = " + K + " (tidak memenuhi syarat K >= V)");
            System.out.println("Nilai N = " + N + " | Grade = " + grade);
        }

        input.close();
    }

}
