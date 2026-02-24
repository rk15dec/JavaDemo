package org.example.designpattern.behavioral;

/*
    Factory Design Pattern vs Strategy Design Pattern
    Factory Design Pattern: Focuses on creating objects without exposing the instantiation logic to the client
    Strategy Design Pattern: Focuses on defining a family of algorithms, encapsulating each one, and making them interchangeable
    Example: A supply chain management system that calculates shipping costs based on different strategies (road, sea, air)
    In this example, we have a ShippingStrategy interface that defines the method for calculating shipping costs.
    We have three concrete implementations of the ShippingStrategy: RoadShipping, SeaShipping, and AirShipping.
    The SupplyChain class uses a ShippingStrategy to calculate the shipping cost based on the weight of the shipment.
    This design allows us to easily switch between different shipping strategies without modifying the SupplyChain
    class, adhering to the Open/Closed Principle.
*/


//Behaviour Design Pattern
interface ShippingStrategy {
    double calculateCost(double weight);
}

class RoadShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight) {
        return weight * 5;   // ₹5 per kg
    }
}

class SeaShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight) {
        return weight * 3;   // ₹3 per kg
    }
}

class AirShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight) {
        return weight * 10;  // ₹10 per kg
    }
}

class SupplyChain {
    private ShippingStrategy strategy;

    public SupplyChain(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculateShippingCost(double weight) {
        return strategy.calculateCost(weight);
    }
}

public class StrategyDesignPattern {
    public static void main(String[] args) {
        SupplyChain supplyChain = new SupplyChain(new RoadShipping());
        System.out.println("Road Cost: " + supplyChain.calculateShippingCost(100));

        supplyChain.setStrategy(new AirShipping());
        System.out.println("Air Cost: " + supplyChain.calculateShippingCost(100));

        supplyChain.setStrategy(new SeaShipping());
        System.out.println("Sea Cost: " + supplyChain.calculateShippingCost(100));
    }
}
