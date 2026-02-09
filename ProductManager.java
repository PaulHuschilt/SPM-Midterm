package MidtermSPM;

public class ProductManager {

    //Subtract the discount from the original price
    public double calculateDiscount(double price, double discountRate) {
        return price - (price * discountRate);
    }
    
}
