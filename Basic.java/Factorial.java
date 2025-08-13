import java.util.*;
public class Factorial{
    public static void main(String[] args) {
        Scanner sc  = new Scanner (System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();

        int fact = 1;
        int num= 1;
        while(num<=n){
            fact = fact * num;
            num++;
        }
        System.out.println(fact);
    }
    
}