package kz.edu.astanait;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {3, -7, 12, 5, 12, 0};
        int n = arr.length - 1;

        int result = array(n, arr);

        System.out.println(result);

    }

    public static int array(int n, int[] array) {
        if (n == 0) {
            return array[0];
        }
        int smax = array(n - 1, array);

        if (array[n] > smax) {
            return array[n];
        }
        return smax;
    }

}