import java.util.Scanner;

public class if_conditiontask4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println( "enter a value:"+a);;
        if((a%2&5)==0)
            {
            System.out.println("the value is divisible");
            }
        else if((a%2)==0)
            {
            System.out.println("the value is divisible");
            }
    }
}
