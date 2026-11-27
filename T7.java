import java.util.Arrays;

public class T7 {
    static void main(String[] args) {
        int[] a = {3,8,5,2,7,4,9,6};
        int len = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] % 2 == 0){
                len++;
            }
        }
        int[] b = new int[len];
        int bindex = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] % 2 == 0){
                b[bindex] = a[i];
                bindex++;
            }
        }
        System.out.println(Arrays.toString(a) + " -> " + Arrays.toString(b));
    }
}
