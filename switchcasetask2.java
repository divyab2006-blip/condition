import java.util.Scanner;

class SwitchCaseTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char choice = sc.next().charAt(0); // read first character

        switch (choice) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'A': // also handle uppercase
            case 'E':
            case 'I':
            case 'O':
            case 'U':
                System.out.println("It is a vowel");
                break;
            default:
                System.out.println("It is a consonant");
        }
    }
}