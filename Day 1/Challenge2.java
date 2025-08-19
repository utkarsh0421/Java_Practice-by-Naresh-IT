class A{
    public A() {
        System.out.println("1st Constructor Called.");
    }
    public A(int x){
        this();
        System.out.println("2nd Constructor Called.");
    }
    public  A(int x, String a){
        this(1);
        System.out.println("3rd Constructor Called.");
    }
}
public class Challenge2 {
    public static void main(String[] args) {
        A obj = new A(2,"a");
    }
}
