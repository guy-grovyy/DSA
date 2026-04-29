package DSA.Strings;
import java.util.Arrays;
public class Builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("i love kiit");
        System.out.println(sb);
        System.out.println(sb.reverse());

        String str1 = "aggey bol na";
        String str2 = "Aggey bol";
        String coma = "1,2,3,4,5";
        System.out.println(str1.length());
        System.out.println(str1.equals(str2));
        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str2.charAt(0));
        System.out.println(str1.substring(6,9));
        System.out.println(str1.contains("bol"));
        String arr[] = str1.split(" ");
        /*for(int i = 0; i<arr.length;i++)
        {
            System.out.print(arr[i]+ " ");
        }*/
        System.out.println(Arrays.toString(arr));
        arr = coma.split(",");
        System.out.println(Arrays.toString(arr));
    }
    
}
