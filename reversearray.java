public class reversearray {
    public static void reverse(int arr[]){
        int first =0 ,last = arr.length-1;
        while(first<last){
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first ++;
            last --;
        }
    }
    public static void main(String[] args) {
        int arr[]= {10,20,80,70,90};
        reverse(arr);
        // Print an Array
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    
}
