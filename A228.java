
import java.util.Scanner;
import java.util.HashSet;

public class A228 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashSet<Integer> colors = new HashSet<>();

        for (int i = 0; i < 4; i++) {
            int color = sc.nextInt();
            colors.add(color);
        }

        System.out.println(4 - colors.size());

        sc.close();
    }
}
