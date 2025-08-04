public class RotateArray {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6,7};
        int times = 73;
        int n = arr.length;
        int k = times % n;
        rotate(arr,0,n-1); // step 1
        rotate(arr,0,k-1); // step 2
        rotate(arr,k,n-1);  // ans

    }

    public static void rotate(int[] arr,int start,int end){
        int i=start;
        int j=end;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int a=0;a<arr.length;a++){
            System.out.print(arr[a]+ " ");
        }
        System.out.print("\n");
    }
}
