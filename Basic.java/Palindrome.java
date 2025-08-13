import java.util.*;
public class Palindrome{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number ");
    int n = sc.nextInt();
    int num = n;
    int rev = 0;
    while(n>0){
        rev=(rev*10)+(n%10);
        n=n/10;
    }
        if(rev==num){
            System.err.println("it is palindrome number ");
        }else{
            System.out.println("it is not palindrome number ");
        }
     
  }
}