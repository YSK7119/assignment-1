import java.util.Scanner;


public class Main {
    static int c = 0;

    public static void lol(int index, int[] array, String a ){
        c++;
        if (index == array.length){
            System.out.println("{" + a.trim().replace(" ", ", ") + "}");
            return;
        }

        lol(index + 1, array, a);
        lol(index + 1, array, a + array[index] + " ");


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3};
        lol(0, arr, "");
        System.out.println("Calls: " + c);

        }
    }