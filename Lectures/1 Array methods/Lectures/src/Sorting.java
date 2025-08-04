import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        int[] arr = new int[]{10,5,4,3,12,8};

        // sort desired range
        Arrays.sort(arr,2,arr.length-1);
        System.out.println(Arrays.toString(arr));



        // full sorting
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));





    }
}
