public class DeletionAtBegin {
    public static void main(String[] args) {
        int arr[]={5,6,9,0,7};
        int n=arr.length;
        int k=0;
        int arr1[]=new int[n-1];
        for(int i=k;i<arr1.length;i++){
            arr1[i]=arr[i+1];
        }
        System.out.println("Array after deletion:");
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
    
}
