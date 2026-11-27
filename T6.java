import java.util.Arrays;

public class T6 {
    static void main(String[] args) {
        int[] a = {6, 9, 3, 8, 6, 10, 2, 7};
        int great = a[0];
        int count = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] > great){
                count++;
            }
        }
        System.out.println(Arrays.toString(a) + " ->  Count: " + count);
    }
}
