
class a{
    static {
        System.out.println("In static block");
    }
    {
        System.out.println("In instance block");
    }
}

public class Challenge6 {
    public static void main(String[] args) {
        a obj = new a();
        a obj2 = new a();
    }
}
