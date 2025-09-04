public class Avg {
    public static void main(String[] args) {
        int arr[]={2,3,4,3,1};
        int n=arr.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }
        int avg=sum/n;
        System.out.println("average is: "+avg);
    }
    
}
