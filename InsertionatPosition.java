public class InsertionatPosition {
    public static void main(String args[]){
        int arr[]={2,3,4,5,6};
        int k=2;
        int key=1;
        int arr1[]=new int[arr.length+1];
        for(int i=0;i<k;i++){
            arr1[i]=arr[i];
        }
        arr1[k]=key;
        for(int i=k;i<arr.length;i++){
            arr1[i+1]=arr[i];
        }
        System.out.println("Array is:");
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
    
}
