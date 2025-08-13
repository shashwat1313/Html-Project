import java.util.Scanner;
public class GCD{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your first number");
        int a = sc.nextInt();
        System.out.println("Enter your second number");
        int b = sc.nextInt();

        int min ;
        if(a<b){
            min = a;
        }
        else{
            min = b;
        }
        int gcd = 1;
        int i = 1;
        while(i<=min){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
            i++;
        }
        System.out.println("The value of gcd is = "+ gcd);

        
    }
}