public class Challenge7 {
    public static void main(String[] args) {
        String a = "10";
        String b = "20";

        try{
            int num1 = Integer.parseInt(a);
            int num2 = Integer.parseInt(b);
            int result = num1 + num2;
            System.out.println("Sum is : " + result);
        }catch (Exception e){
            System.out.println("Can't perform this.");
        }
    }
}
