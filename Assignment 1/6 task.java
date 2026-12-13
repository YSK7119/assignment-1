import java.util.Scanner;
public class Main {
    static int c = 0;
    public static void lol(int v, char A, char B, char C) {
        if(v == 0){
            return;
        }
        lol(v - 1, A, C, B);

        System.out.println("disk " + v + ": " + A + " -> " + C);
        c++;

        lol(v - 1, B, A, C);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        lol(x, 'A', 'B', 'C');
        System.out.println(c);

    }
}