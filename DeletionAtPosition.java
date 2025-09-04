public class DeletionAtPosition {
    public static void main(String[] args) {
        int arr[]={2,3,4,5,6};
        int k=3;
        int arr1[]=new int[arr.length-1];
        for(int i=0;i<k;i++){
            arr1[i]=arr[i];
        }
        
        for(int i=k;i<arr1.length;i++){
            arr1[i]=arr[i+1];
            
        }
        System.out.println("Array after deletion:");
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }


    }
    
}
