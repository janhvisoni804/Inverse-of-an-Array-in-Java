import java.util.Scanner;
public class arrays{
    public static void main(String[] args) {
        int arr[]={2,1,3,4,0};
        int arr1[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int temp=arr[i];
            arr1[temp]=i;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
}
