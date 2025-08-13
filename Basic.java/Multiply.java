import java.util.*;

public class Multiply{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n= sc.nextInt();
        int count = 1;
        int num;
        while (count!=11){
            num = n*count ;
            System.out.println(num);
            count++;
        }
       
    }
}