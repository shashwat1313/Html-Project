import java.util.Scanner;

class Sum{
    int sum(int a,int b){
        int ans = a+b;
        return ans;
    }
}
public class Add{
    public static void main(String[] args) {
        Sum obj = new Sum();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to add");
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println("Sum of two number = ");
        int ans = obj.sum(x,y);
        System.out.println(ans);

        
    }
}