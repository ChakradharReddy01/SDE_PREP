package creational.builderpattern.ecommerce;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    // Immutable fields
    private final long orderId;
    private final String customerName;
    private final List<Items> items;
    private final String shippingAddress;
    private final String billingAddress;

    // Optional fields
    private final String couponCode;
    private final int discountPercentage;
    private final boolean giftWrap;
    private final String paymentMethod;
    private final String specialInstructions;

    /*
     * Private constructor.
     *
     * Only Builder can create an Order.
     */
    private Order(Builder builder) {

        this.orderId = builder.orderId;
        this.customerName = builder.customerName;

        // Defensive copy
        this.items = Collections.unmodifiableList(
                new ArrayList<>(builder.items)
        );

        this.shippingAddress = builder.shippingAddress;
        this.billingAddress = builder.billingAddress;
        this.couponCode = builder.couponCode;
        this.discountPercentage = builder.discountPercentage;
        this.giftWrap = builder.giftWrap;
        this.paymentMethod = builder.paymentMethod;
        this.specialInstructions = builder.specialInstructions;
    }

    /*
     * Builder creation.
     *
     * Mandatory fields are supplied here.
     */
    public static Builder builder(long orderId, String customerName) {
        return new Builder(orderId, customerName);
    }

    public static class Builder {

        // Mandatory
        private final long orderId;
        private final String customerName;

        // Mandatory
        private List<Items> items;
        private String shippingAddress;
        private String billingAddress;

        // Optional
        private String couponCode;
        private int discountPercentage = 0;
        private boolean giftWrap = false;
        private String paymentMethod;
        private String specialInstructions;

        /*
         * Constructor for mandatory fields.
         */
        private Builder(long orderId, String customerName) {

            if (orderId <= 0) {
                throw new IllegalArgumentException(
                        "Order ID must be greater than 0"
                );
            }

            if (customerName == null || customerName.isBlank()) {
                throw new IllegalArgumentException(
                        "Customer name is required"
                );
            }

            this.orderId = orderId;
            this.customerName = customerName;
        }

        public Builder items(List<Items> items) {

            if (items == null) {
                throw new IllegalArgumentException(
                        "Items cannot be null"
                );
            }

            // Defensive copy
            this.items = new ArrayList<>(items);

            return this;
        }

        public Builder shippingAddress(String shippingAddress) {
            this.shippingAddress = shippingAddress;
            return this;
        }

        public Builder billingAddress(String billingAddress) {
            this.billingAddress = billingAddress;
            return this;
        }

        public Builder couponCode(String couponCode) {
            this.couponCode = couponCode;
            return this;
        }

        public Builder discount(int discountPercentage) {

            if (discountPercentage < 0 || discountPercentage > 50) {
                throw new IllegalArgumentException(
                        "Discount must be between 0 and 50"
                );
            }

            this.discountPercentage = discountPercentage;

            return this;
        }

        public Builder giftWrap(boolean giftWrap) {
            this.giftWrap = giftWrap;
            return this;
        }

        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Builder specialInstructions(String specialInstructions) {
            this.specialInstructions = specialInstructions;
            return this;
        }

        /*
         * Final validation + object creation
         */
        public Order build() {

            validate();

            return new Order(this);
        }

        private void validate() {

            if (items == null || items.isEmpty()) {
                throw new IllegalArgumentException(
                        "Order must contain at least one item"
                );
            }

            if (shippingAddress == null ||
                    shippingAddress.isBlank()) {

                throw new IllegalArgumentException(
                        "Shipping address is required"
                );
            }

            if (billingAddress == null ||
                    billingAddress.isBlank()) {

                throw new IllegalArgumentException(
                        "Billing address is required"
                );
            }
        }
    }

    // Getters

    public long getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Items> getItems() {
        return items;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getBillingAddress() {
        return billingAddress;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }

    public boolean isGiftWrap() {
        return giftWrap;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerName='" + customerName + '\'' +
                ", items=" + items +
                ", shippingAddress='" + shippingAddress + '\'' +
                ", billingAddress='" + billingAddress + '\'' +
                ", couponCode='" + couponCode + '\'' +
                ", discountPercentage=" + discountPercentage +
                ", giftWrap=" + giftWrap +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", specialInstructions='" + specialInstructions + '\'' +
                '}';
    }
}