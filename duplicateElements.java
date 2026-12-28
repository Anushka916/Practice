import java.util.Scanner;

public class duplicateElements {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n,i,j;
        int arr[]=new int[50];
        System.out.print("Enter no of elements: ");
        n=sc.nextInt();
        System.out.print("Enter array elements: ");
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(i=0;i<n;i++)
        {
            for(j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.print(arr[i]+"");
                    break;
                }
            }
        }
    }
}
