public class MoveZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0,1,0,0,2,2,3,4,0,5};
        swapZeros(arr);
    }

    public static void swapZeros(int[] arr){
        int swapNo=0;
        for(int i=0;i< arr.length;i++){
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i]=arr[swapNo];
                arr[swapNo]=temp;
                swapNo++;
            }
        }
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}