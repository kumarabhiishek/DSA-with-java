public class largest {
    public static int largest(int arr[],int max){
         max = Integer.MIN_VALUE;
         for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max = arr[i];
            }
         }
           return max;
         
    
    }
     public static int minimum(int arr[],int min){
         min = Integer.MAX_VALUE;
         for(int i=0;i<arr.length;i++){
            if(min>arr[i]){
                min = arr[i];
            }
         }
           return min;
         
    
    }
    public static void main(String args[]){
        int arr[] ={12,16,200,9000,5};
        System.out.println(largest(arr, 0));
        System.out.println(minimum(arr, 0));
    }
    
}
