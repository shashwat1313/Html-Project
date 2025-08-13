import java.util.*;

public class EvenDivisible {
    public static void main(String []args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number");
        int num = sc.nextInt();
        if(num%3==0 || num%5==0){
            System.out.println("Divisible by 3");
        }else{
            System.out.println("not Divisible by 3 ");
        }
    }
}