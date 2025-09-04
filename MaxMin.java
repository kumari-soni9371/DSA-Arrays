public class MaxMin {
    public static void main(String[] args) {
        int arr[]={2,5,6,8,9,-2,0,19,-34};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            else{
                min=arr[i];
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
    
}
