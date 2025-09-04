public class InsertionAtEnd {
    public static void main(String args[]){
        int arr[]={2,3,4,5,6,0};
        int key=1;
        int arr1[]=new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
            arr1[i]=arr[i];
        }
        arr1[arr1.length-1]=key;
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
    
}
