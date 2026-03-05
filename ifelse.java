import java.util.Scanner;

public class ifelse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int marks=sc.nextInt();
        System.out.println("enter 5 subject the marks");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();
        System.out.println("enter the marks a:"+a);
        System.out.println("enter the marks b:"+b);
        System.out.println("enter the marks c:"+c);
        System.out.println("enter the marks d:"+d);
        System.out.println("enter the marks e:"+e);
        int Average=a+b+c+d+e/5;
                if(Average<35) {
                    System.out.println("u need a extra class");
                }
                else{
                    System.out.println("u r good");
                }
                }
}
