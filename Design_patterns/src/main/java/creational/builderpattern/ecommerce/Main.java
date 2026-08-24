package creational.builderpattern.ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Items> items = new ArrayList<>();

        items.add(new Items("Laptop", 75000, 1));
        items.add(new Items("Mouse", 1500, 2));

        Order order = Order.builder(101, "Chakradhar")
                .items(items)
                .shippingAddress("Bangalore")
                .billingAddress("Hyderabad")
                .couponCode("SAVE20")
                .discount(20)
                .giftWrap(true)
                .paymentMethod(String.valueOf(PaymentMethods.UPI))
                .specialInstructions("Deliver before 6 PM")
                .build();

        System.out.println(order);
    }
}
