import java.util.ArrayList;
import java.util.List;
import java.util.Scanner; 
// public int sum(int[] prefix, int L, int R){

// }

public class RangeSumQueries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        for(int i = 1; i < n; i++){
                prefix[i] = prefix[i-1] + arr[i];
        }

        System.out.println("If the length of the Array is " + n);
        // System.out.print("Enter the Left index: ");
        // int L = sc.nextInt();
        // System.out.print("Enter the Right index: ");
        // int R = sc.nextInt();
        List<Integer> firstInts = new ArrayList<>();
        List<Integer> secondInts = new ArrayList<>();
        List<Integer> sum = new ArrayList<>();

        System.out.println("Enter integer pairs (Type any non-integer value to stop): ");
        while (sc.hasNextInt()) {
            int first = sc.nextInt();
            int second = sc.nextInt();
            firstInts.add(first);
            secondInts.add(second);
        }
        for(int i = 0; i < firstInts.size(); i++){
            int L = firstInts.get(i);
            int R = secondInts.get(i);
            if(L == 0){
                sum.add(prefix[R]);
            }
            else{
                sum.add(prefix[R] - prefix[L-1]);
            }
        }

        for(int i = 0; i < sum.size(); i++){
            System.out.println(sum.get(i));
        }
        
        sc.close();
    }
}
