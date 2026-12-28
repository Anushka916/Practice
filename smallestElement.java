import java.util.Scanner;
public class smallestElement{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        int n,i;
        int arr[]=new int[50];
        System.out.print("Enter no of elements: ");
        n=sc.nextInt();
        System.out.print("Enter array elements: ");
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int smallest=arr[0];
        for(i=0;i<n;i++)
        {
            if(arr[i]<smallest)
                arr[i]=smallest;
        }
        System.out.print("Smallest element= "+smallest);

    }
}
