 
    
import java.util.Scanner;

public class equilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, i, total = 0, leftSum = 0;
        int arr[] = new int[20];

        System.out.print("Enter no of elements: ");
        n = sc.nextInt();

        System.out.print("Enter elements: ");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total = total + arr[i];
        }

        for (i = 0; i < n; i++) {
            int rightSum = total - leftSum - arr[i];

            if (leftSum == rightSum) {
                System.out.println("Equilibrium index: " + i);
            }

            leftSum = leftSum + arr[i];
        }
    }
}
