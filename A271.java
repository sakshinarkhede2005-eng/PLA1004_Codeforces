import java.util.Scanner;

public class A271 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        while (true) {
            year++;

            String s = String.valueOf(year);

            boolean unique = true;

            for (int i = 0; i < 4; i++) {
                for (int j = i + 1; j < 4; j++) {
                    if (s.charAt(i) == s.charAt(j)) {
                        unique = false;
                    }
                }
            }

            if (unique) {
                System.out.println(year);
                break;
            }
        }

        sc.close();
    }
}