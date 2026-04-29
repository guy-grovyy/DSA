import java.util.*;
class Sum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Two Numbers and a name:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        System.out.println(a);
        System.out.println(b);
        System.out.println("Sum: "+(a+b));
        System.out.println(name);
        System.out.println("Hello " + name + " Sum is " +(a+b));
        sc.close();
    }
}