public class maxSubarray {
    public static void maxSubarray(int arr[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int start = i;
            for(int j=i;j<arr.length;j++){
                int end = j;
                currSum=0;
                for(int k = start;k<=end;k++){
                    // sum of subarray 
                    currSum+=arr[k];
                    System.out.println(currSum);
                }
                   if(currSum>maxSum){
                   maxSum= currSum; 
                
                }
                  
            }  
        }
        
        System.out.println("The max subArray of sum is "+maxSum);
    }
    public static void main(String args[]){
        int arr[] = {2,4,6,8,10};
        maxSubarray(arr);
    }
}
