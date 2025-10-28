public class DiscountCalculator {
    public static void main(String[] args) {
        double price = 500;
        double discount = 10;
        double finalPrice = price - (price * discount / 100);
        System.out.println("Final Price after 10% discount: " + finalPrice);
    }
}
