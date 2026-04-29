package DSA.Strings;
import java.util.*;
//import java.util.Arrays;
public class Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string ");
        String str = sc.nextLine();
        System.out.println(str);
        char arr[] = str.toCharArray();
        int s = 0;
        int e = str.length()-1;
        while(s<e)
        {
            char temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
        str = new String(arr);
        //str = Arrays.toString(arr);
        System.out.println(str);
        sc.close();
    }
}
