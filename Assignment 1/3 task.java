//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int lol1(int a, int n, int m){
        if (n == 0){
            return 1 % m;
        }
        int p = lol1(a, n - 1, m);
        return (a * p) % m;
    }

    public static int lol2(int a, int n, int m){
        if (n == 0){
            return 1 % m;
        }
        int h =  lol2(a, n / 2, m);
        int result = (h * h) % m;

        if (n % 2 != 0){
            result = (result * a) % m;
        }
        return result;


        }

    public static void main(String[] args) {
        int a = 3;
        int n = 13;
        int mod = 1000;
        int result1 = lol1(a, n, mod);
        int result2 = lol2(a, n, mod);
        System.out.println(result1);
        System.out.println(result2);

    }
}