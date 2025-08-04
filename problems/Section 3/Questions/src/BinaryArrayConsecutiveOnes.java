public class BinaryArrayConsecutiveOnes {
    public static void main(String[] args) {
        int[] arr = {0,0,0,1,0,1,1,0,0,0,1,1,1,1,1,0,1,1,1};

        System.out.println(consecutiveOnes(arr));
    }

    public static int consecutiveOnes(int[] arr){
        int count=0;
        int temp=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                temp++;
            }else {
                temp=0;
            }
            count=Math.max(temp,count);
        }

        return count;
    }
}


// done by sir. kind of same



//public int findMaxConsecutiveOnes(int[] nums) {
//    int ans = 0;
//    int count = 0;
//
//    for(int i = 0; i < nums.length; i++) {
//        if (nums[i] == 0) {
//            count = 0;
//        }
//        else {
//            count++;
//        }
//        if (count > ans) {
//            ans = count;
//        }
//    }
//
//    return ans;
//}
