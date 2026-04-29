import java.util.*;
import java.util.Arrays;
public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int array[] = new int[n];

        for(int i = 0; i<n; i++){
            array[i] = sc.nextInt();
        }
        /*System.out.print("Array: ");
        for(int i = 0; i<n;i++){
            System.out.print(array[i] + " ");
        }
        System.out.print("\n");
        System.out.print("Yarra: ");

        int start = 0;
        int end = array.length - 1;
        while(start<end){
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }
        for(int i = 0; i<n;i++){
            System.out.print(array[i] + " ");
        }

        System.out.println("\n" + Arrays.toString(array));*/
        Arrays.sort(array);
        int key = sc.nextInt();
        System.out.println(Arrays.binarySearch(array, key));
        sc.close();
    }
}
