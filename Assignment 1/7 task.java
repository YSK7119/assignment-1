import java.util.Scanner;


public class Main {
    static int c = 0;

    public static void lol(int x, int[] array, String xv ){
        c++;
        if (x == array.length){
            System.out.println("{" + xv.trim().replace(" ", ", ") + "}");
            return;
        }

        lol(x + 1, array, xv);
        lol(x + 1, array, xv + array[x] + " ");


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = {1,2,3};
        lol(0, v, "");
        System.out.println("Calls: " + c);

        }
    }