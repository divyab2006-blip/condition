import java.util.Scanner;

public class if_elsetask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();
        if (income <7000) {
            System.out.println("they are eligible for scolership");
        }
        else {
            System.out.println("they are not eligible for scolership");
        }
    }
}
