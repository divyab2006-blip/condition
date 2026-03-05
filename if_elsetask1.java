import java.util.Scanner;

public class if_elsetask1 {
    public static void  main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int marks =sc.nextInt();
        System.out.println("the given marks:"+marks);
        if(marks>=75){
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
    }
}
