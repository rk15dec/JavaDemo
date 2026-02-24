package org.example.designpattern.structural;

//Decorater Design Pattern

interface Order{
    String getDescription();
    double calculateTotal();
}

class BaseOrder implements Order {
    double amount;

    public BaseOrder(double amount){
        this.amount = amount;
    }

    @Override
    public String getDescription() {
        return "Base Order Amount: $" + amount;
    }

    @Override
    public double calculateTotal() {
        return amount;
    }
}

abstract class OrderDecorator implements Order {
    protected Order order;

    public OrderDecorator(Order order){
        this.order = order;
    }


    @Override
    public String getDescription() {
        return order.getDescription();
    }

    @Override
    public double calculateTotal() {
        return order.calculateTotal();
    }
}

class CouponDecorator extends OrderDecorator {
    private double couponAmount;

    public CouponDecorator(Order order , double couponAmount){
        super(order);
        this.couponAmount = couponAmount;
    }

    @Override
    public String getDescription() {
        return order.getDescription() + ", Coupon Applied: $" + couponAmount;
    }

    @Override
    public double calculateTotal() {
        return order.calculateTotal() - couponAmount;
    }
}

class AppeasementDecorator extends OrderDecorator {
    private double appeasementAmount;

    public AppeasementDecorator(Order order, double appeasementAmount) {
        super(order);
        this.appeasementAmount = appeasementAmount;
    }

    @Override
    public String getDescription() {
        return order.getDescription() + ", Appeasement Applied: $" + appeasementAmount;
    }

    @Override
    public double calculateTotal() {
        return order.calculateTotal() - appeasementAmount;
    }
}

class PrimeMemberDecorator extends OrderDecorator {
    private double discountPercent;

    public PrimeMemberDecorator(Order order, double discountPercent) {
        super(order);
        this.discountPercent = discountPercent;
    }

    @Override
    public String getDescription() {
        return order.getDescription() + ", Prime Discount: " + discountPercent + "%";
    }

    @Override
    public double calculateTotal() {
        return order.calculateTotal() * (1 - discountPercent / 100);
    }
}

public class OrderCalculationDemo {
    public static void main(String[] args) {
        Order baseOrder = new BaseOrder(200);
        System.out.println(baseOrder.getDescription() + " | Total: $" + baseOrder.calculateTotal());

        // Apply coupon
        Order couponOrder = new CouponDecorator(baseOrder, 20);
        System.out.println(couponOrder.getDescription() + " | Total: $" + couponOrder.calculateTotal());

        // Apply coupon + appeasement
        Order appeasementOrder = new AppeasementDecorator(couponOrder, 10);
        System.out.println(appeasementOrder.getDescription() + " | Total: $" + appeasementOrder.calculateTotal());

        // Apply coupon + appeasement + prime discount
        Order primeOrder = new PrimeMemberDecorator(appeasementOrder, 10); // 10% discount
        System.out.println(primeOrder.getDescription() + " | Total: $" + primeOrder.calculateTotal());
    }
}
