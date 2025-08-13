import java.util.*;

public class turnarry{
    public static void main(String[] args ){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the variables ");
       int p=sc.nextInt();
        //int r = sc.nextInt();
        //int t = sc.nextInt();
       // System.out.println(p * r * t);
       String ans;
       ans=(p %2==0 && p%3==0) ? "even":"odd";
       System.out.println(ans);
    }
}