import java.util.Scanner;
class sum{
    int add(int a , int b){
        int ans=a+b;
        return ans;
    }
}


public class Algebra{
    public static void main(String [] args){
        sum obj= new sum();
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("sum of input is = ");
         int ans=obj.add(a,b);
         System.out.println(ans);
   
    }
}