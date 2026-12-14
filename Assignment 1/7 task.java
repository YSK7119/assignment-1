import java.util.Scanner;


public class Main {

    public static void lol(int n, int o, int c, String v ){
        if(o == n && c == n){
            System.out.println(v);
            return;
        }
        if(o < n)
        {
            lol(n, o + 1, c, v + "(");
        }
        if (c < o){
            lol(n, o, c + 1, v + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        lol(x, 0, 0, "");

        }
    }