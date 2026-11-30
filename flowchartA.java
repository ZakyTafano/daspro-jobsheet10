import java.util.Scanner;

public class flowchartA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[10][6];
        int i, j;

        for (i = 0; i < 10; i++) {
            System.out.println("Input nilai survei responden ke-" + (i + 1));
            for (j = 0; j < 6; j++) {
                System.out.print("  Pertanyaan ke-" + (j + 1) + " (1-5): ");
                survey[i][j] = sc.nextInt();
            }
        }

        sc.close();
    }
}