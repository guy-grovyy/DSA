public class Loop {
    public static void main(String[] args) {
        /*for(int i = 1; i<=100;i++){
            System.out.print(i + " ");
            if( i % 10 == 0){
                System.out.print("\n");
            }*/
        /*int i = 0;
        while (i < 100) {
            System.out.print((i+1) + " ");
            if((i+1) % 10 == 0)
                System.out.print("\n");
            i++;
        }*/

        int i = 0;
        do{
            System.out.print((i+1) + " ");
            if((i+1) % 10 == 0)
                System.out.print("\n");
            i++;
        }while(i<100);
        
    }
}
