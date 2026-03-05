public class count {
    public static void main(String[] args) {
        int c=0;
        for (int n=1;n<=10;n++) {
            if (n%2!=0) {
                System.out.println(n);
                c+=1;
            }
            System.out.println("count="+n);
        }
    }
}
