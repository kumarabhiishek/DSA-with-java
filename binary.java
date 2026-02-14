public class binary {
    public static int binarySearch(int arr[],int key){
        int n = arr.length;
        int start = 0;
        int end = n-1;
        while(start<=end){
               int mid = (start+end)/2;
            if(arr[mid]==key){
                return mid;
            }
             if(arr[mid]>key){
                end = mid -1;
            }
            else {
                start = mid+1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] ={12,18,34,35,89,100};
        int key = 89;
        System.out.println("The index is" + binarySearch(arr, key));
    }
    
}
