import java.util.*;

public class Armstrong{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number ");
       int n =sc.nextInt();
       int z=n;
       int sum = 0;
       int count=0;
       int pro=1;
       int digit = 1;
       while(z!=0){
        count = count++;
        z= z/10;

       }
        int x=n;
       while(x!=0){
        digit=x%10;
        for(int i =0;i<=x;i++){
            pro = digit *pro;
            sum = sum+pro;
             x=  x/10;


        }
        }if(sum==n){
            System.out.println("It is Armstrong Number");
        }else{
            System.out.println("It is not Armstrong Number");
        }
           }
    }
