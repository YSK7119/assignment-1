import java.util.Scanner;

 public class Main {
    static int c = 0;
    public static int G(int n, int p, int q){
        c++;
        if(n == 0){
            return p;
        }
        if (n == 1){
            return q;
        }
        int a = G(n - 1, p, q) + G(n - 2, p, q);
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int v = sc.nextInt();
        int n = sc.nextInt();

        int r = G(n, x, v);
        System.out.println(r);
        System.out.println("(calls: " + c + ")");

        }
}