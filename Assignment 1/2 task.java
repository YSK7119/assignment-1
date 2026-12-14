package kz.edu.astanait;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {3, -7, 12, 5, 12, 0};
        int v = arr.length - 1;

        int x = array(v, arr);

        System.out.println(x);

    }

    public static int array(int n, int[] array) {
        if (n == 0) {
            return array[0];
        }
        int xv = array(n - 1, array);

        if (array[n] > xv) {
            return array[n];
        }
        return xv;
    }

}