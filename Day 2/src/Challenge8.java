class Test{
    public void access(){
        System.out.println("This is access block.");
        this.m1();
        this.m2();
    }

    public static void m1(){
        System.out.println("This is m1 block.");
    }
    public static void m2(){
        System.out.println("This is m2 block.");
    }
}

public class Challenge8 {
    public static void main(String[] args) {
        Test obj = new Test();
        obj.access();
    }
}
