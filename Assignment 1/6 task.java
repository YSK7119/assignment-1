import java.util.Scanner;
public class Main {
    static int c = 0;
    public static void lol(int n, char A, char B, char C) {
        if(n == 0){
            return;
        }
        lol(n - 1, A, C, B);

        System.out.println("disk " + n + ": " + A + " -> " + C);
        c++;

        lol(n - 1, B, A, C);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        lol(x, 'A', 'B', 'C');
        System.out.println(c);

    }
}