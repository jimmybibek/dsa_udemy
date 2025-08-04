public class MaxProductSubArray {
    public static void main(String[] args) {
        int[] arr = {-2,0,-2};
        System.out.println(maxProductResult(arr));
    }

    public static int maxProductResult(int[] arr){
        if(arr == null || arr.length==0){
            return 0;
        }
        int maxProduct = arr[0];
        int minProduct =  arr[0];
        int result = arr[0];

        for(int i =1;i< arr.length;i++){
            if(arr[i]>=0){
                maxProduct = Math.max(arr[i], arr[i] * maxProduct);
                minProduct = Math.min(arr[i], arr[i] * minProduct);
            }
            else{
                int temp = maxProduct;
                maxProduct= Math.max(arr[i], minProduct * arr[i]);
                minProduct= Math.min(arr[i], temp * arr[i] );
            }

            result = Math.max(result,maxProduct);
        }
        return result;
    }
}

