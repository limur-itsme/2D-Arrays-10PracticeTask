import java.util.Arrays;

public class T5 {
    static void main(String[] args) {
        int[] a = {1,4,-2,0,8,3};
        System.out.print(Arrays.toString(a) + " -> ");
        for(int i = 0; i < a.length; i++){
            a[i] += 5;
        }
        System.out.print(Arrays.toString(a));
    }
}
