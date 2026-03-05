import java.util.Scanner;

 class if_conditiontask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("enter a value:"+a);
        if (a>0){
            System.out.println("the given value is positive");
        }
        else if(a<0){
            System.out.println("the given value is negative");
        }
        else{
            System.out.println("the given value is zero");
        }
    }
}
