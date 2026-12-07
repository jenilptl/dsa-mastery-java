package patterns;

import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++) {
                for (int j = n; j >= 1; j--) {
                    System.out.print(j);
                }
                System.out.println();
            }
        }
    }
}