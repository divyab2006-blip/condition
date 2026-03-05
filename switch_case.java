import java.util.Scanner;

public class switch_case {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String weather = sc.nextLine();
        switch (weather) {

            case "rainny":
                System.out.println("take umbrella");
                break;
            case "summer":
                System.out.println("wear sunglasses");
                break;
            default:
                System.out.println("lets go");
        }
    }
}
