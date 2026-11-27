import java.util.Arrays;

public class T2 {
    static void main(String[] args) {
        int[] a  = {3, -2, 0, 7, -4, 5};
        int sum = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] > 0){
                sum += a[i];
            }
        }
        System.out.println(Arrays.toString(a) + " -> " + "Sum: " + sum);
    }
}
