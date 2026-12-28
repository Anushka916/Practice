import java.util.Scanner;

public class rightRotate 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n,i;
        int arr[]=new int[50];
        System.out.print("Enter no of elements: ");
        n=sc.nextInt();
        System.out.print("Enter array elements: ");
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int last=arr[n-1];
        for(i=n-1;i>0;i--)
        {
            arr[i]=arr[i-1];
        }
        arr[0]=last;
        for(i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }

    }
    
}
