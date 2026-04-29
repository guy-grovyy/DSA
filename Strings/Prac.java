package DSA.Strings;
//input a string of numbers separated by comma and reverse the array and display wihtout commas
import java.util.*; 
public class Prac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String arr[] = str.split(",");
        //System.out.print("Before:" + Arrays.toString(arr) + "\n");
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        int nums[] = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            nums[i] = Integer.parseInt(arr[i]);
        }
        int start = 0;
        int end = arr.length -1;
        while(start<end)
        {
             int temp = nums[start];
             nums[start] = nums[end];
             nums[end] = temp;
             start++;
             end--;
        }
        System.out.println(" ");
        //System.out.println("After:"+ Arrays.toString(arr));
        for(int i = 0; i<arr.length;i++){
            System.out.print(nums[i] + " ");
        }
        System.out.println("\n" + arr.length);
        sc.close();
    }
}
