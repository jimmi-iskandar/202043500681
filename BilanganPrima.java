import java.util.Scanner;

public class BilanganPrima {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== CEK BILANGAN PRIMA ===");
        System.out.print("Masukkan sebuah angka: ");
        int angka = input.nextInt();
        
        if(isPrima(angka)) {
            System.out.println(angka + " adalah bilangan prima.");
        } else {
            System.out.println(angka + " bukan bilangan prima.");
        }
        
        input.close();
    }
    
    public static boolean isPrima(int n) {
        if(n <= 1) {
            return false;
        }
        
        for(int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) {
                return false;
            }
        }
        
        return true;
    }
}
