public class MaximumSumSubArray {
    public static void main(String[] args) {
        int[] arr = {-5,0,6,3,2,-2,-6,7,4};

        maxsubArray(arr);
    }

    public static void maxsubArray(int[] arr){
        int ans = arr[0];
        int currentsum=arr[0];
        for (int i =1;i<arr.length;i++) {
            if(currentsum<0){
                currentsum =0;
            }
            currentsum = currentsum + arr[i];

            if(currentsum > ans){
                ans = currentsum;
            }
        }
        System.out.println(ans);
    }
}