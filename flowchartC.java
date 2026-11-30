import java.util.Scanner;

public class flowchartC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[10][6];
        int i, j;
        double total, rata;

        for (i = 0; i < 10; i++) {
            System.out.println("Input nilai survei responden ke-" + (i + 1));
            for (j = 0; j < 6; j++) {
                System.out.print("  Pertanyaan ke-" + (j + 1) + ": ");
                survey[i][j] = sc.nextInt();
            }
        }

        j = 0;
        while (j < 6) {
            total = 0;
            i = 0;
            while (i < 10) {
                total += survey[i][j];
                i++;
            }
            rata = total / 10;
            System.out.println("Rata-rata pertanyaan ke-" + (j + 1) + ": " + rata);
            j++;
        }
    }
}