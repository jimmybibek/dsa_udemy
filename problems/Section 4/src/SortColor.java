import java.util.Arrays;

public class SortColor {
    public static void main(String[] args) {
        int[] arr={1,0,2,1,1,0,2};   // red white blue is 0 , 1 , 2 repectively
        sort(arr);

    }
    public static void sort(int[] arr){
        int left=0;
        int right=arr.length-1;
        int i=0;
        while(i<=right){
            if(arr[i]==0){
                int temp=arr[left];
                arr[left]=arr[i];
                arr[i]=temp;
                left++;
                i++;
            } else if (arr[i]==2) {
                int temp=arr[right];
                arr[right]=arr[i];
                arr[i]=temp;
                right--;
            }else{
                i++;
            }
        }

        for(i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
