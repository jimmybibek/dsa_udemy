public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        int[] arr = {-1,1,0,-3,3};
        int[] arrProduct= subArray(arr);
        for(int i=0;i<arrProduct.length;i++){
            System.out.print(arrProduct[i]+ " ");
        }
    }
// done by me . But here the time complexity is O(n^2)
    public static int[] subArray(int[] arr){
        int[] subArrs = new int[arr.length];

        for(int i=0;i<subArrs.length;i++){
            subArrs[i]=1;
            for(int j=0;j<subArrs.length;j++){
                if(i==j){
                    continue;
                }else{
                    subArrs[i] *= arr[j];
                }
            }
        }

        return subArrs;
    }
}


// done by sir time complexity is O(n) . which is as per the question mentioned


//public int[] productExceptSelf(int[] nums) {
//    int[] left = new int[nums.length];
//    int[] right = new int[nums.length];
//
//    int[] output = new int[nums.length];
//
//    int n = nums.length;
//
//    left[0] = 1;
//    right[n-1] = 1;
//
//    for(int i = 1; i < n; i++) {
//        left[i] = left[i-1]*nums[i-1];
//    }
//
//    for(int i = n - 2; i >= 0; i--) {
//        right[i] = right[i+1]*nums[i+1];
//    }
//
//    for(int i = 0; i < n; i++) {
//        output[i] = left[i]*right[i];
//    }
//
//    return output;
//}
