import java.util.Arrays;
import java.util.Scanner;

public class T3 {
    static void main(String[] args) {
        int[] a = new int[8];
        int count = 0;
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < a.length; i++) {
            System.out.println("pls enter int num: ");
            a[i] = scanner.nextInt();
            if(a[i] > 10 && a[i] < 20) {
                count++;
            }
        }
        System.out.println(Arrays.toString(a) + " ->  Count: " + count);
    }
}
