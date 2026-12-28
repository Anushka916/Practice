import java.util.Scanner;

public class removeDuplicate {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n, i, j, k;
        int arr[] = new int[20];

        System.out.print("Enter no of elements: ");
        n = sc.nextInt();

        System.out.print("Enter elements: ");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for(i=9;i<n;i++)
        {
            for(j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    for(k=j;k<n-1;k++)
                    {
                        arr[k]=arr[k+1];

                    }
                    n--;
                    j--;
                }
            }
        }
        System.out.println("Array after removing duplicates:");
        for (i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    
}
