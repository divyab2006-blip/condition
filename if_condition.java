import java.util.Scanner;

 class if_condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String x = sc.nextLine();
        if (x.equals("rainny")) {
            System.out.println("take umbrella");
        }
        else if (x.equals("sunny")) {
            System.out.println("wear sunglasses");
        }
        else {
            System.out.println("lets go");
        }
    }
}
