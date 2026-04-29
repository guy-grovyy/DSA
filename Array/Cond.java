import java.util.*;
public class Cond {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int var = sc.nextInt();
       /*  switch (var) {
            case 1 : System.out.println("You Pressed 1");
                     break;
            case 2: System.out.println("You press 2");
                        break;
            default:System.out.println("Sahi daba bhadwe");
                break;
        }*/
        if(var % 2 == 0){
            System.out.println("Even");
        }else{
            System.out.println("ODD");
        }
        sc.close();
    }
    
}
