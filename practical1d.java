public class practical1d {
    public static void main(String[] args) {
        int number= 100;
        double value= number;

        //Explicit Type Casting 
        double price= 99.99;
        int amount= (int) price;

        System.out.println("Original Integer:" +number);
        System.out.println("After Implicit Casting:" +value);

        System.out.println("Original Double:" +price);
        System.out.println("After Explicit Casting:" +amount);
    }
}
