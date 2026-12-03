package lab.core.enumtest;

public enum CustomerStatus implements DiscountPolicy{
    REGULAR{
        @Override
        public double calculateDiscount(double price) {
            return price;
        }
    },
    VIP{
        @Override
        public double calculateDiscount(double price) {
            return price - (price * 0.2);
        }
    };


}
