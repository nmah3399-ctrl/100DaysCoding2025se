import java.util.Scanner;

public class Day59 {

    public static void main(String[] args) {
       Scanner n = new Scanner(System.in);
         System.out.print("masukkan angka N: ");
         int N = n.nextInt();
         
         System.out.println("Angka ganjil 1 sampai " + N + ":");
         for (int i = 1; i <= N; i++){
             if (i % 2 != 0){
                 System.out.println(" "+ i);
             } 
         }
         System.out.println("angka genap 1 sampai "+ N + ":");
         for (int i = 1; i <= N; i++){
             if (i % 2 == 0){
                 System.out.println(" "+ i);
             }
         }
    }
    
}
