import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int lol(int x, int b){
        if(x == 0){
            return 0;
        }
        return (x % b) + lol(x / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = 9045;
        int b = sc.nextInt();

        System.out.println(lol(x, b));
    }

}