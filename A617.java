import java.util.Scanner;

public class A617 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        int steps = 0;

        while (x > 0) {

            if (x >= 5) {
                x = x - 5;
            } else {
                x = 0;
            }

            steps++;
        }

        System.out.println(steps);

        sc.close();
    }
}