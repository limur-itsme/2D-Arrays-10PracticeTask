import java.util.Arrays;
import java.util.Scanner;

public class T8 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[7];
        int sum = 0;
        for(int i = 0; i < a.length; i++){
            System.out.print("Please enter daily temperature: ");
            a[i] = scanner.nextInt();
            sum += a[i];
        }
        double average = sum/7;
        int above = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] < average){
                above++;
            }
        }
        System.out.println(Arrays.toString(a) + " -> Average: " + average + "; above: " + above);
    }
}
