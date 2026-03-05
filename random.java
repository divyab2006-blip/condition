import java.util.Random;

class RandomExample {
    public static void main(String[] args) {
        Random rand = new Random();
        int newnum;

        do {
            newnum = rand.nextInt(11);
            if (newnum == 5) break;
            System.out.println(newnum);
        } while (true);
    }
}
