import java.util.Random;

public class Challenge4 {
    public static void main(String[] args) {
        Random ram = new Random();
        int count = 0;
        for (int i = 0; i < 20 ; i++) {
            System.out.println(ram.nextInt(100)+100);
            count++;
        }
        System.out.println("Generated " + count + " random values.");
    }
}
