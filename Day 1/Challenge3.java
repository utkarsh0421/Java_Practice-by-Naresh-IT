import java.util.Scanner;

public class Challenge3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n%2 != 0) {
            System.out.println("Hello");
            return;
        }
        if(n%2==0){
            if(n>0 && n<10){
                System.out.println("Hi");
            }
            if(n>=10 && n<20){
                System.out.println("Hello");
            }
            if(n>20){
                System.out.println("Bye");
            }
        }
        sc.close();
    }
}
