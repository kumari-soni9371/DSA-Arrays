public class InsertionAtBegin {
    public static void main(String[] args) {
        int arr[]={2,3,4,5,6};
        int n=arr.length;
        int k=0;
        int key=1;
        int arr1[]=new int[n+1];
        arr1[0]=key;
        for(int i=k+1;i<=n;i++){
            arr1[i]=arr[i-1];
        }
        System.out.println("Array is:");
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
    
}
