import java.util.Arrays;

public class T4 {
    static void main(String[] args) {
        int[] a = {8,3,5,3,9,2,6};
        int min = a[0];
        int index = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] < min){
                min = a[i];
                index = i;
            }
        }
        System.out.println(Arrays.toString(a) + " ->  Min: " + min + " index: " + index);
    }
}
